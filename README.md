# 酒店管理系统

酒店管理系统前后端源码，包含客房、预订、入住、账务、会员、餐饮、房务、投诉、维修、夜审及系统管理等功能模块。

## 技术栈

- 后端：Java 21、Spring Boot 3、MyBatis-Plus、MySQL 8
- 前端：Vue 3、Element Plus、Vite
- 认证：验证码登录、Token 会话

## 目录结构

```text
hotel_management-server/   # 后端服务、实体、Mapper、业务接口、数据库初始化脚本
hotel_management-web/      # Vue 前端、路由、页面、API 客户端
```

## 快速启动

### 1. 初始化数据库

创建 MySQL 数据库后，按顺序执行 `hotel_management-server/db/` 下的初始化脚本。数据库连接配置请复制 `application-local.yml.example` 为 `application-local.yml`，再填写本机数据库账号和密码。

### 2. 启动后端

```bash
cd hotel_management-server
mvn -DskipTests package
java -jar target/hotel_management-server.jar
```

默认端口：`8141`。

### 3. 启动前端

```bash
cd hotel_management-web
npm install
npm run dev
```

默认访问地址：`http://127.0.0.1:9044`，开发接口通过 `/dev-api` 代理到后端。

## 说明

- `target/`、`dist/`、`node_modules/`、日志及本机私有配置均不纳入版本控制。
- 生产部署前请修改默认数据库配置、会话密钥和初始管理员密码，并按实际业务补齐权限与备份策略。
