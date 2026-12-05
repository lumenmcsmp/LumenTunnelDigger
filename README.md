# Auto Tunnel Digger

![Auto Tunnel Digger](docs/thumbnail.png)

**Report issues to:** https://github.com/LeivurGargiulo/AutoTunnelDigger/issues

A client-side Minecraft 26.3 mod (Fabric, Java 25) that digs a tunnel straight ahead for you. It uses normal survival mining and walking: it turns the camera, holds attack on the next block of the cross-section, then walks forward when the way is clear. Tool speed, reach and swing are all vanilla.

## Use

- Face the direction you want and press the toggle key (default `.`), or run `/autotunnel` (alias `/at`).
- `/at start`, `/at stop`, `/at status`, `/at shape 1x2|2x2|3x3|5x5`.
- Shapes: 1x2 (walkable), 2x2, 3x3, 5x5 (width x height, starting at your feet).
- Settings (default shape, turn speed, stuck timeout) are in Mod Menu (optional), or bind **Open settings** in Controls. They are saved in `config/auto_tunnel_digger.json`.

## It stops by itself when

- there is lava in the tunnel ahead or in the floor ahead,
- there is no floor ahead (fall risk),
- one block takes longer than the stuck timeout (wrong tool, or unbreakable),
- you leave the world.

It does not pick up the pickaxe for you, repair it, place torches or avoid mobs. Watch your durability.

**Requires [LeivurUI](https://github.com/LeivurGargiulo/LeivurUI)** (shared GUI library) next to this mod in `mods/`. To build from source, put `leivurui-<version>+26.3.jar` (built from the LeivurUI repo) in `libs/`.

## Build

`./gradlew build` with JDK 25. Output is in `build/libs/`.

## History

0.1.0 was built privately and never published. 0.2.0 is the same logic, rebuilt from source and moved to LeivurUI for its settings screen.
