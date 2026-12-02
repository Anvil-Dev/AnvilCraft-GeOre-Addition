# Java 与 Gradle 项目规范

本规范仅适用于 Java 与 Gradle 项目。修改 Java 源码、空安全注解或生成资源前先阅读本文全文。

## 代码风格与静态检查

以项目根目录的 `style.xml` 作为 Java 代码风格与 Checkstyle 要求的唯一标准；禁止添加 Checkstyle 抑制规则绕过违规，必须直接修复代码或在请求范围内记录确需破例的理由。

## 空安全注解约束

本工作树与 AnvilCraft 1.21 保持一致，使用 JSR-305（`javax.annotation`）与 Mojang 非空注解，禁止新增 JSpecify（`org.jspecify.annotations`）注解。

包级默认全局非空使用 `@ParametersAreNonnullByDefault`、`@MethodsReturnNonnullByDefault`、`@FieldsAreNonnullByDefault`。启用后，作用域内的所有返回值、参数、字段及泛型类型参数默认均为非空，禁止添加冗余的 `@NonNull` / `@Nonnull` / `@NotNull` 注解。

当返回值、参数或字段可能为 `null` 时，必须使用 `javax.annotation.Nullable` 显式标注；解引用任何 `@Nullable` 对象前必须进行非空检查，防止触发 `NullPointerException`。

## 构建与数据生成验证

在 Windows 环境下修改 Java 源码后，执行 `./gradlew.bat compileJava --console=plain` 验证编译。当修改涉及生成数据或静态资源时，执行 `./gradlew.bat runData --console=plain` 并检查生成的 diff。
