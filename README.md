# Project Description
---

**AnTiScaQ** là một nền tảng **Threat Intelligence tích hợp**, được thiết kế nhằm bảo vệ người dùng bằng cách xác minh độ uy tín và mức độ rủi ro của các đối tượng như số điện thoại, email và tên miền. Hệ thống tự động hóa toàn bộ quy trình OSINT (Open Source Intelligence), từ thu thập dữ liệu, tiếp nhận báo cáo từ cộng đồng đến chấm điểm rủi ro.

## Tính Năng Chính

###  Phát Hiện Rủi Ro Lừa Đảo
- Phân tích các dữ liệu đầu vào:
  - Số điện thoại  
  - Tên miền (Domain)  
  - URL  
  - Nội dung email / tin nhắn  
- Phát hiện các dấu hiệu đáng ngờ dựa trên rule và dữ liệu thực tế
> ⚠️ Hệ thống không đưa ra kết luận pháp lý, chỉ hỗ trợ cảnh báo và phòng tránh.
---

###  Hệ Thống Cảnh Báo Mức Độ Rủi Ro
- Phân loại các đối tượng theo mức độ nguy hiểm:
  - LOW / MEDIUM / HIGH  
- Cung cấp cảnh báo kèm giải thích nguyên nhân

---

###  Báo Cáo Cộng Đồng & Kiểm Duyệt
- Cho phép người dùng gửi báo cáo lừa đảo  
- Hệ thống tổng hợp và xây dựng cơ sở dữ liệu từ cộng đồng  
- Admin kiểm duyệt để đảm bảo chất lượng dữ liệu  

---

###  Chatbot Hỗ Trợ An Toàn
- Tích hợp AI sử dụng Amazon Bedrock  
- Hỗ trợ:
  - Tư vấn phòng tránh lừa đảo  
  - Trả lời câu hỏi theo ngữ cảnh  

---

###  Module Học Tập & Quiz
- Cung cấp nội dung giúp người dùng nhận diện scam  
- Hệ thống quiz:
  - Theo từng chủ đề  
  - Tính điểm  
  - Đưa ra feedback theo kết quả  

---

### 🌐 Cảnh Báo Qua Extension Trình Duyệt
- Tích hợp với browser extension  
- Cảnh báo người dùng khi truy cập website có rủi ro  

---

## Tech Stack

### Backend
- Java 21+
- Spring Boot 3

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

