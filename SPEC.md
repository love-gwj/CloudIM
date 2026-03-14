# IM-Cloud 分布式即时通讯系统 - 技术规范文档

## 1. 项目概述

**项目名称**: IM-Cloud (即时通讯云平台)  
**项目类型**: 分布式微服务后端系统  
**核心功能**: 支持海量用户即时通讯的分布式系统，包含单聊、群聊、消息存储、用户管理、文件传输等功能  
**目标用户**: 需要即时通讯能力的企业和开发者

## 2. 技术栈架构

### 2.1 核心框架
| 类别 | 技术选型 | 版本 |
|------|---------|------|
| 微服务框架 | Spring Cloud Alibaba | 2021.0.5.0 |
| 服务注册/配置中心 | Nacos | 2.2.3 |
| 消息队列 | RocketMQ | 4.9.4 |
| 分布式缓存 | Redis Cluster | 6.2.x |
| 分布式锁 | Redisson | 3.18.0 |
| 数据库 | MySQL | 8.0.x |
| 分库分表 | ShardingSphere (Sharding-JDBC) | 5.1.2 |
| RPC通信 | Dubbo | 3.0.13 |
| 网关 | Spring Cloud Gateway | 2021.0.5 |

### 2.2 通讯层
| 类别 | 技术选型 | 版本 |
|------|---------|------|
| 长连接 | Netty | 4.1.86.Final |
| WebSocket | Spring WebSocket / Netty WebSocket | - |
| 序列化 | Protobuf | 3.21.1 |
| 协议 | 自定义IM协议 (基于Protobuf) | v1.0 |

### 2.3 安全与认证
| 类别 | 技术选型 | 版本 |
|------|---------|------|
| 认证 | JWT (JJWT) | 0.11.5 |
| 密码加密 | BCrypt | - |

### 2.4 高可用与监控
| 类别 | 技术选型 | 版本 |
|------|---------|------|
| 限流熔断 | Sentinel | 1.8.6 |
| 链路追踪 | SkyWalking | 8.12.0 |
| 监控 | Prometheus + Grafana | - |
| 日志收集 | ELK (Elasticsearch + Logstash + Kibana) | 7.17.x |

### 2.5 文件存储
| 类别 | 技术选型 | 版本 |
|------|---------|------|
| 对象存储 | MinIO | 2023.x |

## 3. 模块架构

```
im-parent (父POM)
├── im-common (公共模块)
│   ├── im-common-core (核心工具)
│   ├── im-common-redis (Redis封装)
│   ├── im-common-dubbo (Dubbo封装)
│   └── im-common-security (安全模块)
├── im-register (注册中心 - Nacos内置)
├── im-gateway (API网关)
├── im-service (业务服务)
│   ├── im-user-service (用户服务)
│   ├── im-message-service (消息服务)
│   ├── im-friend-service (好友服务)
│   └── im-group-service (群组服务)
├── im-im-server (Netty WebSocket服务)
├── im-file-service (文件服务)
└── im-monitor (监控配置)
```

## 4. 核心业务流程

### 4.1 用户登录流程
1. 用户请求登录 (用户名+密码)
2. 网关路由到用户服务
3. 用户服务验证密码，生成JWT Token
4. 返回Token和用户信息
5. 客户端使用Token建立WebSocket连接

### 4.2 消息发送流程
1. 客户端通过WebSocket发送消息到IM-Server
2. IM-Server验证Token，解析消息内容
3. 消息通过RocketMQ异步存储到数据库
4. 消息通过Redis推送或MQ转发给目标用户
5. 目标用户WebSocket收到消息

### 4.3 群消息流程
1. 发送群消息到IM-Server
2. 查询群成员列表
3. 逐个推送消息给在线成员
4. 离线成员通过MQ异步推送

## 5. 数据库设计

### 5.1 分库分表策略
- 按用户ID哈希分片 (4库4表)
- 消息表按月份分表

### 5.2 核心表结构
- `im_user`: 用户表
- `im_friend`: 好友关系表
- `im_group`: 群组表
- `im_group_member`: 群成员表
- `im_message`: 消息表

## 6. 接口规范

### 6.1 REST API
- 基础路径: `/api/v1/`
- 统一响应格式: `{ "code": 0, "message": "success", "data": {} }`
- 认证: Header中传递 `Authorization: Bearer <token>`

### 6.2 WebSocket消息协议
- 握手: HTTP升级为WebSocket
- 心跳: Ping/Pong帧
- 消息格式: Protobuf二进制

## 7. 部署架构

### 7.1 容器化部署
- 所有服务Docker化
- 使用Docker Compose编排
- 使用Docker Swarm或K8s生产部署

### 7.2 基础设施
- Nacos: 8848 (HTTP), 9848 (RPC)
- RocketMQ: 9876 (Console), 8080 (Broker)
- Redis: 6379 (Cluster模式)
- MinIO: 9000 (API), 9001 (Console)
- ELK: 5601 (Kibana)
- SkyWalking: 11800 (Agent), 12800 (OAP)
- Grafana: 3000

## 8. 开发规范

- 代码风格: Alibaba Java Coding Guidelines
- Git提交: Conventional Commits
- 文档: Markdown格式
- 注释: 中文为主，关键API英文

## 9. 预期产出

1. 完整的Maven多模块项目源码
2. Docker Compose一键部署配置
3. 各服务配置文件
4. 数据库初始化脚本
5. 部署文档和API手册
