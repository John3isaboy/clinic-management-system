# ERD 設計

## User

| 欄位 | 型態 | 說明 |
|------|------|------|
| id | Long | 主鍵 |
| username | String | 帳號 |
| email | String | 信箱 |
| role | String | 身分 |
| createdAt | DateTime | 建立時間 |

## Doctor

| 欄位 | 型態 | 說明 |
|------|------|------|
| id | Long | 主鍵 |
| name | String | 醫師姓名 |
| department | String | 科別 |
| specialty | String | 專長 |

## Patient

| 欄位 | 型態 | 說明 |
|------|------|------|
| id | Long | 主鍵 |
| userId | Long | 對應 User |
| name | String | 病患姓名 |
| phone | String | 電話 |
| birthDate | Date | 出生日期 |

## Schedule 

| 欄位 | 型態 | 說明 | 
|------|------|------|
| id | Long | 主鍵 |
| doctorId | Long | 醫師 ID |
| date | Date | 看診日期 |
| startTime | Time | 開始時間 |
| endTime | Time | 結束時間 |
| quota | Integer | 可掛號人數 |

## Appointment

| 欄位 | 型態 | 說明 |
|------|------|------|
| id | Long | 主鍵 |
| patientId | Long | 病患 ID |
| scheduleId | Long | 排班 ID |
| status | String | 掛號狀態 |
| createdAt | DateTime | 建立時間 |

## VisitRecord
| 欄位 | 型態 | 說明 |
|------|------|------|
| id | Long | 主鍵 |
| appointmentId | Long | 掛號單 ID |
| diagnosis | String | 診斷內容 |
| note | String | 看診備註 |
| createdAt | DateTime | 建立時間 |