# Player ESP

Client-side Fabric mod for Minecraft Java 1.21.11.

Type `/esp` in chat to toggle a glowing outline on every other player. The outline shows
through walls. It is applied only on your own client, so it needs no server mod.

## Install (on your own computer)
1. Install Fabric Loader for 1.21.11 (fabricmc.net/use).
2. Put **Fabric API** (from modrinth.com/mod/fabric-api, version for 1.21.11) in your `mods` folder.
3. Put `playeresp-1.0.0.jar` in the same `mods` folder.
4. Launch the Fabric 1.21.11 profile and run `/esp` in a world.

## Build on GitHub
Upload this folder to a GitHub repo. The **Actions** tab builds it, and the jar is under
**Artifacts** (PlayerEsp-jar) on the finished run.

## Notes
- Most multiplayer servers treat ESP as cheating. Use it only where it is allowed.
- Version numbers are in `gradle.properties`.
- Not compiled or tested in-game by the author. If the GitHub build fails or the game
  crashes, paste the error to Claude to fix.
