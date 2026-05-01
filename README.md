# 🩺 爱民医生（Aimin）

基于 **Spring AI + Spring Cloud** 实现的私有化部署多模态医疗 AI 应用实战项目 🚀

---

## 📌 项目介绍

项目名称：**爱民医生（Aimin）**

本项目是一个基于 **Spring Cloud 微服务架构** 的智能医疗问诊系统，通过集成多种大模型能力，实现完整的 AI 应用闭环。

- 前后端分离架构
- 多模型集成（对话 + 向量 + 多模态）
- 支持私有化部署

👉 前端：Vue3 + Element Plus  
👉 后端：Spring Boot + Spring Cloud

---

## 🤖 AI 相关技术

- **Spring AI**：1.0.0-M8  
- **Chat Model**：qwen2.5-1m:latest  
- **Embedding Model**：gme-Qwen2-VL-2B-Instruct  
- **推理平台**：Ollama（后续接入 vLLM）  
- **向量数据库**：Milvus  

🚧 规划中：
- Spring AI MCP Server / Client

---

## 🧱 后端技术栈

- JDK 21
- Spring Boot 3
- Spring Cloud 2024.0.0
- Spring Cloud Alibaba 2023.0.1.0
- Nacos 2.4.3
- Sa-Token 1.39.0
- MyBatis-Plus 3.5.9
- Elasticsearch 8.9.0
- Redis 7.0.11
- RabbitMQ 4.0.5
- Caffeine 3.1.8
- MySQL 8.0
- Canal 1.1.7
- MongoDB

---

## 🎨 前端技术栈

- Vue3
- Vite
- Element Plus
- Axios
- Pinia
- 微信小程序（原生开发）

---

## 🔧 其他能力

- 阿里云图形验证码
- 微信支付

---

## 🏗️ 项目架构

项目采用微服务架构，主要模块如下：

### 核心服务

- `aimin-admin`：后台管理服务  
- `aimin-gateway`：网关服务（路由 + 过滤）  
- `aimin-auth`：认证服务（登录 / 权限）  
- `aimin-ai`：AI 核心服务  
- `aimin-drug`：药品服务  
- `aimin-search`：搜索服务  
- `aimin-canal`：数据同步服务  

---

### 通用组件（common）

#### 子模块：

- `aimin-base`：基础组件  
- `aimin-cache`：二级缓存组件（自研）  
- `aimin-ds`：多数据源组件  
- `aimin-es`：Elasticsearch 组件  
- `aimin-file`：文件服务（当前 OSS，后续 MinIO）  
- `aimin-generator`：代码生成器  
- `aimin-mongo`：MongoDB 组件  
- `aimin-mq`：消息队列组件（RabbitMQ，后续 Kafka）  
- `aimin-redis`：Redis 组件  
- `aimin-satoken`：认证组件（支持多账号体系）  

---

## 🚀 项目特点

- ✅ 基于 Spring AI 的真实 AI 应用落地
- ✅ 微服务架构设计（可扩展性强）
- ✅ 支持多模型 + 多模态能力
- ✅ 向量数据库 + 检索增强（RAG）
- ✅ 完整的企业级技术栈

---

## 📌 后续规划

- 接入 vLLM 提升推理性能
- 完成 MCP Server / Client
- 引入 Kafka 替换部分 MQ 场景
- 支持 MinIO 文件系统

---

## ⭐ Star 支持

如果觉得项目不错，欢迎点个 ⭐ 支持一下！
