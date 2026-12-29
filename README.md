# 社区问答与文章管理系统

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/52378) · [GitHub](https://github.com/ouyangxiaobai/community-questions-vue) · [Gitee](https://gitee.com/asdfasdasdfe/community-questions-vue)

项目按 Maven 模块划分接口、应用服务、领域逻辑、基础设施与门户。FaqInfoController 处理问答详情，ArticleInfoController 负责文章，MessageController 对应站内消息。

## 原项目运行截图

以下界面来自项目的运行记录，初始化空库后需另行准备本地测试数据。

### 社区内容列表

![社区内容列表](docs/1.png)

### 问答浏览

![问答浏览](docs/2.png)

### 内容编辑

![内容编辑](docs/3.png)

### 文章与讨论

![文章与讨论](docs/4.png)

### 管理端列表

![管理端列表](docs/5.png)

## 初始化数据库

[SQL 脚本](schema.sql) 包含 13 张表的结构。请从仓库根目录启动 MySQL 客户端，使用独立的空库。

~~~sql
CREATE DATABASE forum CHARACTER SET utf8mb4;
USE forum;
SOURCE schema.sql;
~~~

## 部署应用

先配置 FORUM_MD5_PRE_KEY 和 FORUM_MD5_POST_KEY 两个独立的本地环境变量。旧版口令处理仅适合隔离演示。用 JDK 8 在根目录执行 `mvn clean install -DskipTests`。修改 [启动配置](forum-starter/src/main/resources/application.properties)，从 forum-starter 启动 ForumJavaApplication，默认端口为 8080。邮件、七牛存储和 GitHub 登录需独立配置。

[Vue 前端](forum-portal/src/main/forum-vue/package.json) 在 forum-portal/src/main/forum-vue。将 babelrc.json、eslintrc.js 和 postcssrc.js 分别恢复成 .babelrc、.eslintrc.js 和 .postcssrc.js，执行 `npm install` 和 `npm run dev`。

请勿将本机数据库口令提交到仓库。

## 功能检查

用两个测试账号分别提问和回复，确认列表与详情同步。再创建一篇文章，检查编辑前后的标题和正文。

## 许可与验证范围

自有代码采用 [MIT](LICENSE) 许可，第三方声明与许可保留。安装步骤根据源码和原目录整理，未完成部署测试。旧版框架仅建议在隔离的本地环境中使用。
