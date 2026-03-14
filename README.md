# ThunderIM 分布式即时通讯系统

<p align="center">
  <img src="https://img.shields.io/badge/Java-17%2B-brightgreen" alt="Java">
  <img src="https://img.shields.io/badge/Spring%20Cloud-2021.0.5-brightgreen" alt="Spring Cloud">
  <img src="https://img.shields.io/badge/Netty-4.1.86-orange" alt="Netty">
  <img src="https://img.shields.io/badge/License-MIT-blue" alt="License">
</p>

## 项目简介

ThunderIM 是一个企业级分布式即时通讯系统，采用微服务架构设计，支持海量用户同时在线，提供单聊、群聊、消息存储、文件传输等核心功能。

## 技术架构

```
┌─────────────────────────────────────────────────────────────────┐
│                        Gateway (Spring Cloud Gateway)           │
└─────────────────────────────────────────────────────────────────┘
                                 │
    ┌──────────────┬──────────────┬──────────────┬───────────────┐
    │   User       │  Message     │   Friend     │    Group      │
    │   Service    │   Service    │   Service    │   Service     │
    └──────────────┴──────────────┴──────────────┴───────────────┘
                                 │
    ┌────────────────────────────────────────────────────────────────┐
    │                    IM Server (Netty + WebSocket)               │
    └────────────────────────────────────────────────────────────────┘
```

### 核心技术栈

| 分类 | 技术 |
|------|------|
| 微服务框架 | Spring Cloud Alibaba 2021.0.5.0 |
| 服务注册/配置 | Nacos 2.2.3 |
| 消息队列 | RocketMQ 4.9.4 |
| 缓存 | Redis Cluster 6.2.x |
| 数据库 | MySQL 8.0 + ShardingSphere 5.1.2 |
| RPC通信 | Dubbo 3.0.13 |
| 长连接 | Netty 4.1.86 |
| 限流熔断 | Sentinel 1.8.6 |
| 链路追踪 | SkyWalking 8.12.0 |
| 日志 | ELK (Elasticsearch + Logstash + Kibana) |
| 对象存储 | MinIO |

## 项目模块

```
thunder-im/
├── im-parent/                 # 父POM
├── im-common/                 # 公共模块
│   ├── im-common-core/       # 核心工具类
│   ├── im-common-redis/      # Redis封装
│   ├── im-common-dubbo/      # Dubbo封装
│   └── im-common-security/   # 安全模块
├── im-gateway/               # API网关
├── im-service/               # 业务服务
│   ├── im-user-service/     # 用户服务
│   ├── im-message-service/  # 消息服务
│   ├── im-friend-service/   # 好友服务
│   └── im-group-service/    # 群组服务
├── im-im-server/            # Netty WebSocket服务
├── im-file-service/         # 文件服务
└── docker/                  # Docker配置
```

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.8+
- Docker & Docker Compose

### 启动步骤

```bash
# 1. 克隆项目
git clone https://github.com/yourname/thunder-im.git
cd thunder-im

# 2. 启动基础设施 (MySQL, Redis, Nacos, RocketMQ等)
cd docker
docker-compose up -d

# 3. 编译项目
mvn clean install -DskipTests

# 4. 启动服务 (按顺序)
# 启动 Nacos -> Gateway -> User/Message/Friend/Group Service -> IM Server
```

## 核心特性

- **高性能消息推送** - Netty + WebSocket 长连接，支持百万级并发
- **分布式架构** - 微服务拆分，支持水平扩展
- **消息可靠投递** - 消息存储 + ACK确认机制
- **分库分表** - ShardingSphere 实现数据水平分片
- **限流熔断** - Sentinel 保障系统稳定性
- **全链路追踪** - SkyWalking 实时监控调用链路
- **统一日志** - ELK 集中式日志管理

## API 文档

启动服务后访问:

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Nacos Console: `http://localhost:8848/nacos` (admin/nacos)

## WebSocket 连接

```javascript
// 连接示例
const ws = new WebSocket('ws://localhost:8888/ws');

// 发送消息
ws.send(JSON.stringify({
  type: 'chat',
  fromUserId: '1001',
  toUserId: '1002',
  content: 'Hello!'
}));

// 心跳
setInterval(() => {
  ws.send(JSON.stringify({ type: 'ping' }));
}, 30000);
```

## 系统截图

(待补充)

## 贡献指南

欢迎提交 Pull Request，请确保:

1. 代码符合 Alibaba Java Coding Guidelines
2. 提交信息遵循 Conventional Commits 规范
3. 新功能包含对应单元测试

## 许可证

MIT License - see [LICENSE](LICENSE) for details.

## 联系方式

- Email: support@thunder-im.com
- Blog: https://thunder-im.com
