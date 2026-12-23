# Polymer Patch for Alex's Mobs Continued

A server-side compatibility layer for
[Alex's Mobs Continued](https://modrinth.com/mod/alexs-mobs-continued), built with Polymer.
Alex's Mobs and CodxLib stay installed on the server and own all gameplay and registration.

## Versions

- Minecraft 26.1.2, Java 25
- Fabric Loader 0.19.5 or newer
- Fabric API 0.155.3+26.1.2
- Polymer 0.16.5+26.1.2
- Alex's Mobs Continued 2.3.0 for Fabric 26.1.2 and CodxLib 1.6.1
- FactoryTools 0.10.1 is bundled in the patch jar
- SGUI 2.0.0+26.1 is bundled in the patch jar

## Build

```sh
./gradlew build
```

## Architecture

- `mixin/mod/DeferredRegisterEntryMixin`: registration interception and creative-tab redirection.
- `mixin/mod/AlexsMobsFabricMixin`: final FactoryTools block-model setup after registration.
- `impl/RegistryOverlays`: per-registry dispatcher and counts.
- `impl/block`: state parsing, model allocation, display-backed blocks, capsid and
  Transmutation Table display models.
- `impl/item`: vanilla item carriers and their client-side use/animation hints.
- `impl/entity`: `EntityVisuals` packs/generates item models, textures and overlays; `MobVisuals`
  / `MobModel` / `MobGeometry` / `MobAnimator` drive per-part animated mobs; individual
  `*Visuals` classes port model-specific layers and poses; `VisualPolymerEntity` and
  `MarkerPolymerEntity` provide carriers; `RopeVisuals` and `OctopusColors` handle special
  presentation.
- `impl/tick`: server-side repairs for held items, movement, carvers and riding.
- `impl/ui`: the Transmutation Table screen and assets.
- `impl/worn`: wearable display holders and generated armor models.
- `resources/alexsmobs-patch`: source textures, color tables and block definitions used while
  building the pack.
