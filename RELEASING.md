# 发布流程

在主工作树打开 **Actions → Create Multi-Version Releases → Run workflow**，在必填的 `tag` 中输入不带 `v` 前缀的版本号，例如 `1.0.0` 或 `1.0.1+beta.1`。勾选 `dry_run` 时只构建并校验两条版本分支，不创建 GitHub Release、不推送 Maven、不上传 Modrinth 或 CurseForge。

工作流分别检出 `releases/1.21` 与 `releases/26.1`，使用 Java 21 与 Java 25 执行 `./gradlew build -Pmod_version=<tag>`。构建产物为 `anvilcraft_geore_addition-neoforge-1.21.1-<tag>.jar`、`anvilcraft_geore_addition-neoforge-26.1.2-<tag>.jar` 及对应 `-sources.jar`。带 `+` 后缀的版本创建为 Pre-release，纯 `X.Y.Z` 版本创建为正式 Release。

正式发布按以下顺序执行：

1. 校验 tag 格式与版本文件；
2. 两条版本分支并行构建并上传 Actions 构件；
3. 创建 GitHub 草稿 Release 并附加四个 JAR；
4. 若配置了 `MAVEN_URL`、`MAVEN_USER`、`MAVEN_PASS`，分别在各版本工作树执行 `./gradlew publish`；
5. 若配置了仓库变量 `MODRINTH_ID` 或 `CURSEFORGE_ID`，通过 mc-publish 上传对应版本的 JAR；
6. 公开 GitHub Release。

Maven 步骤使用 `continue-on-error: true`，凭据未配置时不影响 GitHub Release。Modrinth 与 CurseForge 项目 ID 保存在仓库变量中，项目尚未创建时保持为空即可。重新运行工作流会按相同 tag 重建草稿；已存在的 Release 由 `gh release upload --clobber` 覆盖附件。
