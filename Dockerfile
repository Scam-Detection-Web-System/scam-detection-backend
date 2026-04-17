# Base image Java
FROM eclipse-temurin:21-jdk-jammy

# Tạo thư mục app
WORKDIR /app

# Copy file jar vào container
COPY target/*.jar app.jar

# Expose port
EXPOSE 8080

# Run app12
ENTRYPOINT ["java","-jar","app.jar"]