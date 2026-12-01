# AnvilCraft: GeOre Addition

[English](README_en.md) | 中文

AnvilCraft: GeOre Addition 是 AnvilCraft 的附属模组，模组 ID 为 `anvilcraft_geore_addition`，仓库同时维护 Minecraft 1.21.1 与 26.1.2 两条版本线。

## 仓库结构

仓库根目录是主工作树，保存仓库级说明、许可证和发布工作流。两个版本分支通过 Git 工作树放在根目录下：

| Minecraft | 分支 | 工作树目录 | Java |
| --- | --- | --- | --- |
| 1.21.1 | `releases/1.21` | `1.21.1/` | 21 |
| 26.1.2 | `releases/26.1` | `26.1.2/` | 25 |

每个版本工作树都是完整的 Gradle 项目，包含 `gradlew`、`build.gradle`、`src/`、`AGENTS.md` 与 `docs/agent-rules/`。

## 构建

在对应工作树中执行：

```powershell
cd 1.21.1
.\gradlew.bat build
```

```powershell
cd 26.1.2
.\gradlew.bat build
```

构建产物位于各工作树的 `build/libs/`。

## 依赖

| 依赖 | 1.21.1 | 26.1.2 |
| --- | --- | --- |
| AnvilCraft | 1.6.0 | 1.6.0 |
| AnvilLib | 2.0.1+snapshot.714 | 2.0.1+snapshot.711 |
| Ageratum | 1.0.0 | 1.0.0 |
| GeOre | 6.2.4 | 8.1.0 |
| NeoForge | 21.1.268 | 26.1.2.130 |

## 发布

发布工作流位于主工作树的 `.github/workflows/release.yml`，通过手动运行配置 tag，同时构建两条版本分支并生成一个 GitHub Release。具体步骤见 [RELEASING.md](RELEASING.md)。

## 许可证

代码采用 [LGPL-3.0-or-later](LICENSE)，非代码资源采用 [ASSETS_LICENSE](ASSETS_LICENSE) 中的条款。
