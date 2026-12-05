# Changelog

## 0.2.0
- Source rebuilt and published (0.1.0 existed only as a jar).
- Settings screen now uses LeivurUI (`depends leivurui >=0.2.2`); es_ar translation added.
- Pure `model/TunnelShape` with unit tests; config is loaded lazily and clamped on read, same JSON file as 0.1.0.
- Default keys: toggle `.`, settings `,` (the 0.1.0 defaults were invalid key codes).
