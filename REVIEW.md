# Project Review Profile

个人藏书管理系统（Spring Boot 3.2.5 / Java 17 / Maven），同时承载独立算法工具类。

## Stack & Layout

- Java 17, Maven, Spring Boot 3.2.5, Spring Data JPA, H2 (runtime), SpringDoc OpenAPI, Bean Validation.
- Layering: `controller` → `service`（接口 + `Impl`）→ `repository` → `entity`；DTO 在 `dto`，统一异常在 `exception`。
- 独立算法/工具代码放 `algorithm` 包，纯静态、无 Spring 依赖，测试放同包 `src/test/java`。
- 源码与注释使用 UTF-8 + 中文 Javadoc；无 `package-info` 的包保持最小公开面。

## Review Gates (project-specific)

- 构建镜像无 `mvn`，JDK 位于 `/tmp/jdk17`；编译需显式 `-encoding UTF-8`（默认 US-ASCII 会误报）。
- 依赖注入使用构造器注入；Controller 只做 DTO 转换与参数校验，业务规则落 Service。
- 错误响应统一 `{timestamp, status, error, message, path}`；ISBN 冲突 409，删除 204，创建 201。
- 测试栈为 JUnit 5 + AssertJ（`spring-boot-starter-test`），方法名用 `should...` 描述行为。
- 算法/工具类评审重点：边界输入（null / 空 / 单元素 / 重复 / 已排序 / 逆序 / 极值）、栈深度、原地性、与 `java.util.Arrays` 的对照证据。
- 变更不得写入仓库外路径；仓库禁止 git 写操作，进度记录在 `.superpowers/sdd/progress.md`。
- 评审结论必须带 `path:line` 锚点；无证据的环境类问题不计为代码阻塞项。

## Known Conventions

- 类为 `final` 且私有构造器表示纯工具类；Javadoc 说明复杂度的前提条件。
- 测试断言避免恒真写法（如对未重新赋值的数组引用做 `isSameAs` 自比较）。
