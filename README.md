# ZanPro's Enhanced Core

ZanPro's quality-of-life bundle for **Minecraft Java 26.4** (Fabric). This branch is built against **26.4-pre-3**: version **1.2.0+26.4-pre3**.

The 26.3 version (1.1.3) is on the `main` branch.

| Feature | What it does |
|---|---|
| Craftable Survival Debug Stick | A debug stick you can craft and use in survival. |
| Instamine Deepslate | Deepslate-family blocks mine at stone speed. |
| Moveable Spawners | Pick up mob spawners with Silk Touch on a diamond or netherite pickaxe and place them again. |
| Remove Nametagged Peaceful Despawn | Name-tagged hostile mobs survive switching to Peaceful. |
| Vertical Stairs and Slabs | Vertical stair and slab variants for vanilla stair and slab materials. |
| Remove Too Expensive | Anvils never show "Too Expensive!"; the level cost caps at 50. |

Install on **both client and server**. Requires Fabric Loader 0.20.0+ and Fabric API.

It replaces the standalone mods (Vertical Stairs and Slabs, Instamine Deepslate, Moveable Spawners, Craftable Survival Debug Stick, Remove Nametagged Peaceful Despawn, Remove Too Expensive). Remove those jars before installing it. Worlds made with them keep their blocks and items.

See [MOD_GUIDE.txt](MOD_GUIDE.txt) for how each feature works, and its "26.4 port notes" for what changed in this port.

## About this source

The original source files were lost. This source was recovered by decompiling the released `ZanProsEnhancedCore-1.1.3.jar` and fixing the few spots a decompiler can't express in Java. It was checked by building it again and decompiling the new jar: the result matches the original jar class for class (one `if` is nested differently, with the same logic), and all 2,400+ asset and data files are byte-identical. Code comments and some local variable names from the original couldn't be recovered.

## Building

Needs **JDK 25**. The Gradle wrapper is included.

```powershell
.\gradlew.bat clean build
```

The jar ends up in `build/libs/`. GitHub Actions builds every push and uploads the jar as an artifact (Actions tab → latest run → Artifacts).

If Gradle picks the wrong JDK on Windows, put this line in `%USERPROFILE%\.gradle\gradle.properties` (not in the project):

```
org.gradle.java.home=C:/Program Files/Java/jdk-25.0.3
```

## License

MIT
