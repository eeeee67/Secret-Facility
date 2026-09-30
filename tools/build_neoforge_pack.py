#!/usr/bin/env python3
import argparse, hashlib, json, os, re, shutil, subprocess, sys, tempfile, urllib.parse, urllib.request, zipfile
from pathlib import Path

ROOT = Path(".").resolve()
DIST = ROOT / "dist"
MODS_OUT = DIST / "mods"
RESOURCE_OUT = DIST / "resourcepacks"
DATA_OUT = DIST / "datapacks"
REPORT_OUT = DIST / "reports"
DECOMPILE_OUT = DIST / "decompiled"
USER_AGENT = "RockyroadGamez-Secret-Facility/1.0"
TARGET_MC = "1.21.1"

def http_json(url):
    req = urllib.request.Request(url, headers={"User-Agent": USER_AGENT, "Accept": "application/json"})
    with urllib.request.urlopen(req, timeout=60) as r:
        return json.load(r)

def http_bytes(url):
    req = urllib.request.Request(url, headers={"User-Agent": USER_AGENT})
    with urllib.request.urlopen(req, timeout=120) as r:
        return r.read()

def sha(data, alg):
    h = hashlib.new(alg)
    h.update(data)
    return h.hexdigest()

def safe_name(name):
    return re.sub(r"[^A-Za-z0-9._+@-]+", "_", name)

def list_local_jars():
    return sorted(p for p in ROOT.rglob("*.jar") if ".git" not in p.parts and "dist" not in p.parts)

def read_mod_metadata(jar):
    out = {"file": str(jar.relative_to(ROOT)), "mod_ids": [], "name": None, "version": None}
    try:
        with zipfile.ZipFile(jar) as z:
            names = set(z.namelist())
            if "META-INF/mods.toml" in names:
                raw = z.read("META-INF/mods.toml").decode("utf-8", "replace")
                out["mod_ids"] = re.findall(r'\bmodId\s*=\s*"([^"]+)"', raw)
                mnames = re.findall(r'\bdisplayName\s*=\s*"([^"]+)"', raw)
                vers = re.findall(r'\bversion\s*=\s*"([^"]+)"', raw)
                out["name"] = mnames[0] if mnames else None
                out["version"] = vers[0] if vers else None
            if "META-INF/neoforge.mods.toml" in names:
                raw = z.read("META-INF/neoforge.mods.toml").decode("utf-8", "replace")
                out["mod_ids"] = re.findall(r'\bmodId\s*=\s*"([^"]+)"', raw)
                mnames = re.findall(r'\bdisplayName\s*=\s*"([^"]+)"', raw)
                vers = re.findall(r'\bversion\s*=\s*"([^"]+)"', raw)
                out["name"] = mnames[0] if mnames else out["name"]
                out["version"] = vers[0] if vers else out["version"]
            if "fabric.mod.json" in names:
                raw = json.loads(z.read("fabric.mod.json").decode("utf-8", "replace"))
                out["mod_ids"] = [raw.get("id")] if raw.get("id") else []
                out["name"] = raw.get("name")
                out["version"] = raw.get("version")
    except Exception as e:
        out["error"] = str(e)
    return out

def search_project(query, project_type="mod"):
    facets = [[f"project_type:{project_type}"], [f"versions:{TARGET_MC}"]]
    if project_type == "mod":
        facets.append(["loaders:neoforge"])
    url = "https://api.modrinth.com/v2/search?" + urllib.parse.urlencode({
        "query": query, "limit": 8, "facets": json.dumps(facets)
    })
    data = http_json(url)
    hits = data.get("hits", [])
    if not hits:
        return None
    low = query.lower().strip()
    exact = [h for h in hits if h.get("slug","").lower() == low or h.get("title","").lower() == low]
    return exact[0] if exact else hits[0]

def get_project(slug):
    return http_json(f"https://api.modrinth.com/v2/project/{urllib.parse.quote(slug, safe='')}")

def get_versions(project, kind="mod"):
    params = {
        "game_versions": json.dumps([TARGET_MC]),
        "include_changelog": "false"
    }
    if kind == "mod":
        params["loaders"] = json.dumps(["neoforge"])
    qs = urllib.parse.urlencode(params)
    return http_json(f"https://api.modrinth.com/v2/project/{urllib.parse.quote(project['id'], safe='')}/version?{qs}")

def get_version(version_id):
    return http_json(f"https://api.modrinth.com/v2/version/{urllib.parse.quote(version_id, safe='')}")

def choose_primary_file(version, kind="mod"):
    files = version.get("files", [])
    wanted = [f for f in files if f.get("filename","").lower().endswith(".jar")] if kind == "mod" else [f for f in files if f.get("filename","").lower().endswith(".zip")]
    if not wanted:
        return None
    return next((f for f in wanted if f.get("primary")), wanted[0])

def resolve_slug(slug, kind="mod"):
    project = None
    try:
        project = get_project(slug)
    except Exception:
        pass
    if not project or project.get("project_type") != kind:
        hit = search_project(slug, kind)
        if hit:
            project = get_project(hit["slug"])
    if not project:
        return None
    if TARGET_MC not in project.get("game_versions", []):
        return {"project": project, "version": None}
    if kind == "mod" and "neoforge" not in project.get("loaders", []):
        return {"project": project, "version": None}
    versions = get_versions(project, kind)
    if not versions:
        return {"project": project, "version": None}
    releases = [v for v in versions if v.get("version_type") == "release"]
    chosen = sorted(releases or versions, key=lambda v: v.get("date_published",""), reverse=True)[0]
    return {"project": project, "version": chosen}

def download_file(file_info, destination):
    destination.parent.mkdir(parents=True, exist_ok=True)
    data = http_bytes(file_info["url"])
    expected = file_info.get("hashes", {}).get("sha1")
    if expected and sha(data, "sha1") != expected:
        raise RuntimeError(f"SHA1 mismatch for {file_info['filename']}")
    destination.write_bytes(data)
    return data

def classify_zip(path):
    try:
        with zipfile.ZipFile(path) as z:
            names = set(z.namelist())
            if "pack.mcmeta" in names and any(n.startswith("assets/") for n in names):
                return "resourcepack"
            if "pack.mcmeta" in names and any(n.startswith("data/") for n in names):
                return "datapack"
    except Exception:
        pass
    return "unknown"

def collect_local_packs():
    found = []
    for p in sorted(ROOT.rglob("*.zip")):
        if ".git" in p.parts or "dist" in p.parts:
            continue
        kind = classify_zip(p)
        if kind in ("resourcepack", "datapack"):
            found.append((kind, p))
    return found

def collect_json_datapacks():
    found = []
    for p in sorted(ROOT.rglob("pack.mcmeta")):
        if ".git" in p.parts or "dist" in p.parts:
            continue
        parent = p.parent
        if (parent / "data").is_dir():
            found.append(parent)
    return found

def detect_neoforge_version():
    try:
        xml = http_bytes("https://maven.neoforged.net/releases/net/neoforged/neoforge/maven-metadata.xml").decode("utf-8", "replace")
        versions = re.findall(r"<version>(21\.1\.[^<]+)</version>", xml)
        stable = [v for v in versions if not any(x in v.lower() for x in ("beta", "alpha", "rc"))]
        def key(s): return tuple(int(x) if x.isdigit() else x for x in re.split(r"[.-]", s))
        return sorted(stable or versions, key=key)[-1] if versions else None
    except Exception:
        return None

def copy_pack(src, kind):
    target = RESOURCE_OUT if kind == "resourcepack" else DATA_OUT
    target.mkdir(parents=True, exist_ok=True)
    if src.is_file():
        shutil.copy2(src, target / src.name)
    else:
        shutil.copytree(src, target / src.name, dirs_exist_ok=True)

def decompile(jars):
    DECOMPILE_OUT.mkdir(parents=True, exist_ok=True)
    cfr = Path(tempfile.gettempdir()) / "cfr-0.152.jar"
    if not cfr.exists():
        cfr.write_bytes(http_bytes("https://www.benf.org/other/cfr/cfr-0.152.jar"))
    for jar in jars:
        out = DECOMPILE_OUT / safe_name(jar.stem)
        out.mkdir(parents=True, exist_ok=True)
        try:
            subprocess.run(["java", "-jar", str(cfr), str(jar), "--outputdir", str(out), "--silent", "true"], check=True, timeout=300)
        except Exception as e:
            (out / "DECOMPILE_FAILED.txt").write_text(str(e), encoding="utf-8")

def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--full-decompile", action="store_true")
    args = ap.parse_args()

    for p in (DIST, MODS_OUT, RESOURCE_OUT, DATA_OUT, REPORT_OUT):
        p.mkdir(parents=True, exist_ok=True)

    cfg = json.loads(Path("config/base-stack.json").read_text(encoding="utf-8"))
    neoforge = detect_neoforge_version()
    jars = list_local_jars()
    inventory = [read_mod_metadata(j) for j in jars]
    (REPORT_OUT / "snrf-upload-inventory.json").write_text(json.dumps(inventory, indent=2), encoding="utf-8")

    unresolved = []
    resolved = {}
    queue = [(p["slug"], p["type"], "base-stack", p.get("role")) for p in cfg["projects"]]
    queue.extend((p["query"], "datapack", "base-stack", p.get("role")) for p in cfg.get("datapacks", []))

    for item in inventory:
        for mid in item.get("mod_ids") or []:
            if mid:
                queue.append((mid, "mod", item["file"], item.get("name")))

    seen = set()
    while queue:
        slug, kind, source, role = queue.pop(0)
        key = (slug, kind)
        if key in seen:
            continue
        seen.add(key)
        try:
            result = resolve_slug(slug, kind)
            if (not result or not result.get("project")) and role and kind == "mod":
                hit = search_project(role, "mod")
                if hit:
                    result = resolve_slug(hit["slug"], "mod")
            if not result or not result.get("project"):
                unresolved.append({"query": slug, "kind": kind, "source": source, "reason": "No Modrinth project match"})
                continue
            project = result["project"]
            version = result.get("version")
            if not version:
                unresolved.append({"query": slug, "project": project.get("title"), "kind": kind, "source": source, "reason": "No compatible 1.21.1 build"})
                continue
            file_info = choose_primary_file(version, kind)
            if not file_info:
                unresolved.append({"query": slug, "project": project.get("title"), "kind": kind, "source": source, "reason": "Compatible version has no downloadable primary file"})
                continue
            pid = project["id"]
            if pid not in resolved:
                resolved[pid] = {
                    "project_id": pid, "slug": project.get("slug"), "title": project.get("title"),
                    "version_id": version["id"], "version_number": version.get("version_number"),
                    "file": file_info, "source": source, "role": role, "kind": kind
                }
            if kind != "mod":
                continue
            for dep in version.get("dependencies", []):
                if dep.get("dependency_type") != "required" or not dep.get("version_id"):
                    continue
                try:
                    dv = get_version(dep["version_id"])
                    dp = get_project(dv["project_id"])
                    if TARGET_MC in dp.get("game_versions", []) and "neoforge" in dp.get("loaders", []):
                        queue.append((dp.get("slug") or dv["project_id"], "mod", f"dependency of {project.get('slug')}", dp.get("title")))
                except Exception:
                    pass
        except Exception as e:
            unresolved.append({"query": slug, "kind": kind, "source": source, "reason": f"Resolver error: {e}"})

    downloaded = []
    for rec in resolved.values():
        f = rec["file"]
        target_dir = MODS_OUT if rec.get("kind", "mod") == "mod" else DATA_OUT
        dest = target_dir / safe_name(f["filename"])
        try:
            data = download_file(f, dest)
            downloaded.append({
                "project_id": rec["project_id"], "slug": rec["slug"], "title": rec["title"],
                "version": rec["version_number"], "filename": f["filename"],
                "sha1": sha(data, "sha1"), "sha512": sha(data, "sha512"),
                "url": f["url"], "role": rec["role"], "source": rec["source"], "kind": rec.get("kind", "mod")
            })
        except Exception as e:
            unresolved.append({"query": rec["slug"], "project": rec["title"], "reason": f"Download failed: {e}"})

    packs = []
    for kind, p in collect_local_packs():
        copy_pack(p, kind)
        packs.append({"kind": kind, "source": str(p.relative_to(ROOT))})
    for p in collect_json_datapacks():
        copy_pack(p, "datapack")
        packs.append({"kind": "datapack", "source": str(p.relative_to(ROOT))})

    report = {
        "minecraft": TARGET_MC,
        "neoforge": neoforge,
        "uploaded_jars": inventory,
        "resolved_files": downloaded,
        "unresolved": unresolved,
        "local_packs": packs,
        "notes": [
            "Uploaded SNRF 1.20.1 Forge JARs are source material only; the output downloads 1.21.1 NeoForge builds when available.",
            "Required Modrinth dependencies are followed recursively and deduplicated by project.",
            "Datapacks are kept separate because their final install location depends on the eventual world save.",
            "Full decompilation is optional and remains in the workflow artifact instead of the Git repository."
        ]
    }
    (REPORT_OUT / "compatibility-report.json").write_text(json.dumps(report, indent=2), encoding="utf-8")

    lines = [f"# NeoForge {TARGET_MC} Compatibility Report", "", f"NeoForge target: {neoforge or 'not resolved'}", "", "## Resolved files"]
    lines += [f"- {x['kind']} — {x['title']} — {x['version']} — {x['filename']}" for x in downloaded]
    lines += ["", "## Needs manual replacement / review"]
    lines += [f"- {x.get('query')} — {x.get('reason')}" for x in unresolved] or ["- None reported."]
    lines += ["", "## Packs found"]
    lines += [f"- {x['kind']} — {x['source']}" for x in packs] or ["- None detected yet."]
    lines += ["", "Add more SNRF files to the repo and rerun the workflow to expand the inventory."]
    (REPORT_OUT / "README.md").write_text("\n".join(lines) + "\n", encoding="utf-8")

    if args.full_decompile:
        decompile(jars)

if __name__ == "__main__":
    main()
