# RockyroadGamez Secret Facility

A huge Minecraft 1.21.1 NeoForge underground government-style research facility project.

## One-click client installer

Download Install-SecretFacility.cmd and double-click it.

The installer downloads the Redstone idk 1.0.0 Modrinth pack from this repository and opens the modpack for import into Modrinth App.

Target:
- Minecraft 1.21.1
- NeoForge

IMPORTANT: this repository is currently private. A friend must have access to the repository before the installer can download the pack.

## What is in this repository

- SNRF 1.20.1 Forge source JARs and world-variable files uploaded for compatibility research.
- A Modrinth-based compatibility resolver that finds 1.21.1 NeoForge replacements.
- Recursive resolution of required Modrinth dependencies.
- Detection and packaging of resource packs and data packs found in uploaded SNRF material.
- Optional full JAR decompilation for compatibility/debugging research.
- A generated install bundle kept in GitHub Actions artifacts instead of committing third-party JARs to the repository.

## Build the 1.21.1 pack

Open Actions, then Build Secret Facility NeoForge Pack, then Run workflow.

For the normal fast build, leave full_decompile off.

The workflow targets Minecraft 1.21.1 + NeoForge and produces the generated pack bundle as a GitHub Actions artifact.

## Current project direction

The final facility will use the SNRF architecture as the starting structure and replace/rebuild its old systems with our own interconnected Create, Project Red, CC:Tweaked, SecurityCraft, alarm, elevator, camera, sensor, computer, automation, and lockdown systems.

The actual facility structure will be imported separately after the compatibility work is ready.