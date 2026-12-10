# Lumen Tunnel Digger

![Lumen Tunnel Digger](docs/thumbnail.png)

**Report issues to:** https://github.com/lumenmcsmp/LumenTunnelDigger/issues

A client-side Minecraft 26.3 mod (Fabric, Java 25) that digs a tunnel straight ahead for you. It uses normal survival mining and walking: it turns the camera, holds attack on the next block of the cross-section, then walks forward when the way is clear. Tool speed, reach and swing are all vanilla.

## Use

- Face the direction you want and press the toggle key (assign it in Controls; keybinds are unbound by default), or run `/lumenautotunnel` (alias `/at`).
- `/at start`, `/at stop`, `/at status`, `/at shape 1x2|2x2|3x3|5x5`.
- Shapes: 1x2 (walkable), 2x2, 3x3, 5x5 (width x height, starting at your feet).
- Settings (default shape, turn speed, stuck timeout) are in Mod Menu (optional), or bind **Open settings** in Controls. They are saved in `config/lumentunneldigger.json`.

## It stops by itself when

- there is lava in the tunnel ahead or in the floor ahead,
- there is no floor ahead (fall risk),
- one block takes longer than the stuck timeout (wrong tool, or unbreakable),
- you die, respawn, change dimension or leave the world,
- any screen opens (inventory, chat, pause menu). To keep digging with the window in the background, turn off pause on lost focus (F3+P).

It does not pick up the pickaxe for you, repair it, place torches or avoid mobs. Watch your durability.

**Requires [LumenUI](https://github.com/lumenmcsmp/LumenUI)** (shared GUI library) next to this mod in `mods/`. To build from source, put `lumenui-<version>+26.3.jar` (built from the LumenUI repo) in `libs/`.

## Build

`./gradlew build` with JDK 25. Output is in `build/libs/`.

Keybinds are now unbound by default; assign them in Controls.

## History

0.1.0 was built privately and never published. 0.2.0 is the same logic, rebuilt from source and moved to LumenUI for its settings screen.

0.3.0: renamed from Auto Tunnel Digger. The mod id is now `lumentunneldigger`; your old `config/auto_tunnel_digger.json` is copied once to `config/lumentunneldigger.json` (the old file is left alone). Commands and keys are unchanged, but key bindings and saved LumenUI button positions reset.
