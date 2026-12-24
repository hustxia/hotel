<div align="center">

# 国际酒店 · 酒店管理系统

**开箱即用的酒店全栈业务管理源码**

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3-6DB33F?logo=springboot)

![Vue](https://img.shields.io/badge/Vue-3-4FC08D?logo=vuedotjs)

![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql)

![License](https://img.shields.io/badge/License-MIT-blue)

</div>

> 面向酒店、民宿、公寓与连锁门店的预订、入住、收银、房务、会员和经营管理原型。前后端分离、模块清晰、初始化脚本齐全，适合二次开发、毕业设计、企业数字化选型与全栈开发学习。

[ English ](#english)

## 项目截图

| 登录页                              | 经营工作台                                  |
| -------------------------------- | -------------------------------------- |
| ![登录页](docs/images/01-login.png) | ![经营工作台](docs/images/02-dashboard.png) |

工作台覆盖出租率、房费收入、营业总收入、ADR / RevPAR、实时房态、在住客人、今日预抵与待办事项。

## 核心功能

| 业务域   | 已实现能力                    |
| ----- | ------------------------ |
| 客房与房价 | 酒店、楼栋、房型、房间、房价、换房管理      |
| 预订与入住 | 预订及预订房间、入住单、入住客人、渠道、协议客户 |
| 收银与账务 | 账单、账单明细、收款、退款、迷你吧消费      |
| 会员与客户 | 客人档案、会员、会员等级、协议客户        |
| 餐饮服务  | 餐饮订单及订单明细                |
| 房务与运营 | 保洁任务、维修工单、失物招领、投诉、班次     |
| 经营分析  | 每日营业报表、夜审、首页经营指标         |
| 组织与权限 | 员工、用户、角色、菜单、数据字典、流程定义与任务 |

### 不只是 CRUD

- **经营驾驶舱**：关键指标集中展示，实时房态与今日接待压力一屏掌握。
- **完整入住链路**：渠道 → 预订 → 入住 → 消费 → 收款 → 报表。
- **前后端权限衔接**：验证码登录、Token 会话、菜单与接口权限点。
- **工程基座完整**：统一返回、全局异常、分页、审计字段、雪花 ID、操作日志。
- **初始化即运行**：业务表、菜单、字典、流程及演示数据脚本随仓库提供。

## 技术栈

| 层次    | 技术                                                          |
| ----- | ----------------------------------------------------------- |
| 后端    | Java 21、Spring Boot 3、MyBatis-Plus、Spring Security 基座、Maven |
| 前端    | Vue 3、Element Plus、Vite 5、Vue Router、Vuex、Axios             |
| 数据与接口 | MySQL 8、MyBatis、SpringDoc / Swagger UI                      |
| 工程能力  | 参数校验、统一异常、逻辑删除、自动审计、登录限流、会话互踢                               |

## 快速开始-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

### 环境要求

- JDK 21+
- Maven 3.6+
- Node.js 18+
- MySQL 8+

### 1. 初始化数据库

在 MySQL 中执行以下脚本（按文件名顺序）：

```text
hotel_management-server/db/init_tables.sql
hotel_management-server/db/init_sys_user.sql
hotel_management-server/db/init_sys_flow.sql
hotel_management-server/db/dict.sql
hotel_management-server/db/init_menu.sql
hotel_management-server/d--------------------------------b--------------/----init_seed.sql
```

### 2. 配置并启动后端

```bash
cd hotel_management-server
cp src/main/resources/application-local.yml.example src/main/resources/application-local.yml
# 编辑 application-local.yml，填写数据库密码
mvn -DskipTests package
java -jar target/hotel_management-server.jar
```

后端默认端口：`8141`；接口文档：`http://127.0.0.1:8141/swagger-ui.html`。

也支持环境变量覆盖：`DB_URL`、`DB_USERNAME`、`DB_PASSWORD`。

### 3. 启动前端

```bash
cd hotel_management-web
npm install
npm run dev
```

访问 `http://127.0.0.1:9044`。开发服务器已配置 `/dev-api` 代理到后端 `8141`。

**演示账号**：`admin` / `admin123`（登录页提供默认演示入口）。正式部署前请立即修改默认密码。

## 项目结构

```text
hotel/
├── hotel_management-server/          # Spring Boot 后端
│   ├── db/                           # 建表、菜单、字典、流程、演示数据
│   └── src/main/java/com/hotel_management/
│       ├── common/                   # 认证、权限、审计、返回体、异常、分页
│       ├── entity/                   # 业务实体
│       ├── mapper/                   # 数据访问层
│       ├── service/                  # 业务服务
│       ├── controller/               # REST API
│       └── dto/ vo/                  # 请求与视图对象
├── hotel_management-web/             # Vue 3 前端
│   └── src/
│       ├── api/                      # 31 个业务 API 模块
│       ├── views/                    # 业务页面与系统管理
│       ├── router/                   # 路由与菜单生成
│       ├── store/                    # 用户与权限状态
│       └── utils/                    # 请求、权限、字典等工具
└── docs/images/                      # 项目展示截图
```

## 适用场景

- 酒店、民宿、宾馆、服务式公寓的客房与收银管理
- 预订、入住、退房、账务、会员一体化业务原型
- Java + Vue 全栈开发学习与企业项目二次开发
- 毕业设计、课程设计、技术选型演示

## 路线图

- [ ] 完善库存、采购、财务核算与成本分析域
- [ ] 增加营业报表可视化图表与多门店对比
- [ ] 补充 Docker Compose 一键部署
- [ ] 增加自动化集成测试与 CI
- [ ] 完善操作审计、数据备份与生产级权限矩阵

## 贡献与反馈

欢迎通过 [Issues](https://github.com/hustxia/hotel/issues) 提交问题、功能建议或改进方案。提交 PR 前请确保后端可编译、前端可构建，并说明变更背景与验证方式。

## 安全说明

本项目为业务原型，包含默认演示账号和本机开发配置。生产部署前请修改默认凭据、关闭演示登录入口、配置 HTTPS、数据库最小权限、备份策略及独立会话存储。

## License

本项目基于 [MIT License](LICENSE) 开源，可自由用于学习与二次开发。

---

## English

**Cloud Hotel Management System** — an open-source full-stack hotel management prototype built with Java 21, Spring Boot 3, Vue 3, Element Plus, and MySQL 8.

Modules include rooms and rates, reservations, check-in, billing and payments, guests and members, restaurant orders, housekeeping, maintenance, complaints, night audit, daily reports, employees, roles, menus, and workflow.

### Highlights

- Full-stack source code with 30 business tables and complete SQL initialization scripts
- Operational dashboard with occupancy, ADR, RevPAR, room status, and today's arrivals
- End-to-end journey: reservation → check-in → consumption → payment → reporting
- Captcha login, token sessions, menu permissions, and API permission points
- Unified API responses, pagination, validation, auditing, and exception handling
- Ideal for hotel / homestay / apartment management, learning, and custom development

### Quick start

1. Import the SQL files under `hotel_management-server/db/` in filename order.
2. Configure `application-local.yml` in the backend module.
3. Run the backend with Maven on port `8141`.
4. Run `npm install && npm run dev` in the frontend module.
5. Open `http://127.0.0.1:9044`.

Demo account: `admin` / `admin123`. Change it before any production use.

**Keywords:** hotel management, hotel PMS, 酒店管理系统, 民宿管理, 酒店预订, 入住管理, Spring Boot, Vue 3, MySQL, open source.
