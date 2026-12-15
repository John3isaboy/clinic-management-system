診所預約與看診管理系統
專案背景
本系統提供病患線上掛號、醫師排班管理、 看診記錄管理與櫃台報到功能。

此外結合 Spring AI， 提供症狀分析與衛教問答服務。

專案目標
病患可線上預約掛號
醫師可管理排班
櫃台可進行報到與叫號
AI 提供衛教問答
系統採用微服務架構
微服務拆分
User Service
負責：

使用者管理
病患資料
醫師資料
Appointment Service
負責：

預約掛號
排班管理
看診紀錄
Notification Service
負責：

預約通知
RabbitMQ 訊息通知
AI Service
負責：

Chat
Structured Output
Function Calling
RAG