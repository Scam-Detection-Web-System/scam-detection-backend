# Scam Detection Backend

# AnTiScaQ - Backend Service

**AnTiScaQ** là một nền tảng **Threat Intelligence (cảnh báo mối đe dọa)** giúp người dùng phát hiện sớm các dấu hiệu lừa đảo trực tuyến.

Hệ thống có khả năng:
- Xác minh độ uy tín
- Phân tích mức độ rủi ro
- Đưa ra cảnh báo sớm

Dữ liệu đầu vào bao gồm:
- Số điện thoại  
- Tên miền (domain)  
- Nội dung email / tin nhắn  

## Mô Tả Dự Án

**Online Scam Risk Detection System** là nền tảng web giúp người dùng nhận diện các nguy cơ lừa đảo từ sớm.

Hệ thống:
- Thu thập dữ liệu (scraping + cộng đồng)
- Phân tích bằng rule và dữ liệu thực tế
- Chấm điểm rủi ro
- Trả về cảnh báo kèm giải thích

> ⚠️ Hệ thống không đưa ra kết luận pháp lý, chỉ hỗ trợ cảnh báo và phòng tránh.

---

## Tech Stack

### Backend
- Java 21+
- Spring Boot 3
- Spring Security

### Database
- AWS RDS (MySQL)
- DynamoDB (OTP)

### ORM
- JPA / Hibernate

### Build Tool
- Maven

---

## AWS Services

- Cognito → Authentication (JWT)
- S3 → Lưu trữ file
- RDS → Database chính
- DynamoDB → OTP
- Bedrock → AI Chatbot

---

## Bảo Mật

- AWS Cognito (JWT)
- Validate input
- RBAC (Role-based access control)
- Secure API design

---

## Module Backend

- Authentication
- Scam Detection
- Risk Scoring
- Report System
- Quiz Module
- AI Chatbot
- Analytics

---

## Deployment
- Docker
- AWS Elastic Beanstalk

