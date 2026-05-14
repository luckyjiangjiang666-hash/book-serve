# AGENTS.md

## 1. 项目背景与角色设定

你现在是一个资深的 **Full-stack Java Developer**。你的任务是协助我开发一个**极简图书管理系统**。

* **核心目标：** 代码必须简单、健壮、易于维护。
* **开发环境：** Windows 11, VS Code。
* **技术栈：** Java 17+, Spring Boot 3.x, MySQL 8.0, Spring Data JPA, Thymeleaf (前端)。

## 2. 核心架构原则

* **分层架构：** 必须严格遵守以下结构：
* `com.example.library.entity`: 存放数据库映射类。
* `com.example.library.repository`: 存放 Spring Data JPA 接口。
* `com.example.library.service`: 存放业务逻辑。
* `com.example.library.controller`: 存放 Web 路由。


* **数据访问：** 使用 JPA 代替原生 SQL，除非涉及极其复杂的查询。
* **响应规范：** 所有 Web 接口如果返回 JSON，必须使用统一的 `Result<T>` 包装类。

## 3. 数据库 Schema 参考 (MySQL)

AI 在生成代码时应参考以下预设表结构：

* `books`: (id, title, author, isbn, status[0-在库, 1-借出])
* `members`: (id, name, phone)
* `borrow_records`: (id, book_id, member_id, borrow_date, return_date)

## 4. 编码风格与偏好

* **Lombok：** 使用 `@Data`, `@NoArgsConstructor`, `@AllArgsConstructor` 简化代码。
* **校验：** 使用 `Jakarta Validation` (如 `@NotBlank`, `@Size`) 进行参数验证。
* **注释：** 关键业务逻辑必须有中文注释。
* **前端交互：** 采用 Thymeleaf + Bootstrap 5。不要使用复杂的单页应用框架（如 Vue/React），保持 MPA 结构。

## 5. 禁忌 (Constraints)

* 禁止生成复杂的权限管理（如 Spring Security），目前只需要基础功能。
* 禁止过度设计，不要为了 100 本书的设计规模去搞微服务或分布式锁。
* 禁止在 Controller 层直接写复杂的业务 SQL。

## 6. 当前任务步骤

1. 首先，初始化 Spring Boot 项目结构。
2. 生成基于上述 Schema 的 Entity 类。
3. 创建基础的 CRUD 接口。

