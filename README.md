# RockyroadGamez Secret Facility

A huge Minecraft 1.21.1 NeoForge underground government-style research facility project.

## What is in this repository

- SNRF 1.20.1 Forge source JARs and world-variable files uploaded for compatibility research.
- A Modrinth-based compatibility resolver that finds 1.21.1 NeoForge replacements.
- Recursive resolution of required Modrinth dependencies.
- Detection and packaging of resource packs and data packs found in uploaded SNRF material.
- Optional full JAR decompilation for compatibility/debugging research.
- A generated install bundle kept in GitHub Actions artifacts instead of committing third-party JARs to the repository.

## Build the 1.21.1 pack

Open **Actions → Build Secret Facility NeoForge Pack → Run workflow**.

For the normal fast build, leave **full_decompile** off.

Turn **full_decompile** on when we need to inspect the uploaded SNRF JAR code for a hard compatibility problem.

The workflow targets Minecraft 1.21.1 + NeoForge, resolves the selected base stack, scans every uploaded JAR for mod metadata, adds compatible replacements, follows required dependencies, and produces:

- `mods/`
- `resourcepacks/`
- `datapacks/`
- `reports/compatibility-report.json`
- `reports/snrf-upload-inventory.json`
- optional `decompiled/`

## Current project direction

The final facility will use the SNRF architecture as the starting structure and replace/rebuild its old systems with our own interconnected Create, Project Red, CC:Tweaked, SecurityCraft, alarm, elevator, camera, sensor, computer, automation, and lockdown systems.

The actual facility structure will be imported separately after the compatibility work is ready.
