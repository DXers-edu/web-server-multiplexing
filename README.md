# AWS를 이용한 시스템 설계 및 구축과 배포

## 🏁 웹 서버 다중화
**소스코드**: Spring boot (Thymeleaf) 소스코드

---

## 📖 프로젝트 소개
이 저장소에는 Spring Boot와 Thymeleaf를 활용한 기본 웹 애플리케이션 샘플 소스코드를 포함하고 있습니다.  
강의를 통해 AWS 환경에 시스템을 설계, 구축, 배포하는 과정을 다중 서버에서의 실행 방식을 체험할 수 있습니다.

---

## 🛠️ 사용 기술
- Java 21
- Spring Boot 3.4.6
- Thymeleaf
- Spring Data JPA
- Spring Security
- MySQL
- Gradle

---

## 🚀 빌드 및 실행
1. 저장소 클론  
   ```bash
   git clone https://github.com/DXers-edu/web-server-multiplexing.git
   cd web-server-multiplexing
   ```

2. 프로젝트 빌드  
   ```bash
   ./gradlew clean build
   ```

3. 애플리케이션 실행  
   ```bash
   ./gradlew bootRun
   ```

---

## ⚙️ 설정 변경 (중요!)
`src/main/resources/application.properties` 파일

```properties
spring.application.name=web-server-multiplexing

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://데이터베이스서버프라이빗IP:3306/web_server_multiplexing?createDatabaseIfNotExist=true&serverTimezone=UTC&characterEncoding=UTF-8
spring.datasource.username=prd_user
spring.datasource.password=StrongP!ssw0rd
spring.jpa.hibernate.ddl-auto=update
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
```
  
`/etc/systemd/system/web-server-multiplexing.service` 파일

```plaintext
[Unit]
Description=Web Server Multiplexing Application
After=network.target
[Service]
User=ubuntu
WorkingDirectory=/opt/web-server-multiplexing
ExecStart=/usr/bin/java -jar /opt/web-server-multiplexing/app.jar
SuccessExitStatus=143
Restart=on-failure
RestartSec=10
StandardOutput=file:/opt/web-server-multiplexing/logs/app.log
StandardError=file:/opt/web-server-multiplexing/logs/app-error.log
[Install]
WantedBy=multi-user.target
```

---

## 📜 라이선스
MIT License  
