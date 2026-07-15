# Xiaomi Store - 小米商城后端服务

基于 Spring Boot + MyBatis 构建的小米商城后端管理系统，提供商品、购物车、收藏、订单等核心电商功能的 RESTful API。

## 技术栈

| 技术 | 版本 | 说明 |
|------|------|------|
| Spring Boot | 2.7.5 | 核心框架 |
| MyBatis | 2.1.0 | ORM 持久层框架 |
| MySQL | 8.x | 关系型数据库 |
| PageHelper | 1.4.3 | 分页插件 |
| Lombok | - | 简化代码 |
| Log4j | 1.3.8 | 日志框架 |
| Java | 8 | 开发语言 |

## 项目结构

```
store-sever/
├── src/main/java/com/mashang/practice/
│   ├── controller/          # 控制层（API 接口）
│   │   ├── CartController       # 购物车接口
│   │   ├── CollectController    # 收藏接口
│   │   ├── OrdersController     # 订单接口
│   │   └── ProductController    # 商品接口
│   ├── domain/                # 数据模型
│   │   ├── entity/                # 实体类
│   │   ├── param/                 # 请求参数类
│   │   └── vo/                    # 视图返回类
│   ├── mapper/                # 数据访问层
│   ├── service/               # 业务逻辑层
│   ├── util/                  # 工具类
│   └── PracticeApplication.java   # 启动类
├── src/main/resources/
│   ├── mapper/                # MyBatis XML 映射文件
│   ├── application.yml        # 应用配置
│   └── log4j.properties       # 日志配置
└── pom.xml                    # Maven 依赖管理
```

## 功能模块

- **商品管理**: 商品的增删改查、分页查询
- **购物车管理**: 添加商品到购物车、修改数量、删除、查看购物车
- **收藏管理**: 商品收藏、取消收藏、查看收藏列表
- **订单管理**: 创建订单、查看订单详情、订单列表查询

## 环境要求

- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+

## 快速开始

### 1. 克隆项目

```bash
git clone <your-repository-url>
cd xiaomi-store
```

### 2. 创建数据库

```sql
CREATE DATABASE java82-xiaomi CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
```

### 3. 修改配置

编辑 `store-sever/src/main/resources/application.yml`，根据实际情况修改数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/java82-xiaomi?userSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: your_password
```

### 4. 运行项目

```bash
cd store-sever
mvn clean install
mvn spring-boot:run
```

或者运行打包后的 JAR：

```bash
mvn clean package
java -jar target/practice-0.0.1-SNAPSHOT.jar
```

### 5. 访问服务

项目启动后，访问地址为：`http://localhost:8080`

## 许可证

MIT License
