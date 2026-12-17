# Xaero's Map Item Accessories Compat

A NeoForge 1.21.1 mod, made for the Create: Mint & Machine modpack. Mod ID: `xaero_map_item_curios`.

- Xaero's Minimap and World Map can need an item before they work (`minimap_item` and `map_item` in their settings), but they only look in the hotbar, off hand and armour. This makes the item count from any Accessories slot too, Curios slots included when the Accessories Compatibility Layer is installed.
- Client side. It changes nothing until one of those settings names an item. Written against Minimap 26.6.0 and World Map 1.47.0; if a Xaero update changes the check, the game logs a mixin error and the item counts from the hotbar, off hand and armour as before.
- Needs Accessories (1.1.0-beta.53 or later). Up to 1.0.1 it needed Curios instead.

**Settings:** none (the item is chosen in Xaero's own settings)

## Reporting a problem

Open an issue at [TheSkyFell/xaero-map-item-curios/issues](https://github.com/TheSkyFell/xaero-map-item-curios/issues/new/choose). The form asks for the mod and NeoForge versions and a link to the game log (`logs/latest.log`) or crash report.

## Building

```
./gradlew build
```

The jar lands in `build/libs/`. GitHub Actions builds every push; the latest jar and build log are pushed to the `ci-output` branch and attached to each run as an artifact.

Other mods' classes come from `stubs/`: compile-only stand-ins whose signatures are copied from the exact versions in the modpack. They are never packaged, and CI fails if a stub class ends up in the jar. If a mod this depends on changes its API, update the matching stub.

MIT-licensed (`LICENSE`). Moved here from [TheSkyFell/mint-machine-mods](https://github.com/TheSkyFell/mint-machine-mods), with its history.
