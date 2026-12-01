# AnvilCraft: GeOre Addition

English | [中文](README.md)

AnvilCraft: GeOre Addition is an AnvilCraft addon with the mod ID `anvilcraft_geore_addition`. The repository maintains Minecraft 1.21.1 and 26.1.2 version lines.

## Repository layout

The repository root is the main worktree and holds repository-level documentation, licenses, and the release workflow. The two version branches are checked out as Git worktrees under the root directory:

| Minecraft | Branch | Worktree directory | Java |
| --- | --- | --- | --- |
| 1.21.1 | `releases/1.21` | `1.21.1/` | 21 |
| 26.1.2 | `releases/26.1` | `26.1.2/` | 25 |

Each version worktree is a complete Gradle project containing `gradlew`, `build.gradle`, `src/`, `AGENTS.md`, and `docs/agent-rules/`.

## Build

Run the following commands in the target worktree:

```powershell
cd 1.21.1
.\gradlew.bat build
```

```powershell
cd 26.1.2
.\gradlew.bat build
```

Build artifacts are written to `build/libs/` in each worktree.

## Dependencies

| Dependency | 1.21.1 | 26.1.2 |
| --- | --- | --- |
| AnvilCraft | 1.6.0 | 1.6.0 |
| AnvilLib | 2.0.1+snapshot.714 | 2.0.1+snapshot.711 |
| Ageratum | 1.0.0 | 1.0.0 |
| GeOre | 6.2.4 | 8.1.0 |
| NeoForge | 21.1.268 | 26.1.2.130 |

## Release

The release workflow is defined in `.github/workflows/release.yml` on the main worktree. A manual run takes a tag, builds both version branches, and creates one GitHub Release. See [RELEASING.md](RELEASING.md) for details.

## License

Code is licensed under [LGPL-3.0-or-later](LICENSE); non-code assets follow [ASSETS_LICENSE](ASSETS_LICENSE).
