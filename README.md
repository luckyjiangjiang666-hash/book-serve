# 极简图书管理系统 (Simple LMS)

一个轻量级的Web图书管理应用程序，专注于书籍状态的实时追踪，让"谁在什么时候借了什么书"一目了然。

## 技术栈

- **Java**: 17+
- **Spring Boot**: 4.0.0
- **Spring Data JPA**: 数据持久层
- **Thymeleaf**: 服务端模板引擎
- **MySQL**: 8.0+ 数据库
- **Lombok**: 简化Java代码
- **Maven**: 项目构建工具

## 核心功能

### 图书管理
- 图书入库（书名、作者、ISBN、分类）
- 库存查看（实时显示在库/借出状态）
- 图书信息编辑和删除

### 借还流程
- 借书登记（关联图书ID与读者ID，自动记录时间）
- 还书处理（自动恢复图书为在库状态）
- 借阅记录查询

### 读者管理
- 读者信息录入（姓名、联系方式）
- 读者信息维护

### 仪表盘
- 实时显示图书总数
- 当前借出数量统计
- 读者总数统计


## 数据库设计

### books 表
```sql
CREATE TABLE books (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL,
    author VARCHAR(60) NOT NULL,
    isbn VARCHAR(13) NOT NULL UNIQUE,
    status INT NOT NULL  -- 0: 在库, 1: 借出
);
```

### members 表
```sql
CREATE TABLE members (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(60) NOT NULL,
    phone VARCHAR(20) NOT NULL
);
```

### borrow_records 表
```sql
CREATE TABLE borrow_records (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    book_id BIGINT NOT NULL,
    member_id BIGINT NOT NULL,
    borrow_date DATETIME NOT NULL,
    return_date DATETIME NULL,
    CONSTRAINT fk_borrow_book FOREIGN KEY (book_id) REFERENCES books(id),
    CONSTRAINT fk_borrow_member FOREIGN KEY (member_id) REFERENCES members(id)
);
```

## 快速开始

### 环境要求
- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 安装步骤

1. **克隆项目**
```bash
git clone <your-repository-url>
cd book-serve
```

2. **配置数据库**
   
   编辑 `src/main/resources/application-mysql.properties`，修改数据库连接信息：
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/book_serve?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Shanghai&characterEncoding=UTF-8&createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=your_password
```

3. **构建项目**
```bash
mvn clean install
```

4. **运行应用**
```bash
mvn spring-boot:run
```

或者直接运行打包后的JAR文件：
```bash
java -jar target/book-serve-0.0.1-SNAPSHOT.jar
```

5. **访问应用**
打开浏览器访问：`http://localhost:8080`

## 环境变量配置

支持通过环境变量配置数据库连接：

- `MYSQL_URL`: 数据库连接URL
- `MYSQL_USER`: 数据库用户名
- `MYSQL_PASSWORD`: 数据库密码
- `SPRING_PROFILES_ACTIVE`: Spring配置文件（默认：mysql）

示例：
```bash
export MYSQL_URL="jdbc:mysql://localhost:3306/book_serve?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Shanghai"
export MYSQL_USER="root"
export MYSQL_PASSWORD="your_password"
mvn spring-boot:run
```

## 业务规则

- **图书状态管理**：图书状态分为"在库"(0)和"借出"(1)
- **借书限制**：只能借阅状态为"在库"的图书
- **删除限制**：借出状态的图书不能被删除
- **ISBN唯一性**：每本书的ISBN必须唯一
- **数据校验**：使用Hibernate Validator进行数据合法性检查

## API接口

### 页面路由
- `GET /` - 首页仪表盘
- `GET /books` - 图书列表页面
- `GET /members` - 读者列表页面
- `GET /borrows` - 借阅记录页面

### REST API
- `GET /api/books` - 获取所有图书
- `POST /api/books` - 创建新图书
- `PUT /api/books/{id}` - 更新图书信息
- `DELETE /api/books/{id}` - 删除图书
- `GET /api/members` - 获取所有读者
- `POST /api/members` - 创建新读者
- `PUT /api/members/{id}` - 更新读者信息
- `DELETE /api/members/{id}` - 删除读者
- `GET /api/borrows` - 获取所有借阅记录
- `POST /api/borrows` - 创建借阅记录
- `PUT /api/borrows/{id}/return` - 归还图书

## 开发规范

### 代码架构
采用经典的MVC分层架构：
- **Controller层**：处理HTTP请求，参数接收和响应
- **Service层**：核心业务逻辑
- **Repository层**：数据访问
- **Entity层**：数据库实体映射

### 代码风格
- 遵循Google Java Style Guide
- 使用Lombok简化代码
- 统一异常处理（@RestControllerAdvice）
- 数据库表名使用下划线命名，Java类名使用大驼峰

## 许可证

MIT License

## 联系方式

如有问题或建议，请提交Issue或Pull Request。
