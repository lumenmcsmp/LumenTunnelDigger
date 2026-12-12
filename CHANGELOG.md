# Changelog

## 0.5.0
- Commands: the mod's commands now live under `/lumenui` (see the table in LumenMC `docs/COMANDOS.md`). The old `/lumen*` roots are gone, with no aliases.

## 0.4.0
- Every command now starts with `/lumen` (see the README); the old short names and aliases were removed.

## 0.3.2
- Fix: flowing lava was not detected (only source blocks), so it could walk into a lava flow
- Fix: lava anywhere in the cross-section stops the digger before it mines another block
- Fix: it kept digging and walking after death/respawn, dimension changes and with inventory, chat or the pause menu open; it now stops
- An unreadable config is copied to `.broken`; a non-finite turn speed falls back to the default

## 0.3.1
- Keybinds are now unbound by default; assign them in Controls

## 0.3.0
- Renamed from Auto Tunnel Digger to Lumen Tunnel Digger. Mod id `auto_tunnel_digger` -> `lumentunneldigger`, package `dev.lumenmc.tunneldigger`, jar `lumentunneldigger-<ver>+26.3.jar`. Breaking: old installs must remove the old jar.
- Config `config/auto_tunnel_digger.json` is copied once to `config/lumentunneldigger.json` on first start (old file kept, unit tested).
- Uses LumenUI 0.3.0 (`depends lumenui >=0.3.0`; was LumenUI).
- Lang keys and key bindings renamed to the new id: key bindings reset to defaults. Commands `/autotunnel` and `/at` are unchanged.

## 0.2.0
- Source rebuilt and published (0.1.0 existed only as a jar).
- Settings screen now uses LumenUI (`depends lumenui >=0.2.2`); es_ar translation added.
- Pure `model/TunnelShape` with unit tests; config is loaded lazily and clamped on read, same JSON file as 0.1.0.
- Default keys: toggle `.`, settings `,` (the 0.1.0 defaults were invalid key codes).
