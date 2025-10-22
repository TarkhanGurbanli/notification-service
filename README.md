# 📧 Professional Notification Service - Complete Guide

Modern və professional email notification service Spring Boot, Gradle və Java Mail Sender ilə hazırlanmış layihə.

## 📑 Mündəricat

1. [Xüsusiyyətlər](#-xüsusiyyətlər)
2. [Texnologiyalar](#-texnologiyalar)
3. [Layihə Strukturu](#-layihə-strukturu)
4. [Quraşdırma](#-quraşdırma)
5. [Email Göndərmə Növləri](#-email-göndərmə-növləri)
6. [Batch Email Göndərmə](#-batch-email-göndərmə-detallı)
7. [Async Email Göndərmə](#-async-email-göndərmə-detallı)
8. [Template System](#-template-system)
9. [Attachment Göndərmə](#-attachment-göndərmə)
10. [Docker Setup](#-docker-setup)
11. [API Documentation](#-api-documentation)
12. [Best Practices](#-best-practices)

---

## 🎯 Xüsusiyyətlər

### ✅ Əsas funksiyalar
- **Simple Email**: Sadə text və ya HTML email göndərmə
- **Template Email**: Thymeleaf template engine ilə dinamik email-lər
- **Attachment Support**: Fayl əlavə etmə (Base64 encoded)
- **CC/BCC Support**: Karbonkopiya göndərmə
- **Batch Processing**: Çoxlu email-i bir sorğuda göndərmə
- **Async Processing**: Asynchronous email göndərmə (performans üçün)
- **Retry Mechanism**: Uğursuz göndərmələr üçün avtomatik yenidən cəhd
- **Validation**: Jakarta Bean Validation ilə input yoxlama
- **Exception Handling**: Global exception handler ilə error idarəetmə
- **Logging**: Detallı logging hər addımda

### 🎨 Code Quality
- **Records**: Immutable DTO-lar Java Records ilə
- **Best Practices**: Spring Boot best practices
- **Testing**: Unit və Integration testlər
- **Documentation**: Comprehensive JavaDoc və README

---

## 🛠 Texnologiyalar

| Texnologiya | Versiya | Məqsəd |
|-------------|---------|--------|
| Java | 17 | Core language |
| Spring Boot | 3.2.0 | Framework |
| Gradle | 8.x | Build tool |
| Spring Mail | - | Email göndərmə |
| Thymeleaf | - | Template engine |
| Jakarta Validation | - | Input validation |
| Lombok | - | Boilerplate code azaltmaq |
| JUnit 5 | - | Unit testing |
| Mockito | - | Mocking framework |

---

## 📁 Layihə Strukturu

```
notification-service/
├── src/
│   ├── main/
│   │   ├── java/com/example/notificationservice/
│   │   │   ├── config/                          # Konfiqurasiya sinifləri
│   │   │   │   ├── AsyncConfiguration.java      # Async thread pool config
│   │   │   │   ├── TemplateConfiguration.java   # Thymeleaf config
│   │   │   │   ├── MailProperties.java          # Mail properties (record)
│   │   │   │   ├── RetryProperties.java         # Retry settings (record)
│   │   │   │   └── AsyncProperties.java         # Async settings (record)
│   │   │   │
│   │   │   ├── controller/                      # REST Controllers
│   │   │   │   └── EmailController.java         # Email API endpoints
│   │   │   │
│   │   │   ├── dto/                             # Data Transfer Objects (Records)
│   │   │   │   ├── EmailRequest.java            # Sadə email request
│   │   │   │   ├── TemplateEmailRequest.java    # Template email request
│   │   │   │   ├── EmailResponse.java           # Email response
│   │   │   │   ├── AttachmentDto.java           # Attachment data
│   │   │   │   ├── BatchEmailRequest.java       # Batch request
│   │   │   │   ├── BatchEmailResponse.java      # Batch response
│   │   │   │   └── ErrorResponse.java           # Error response
│   │   │   │
│   │   │   ├── exception/                       # Exception handling
│   │   │   │   ├── NotificationException.java   # Base exception
│   │   │   │   ├── EmailSendException.java      # Email send error
│   │   │   │   ├── TemplateNotFoundException.java
│   │   │   │   ├── TemplateRenderException.java
│   │   │   │   ├── AttachmentException.java
│   │   │   │   └── GlobalExceptionHandler.java  # Global exception handler
│   │   │   │
│   │   │   ├── service/                         # Business Logic
│   │   │   │   └── EmailService.java            # Core email service
│   │   │   │
│   │   │   └── NotificationServiceApplication.java  # Main class
│   │   │
│   │   └── resources/
│   │       ├── templates/email/                 # Email templates
│   │       │   └── welcome.html                 # Welcome email template
│   │       └── application.yml                  # Configuration
│   │
│   └── test/                                    # Test sinifləri
│       └── java/com/example/notificationservice/
│           ├── service/
│           │   └── EmailServiceTest.java        # Unit tests
│           └── controller/
│               └── EmailControllerIntegrationTest.java  # Integration tests
│
├── docker-compose.yml                           # Docker setup
├── Dockerfile                                   # Docker image
├── build.gradle                                 # Gradle config
└── README.md                                    # Bu fayl
```

---

## 🚀 Quraşdırma

### Addım 1: Gmail Konfiqurasiyası

Gmail istifadə etmək üçün **App Password** yaratmalısınız:

1. **Google Account-a** daxil olun: https://myaccount.google.com/
2. **Security** bölməsinə keçin
3. **2-Step Verification** aktivləşdirin (məcburidir)
4. **App passwords** yaradın:
   - Select app: **Mail**
   - Select device: **Other** (Custom name: "Notification Service")
   - **Generate** düyməsini basın
5. Yaradılan 16 simvol parolü kopyalayın

### Addım 2: Environment Variables

Linux/Mac:
```bash
export MAIL_USERNAME=your-email@gmail.com
export MAIL_PASSWORD=xxxx-xxxx-xxxx-xxxx  # App password
export MAIL_FROM=noreply@example.com
export MAIL_FROM_NAME="My Notification Service"
```

Windows (CMD):
```cmd
set MAIL_USERNAME=your-email@gmail.com
set MAIL_PASSWORD=xxxx-xxxx-xxxx-xxxx
set MAIL_FROM=noreply@example.com
set MAIL_FROM_NAME=My Notification Service
```

Windows (PowerShell):
```powershell
$env:MAIL_USERNAME="your-email@gmail.com"
$env:MAIL_PASSWORD="xxxx-xxxx-xxxx-xxxx"
$env:MAIL_FROM="noreply@example.com"
$env:MAIL_FROM_NAME="My Notification Service"
```

### Addım 3: Build və Run

```bash
# Build
./gradlew clean build

# Run
./gradlew bootRun

# Və ya JAR ilə
java -jar build/libs/notification-service-1.0.0.jar
```

Aplikasiya `http://localhost:8080` ünvanında işləyəcək.

---

## 📧 Email Göndərmə Növləri

### 1️⃣ Sadə Text Email

**Request:**
```bash
curl -X POST http://localhost:8080/api/v1/notifications/email/send \
  -H "Content-Type: application/json" \
  -d '{
    "to": ["recipient@example.com"],
    "subject": "Hello World",
    "body": "This is a simple text email.",
    "isHtml": false
  }'
```

**Response:**
```json
{
  "success": true,
  "message": "Email sent successfully",
  "messageId": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "timestamp": 1706284800000
}
```

### 2️⃣ HTML Email

**Request:**
```bash
curl -X POST http://localhost:8080/api/v1/notifications/email/send \
  -H "Content-Type: application/json" \
  -d '{
    "to": ["recipient@example.com"],
    "cc": ["manager@example.com"],
    "bcc": ["archive@example.com"],
    "subject": "HTML Newsletter",
    "body": "<h1>Welcome!</h1><p>This is an <strong>HTML</strong> email with <a href=\"https://example.com\">links</a>.</p>",
    "isHtml": true
  }'
```

### 3️⃣ Template Email

**Request:**
```bash
curl -X POST http://localhost:8080/api/v1/notifications/email/send-template \
  -H "Content-Type: application/json" \
  -d '{
    "to": ["newuser@example.com"],
    "subject": "Welcome to Our Platform!",
    "templateName": "welcome",
    "variables": {
      "username": "John Doe",
      "email": "john.doe@example.com",
      "registrationDate": "2024-01-15",
      "actionUrl": "https://example.com/activate?token=abc123"
    }
  }'
```

**Nəticə:** `welcome.html` template-i yuxarıdakı dəyişənlərlə render edilir və HTML email göndərilir.

---

## 📦 Batch Email Göndərmə (Detallı)

### Batch email nədir?

**Batch email göndərmə** - bir sorğuda çoxlu email-i göndərmək deməkdir. Bu metod aşağıdakı hallarda istifadə olunur:

- **Newsletter** - minlərlə istifadəçiyə eyni məzmun
- **Notification** - bir hadisə haqqında çox istifadəçiyə xəbərdarlıq
- **Report** - müxtəlif departamentlərə hesabat
- **Marketing** - toplu kampaniya

### Batch-in üstünlükləri

✅ **Effektivlik**: Bir request-də çoxlu email  
✅ **Performance**: Server yükü azalır  
✅ **Monitoring**: Bütün göndərmələr bir response-da  
✅ **Atomicity**: Hər email müstəqil - biri uğursuz olsa digərləri göndərilir

### Batch Email Request

```bash
curl -X POST http://localhost:8080/api/v1/notifications/email/send-batch \
  -H "Content-Type: application/json" \
  -d '{
    "emails": [
      {
        "to": ["user1@example.com"],
        "subject": "Monthly Report - January",
        "body": "Dear User 1, please find your January report...",
        "isHtml": false
      },
      {
        "to": ["user2@example.com"],
        "subject": "Monthly Report - January",
        "body": "<h2>Dear User 2</h2><p>Your report is ready...</p>",
        "isHtml": true
      },
      {
        "to": ["user3@example.com"],
        "cc": ["manager@example.com"],
        "subject": "Monthly Report - January",
        "body": "Dear User 3, here is your summary...",
        "isHtml": false
      }
    ]
  }'
```

### Batch Response

```json
{
  "total": 3,
  "successful": 2,
  "failed": 1,
  "results": [
    {
      "success": true,
      "message": "Email sent successfully",
      "messageId": "msg-001",
      "timestamp": 1706284800000
    },
    {
      "success": true,
      "message": "Email sent successfully",
      "messageId": "msg-002",
      "timestamp": 1706284801000
    },
    {
      "success": false,
      "message": "Invalid email address",
      "messageId": null,
      "timestamp": 1706284802000
    }
  ]
}
```

### Batch necə işləyir? (Behind the scenes)

```java
// EmailService.java
public BatchEmailResponse sendBatchEmails(BatchEmailRequest request) {
    List<EmailResponse> results = new ArrayList<>();
    int successful = 0;
    int failed = 0;
    
    // Hər email üçün loop
    for (EmailRequest email : request.emails()) {
        try {
            // Email göndər
            EmailResponse response = sendEmail(email);
            results.add(response);
            
            if (response.success()) {
                successful++;
            } else {
                failed++;
            }
        } catch (Exception e) {
            // Xəta baş verərsə, qalan email-ləri göndərməyə davam et
            results.add(EmailResponse.failure(e.getMessage()));
            failed++;
        }
    }
    
    return new BatchEmailResponse(total, successful, failed, results);
}
```

**Qeyd:** Batch göndərmə **synchronous**-dur - bütün email-lər ardıcıl göndərilir. Async batch üçün növbəti bölməyə baxın.

---

## ⚡ Async Email Göndərmə (Detallı)

### Async email nədir?

**Asynchronous email** - email göndərmə əməliyyatının ayrı thread-də (background) icra edilməsi deməkdir.

### Nə üçün Async lazımdır?

**Problem:** Email göndərmə yavaş prosesdir (SMTP bağlantı, göndərmə, gözləmə).

**Synchronous (adi) göndərmə:**
```
Client Request → Email Send (3 saniyə gözləmə) → Response
Total: 3 saniyə
```

**Asynchronous göndərmə:**
```
Client Request → Task Queue → Immediate Response (50ms)
                    ↓
              Background Thread → Email Send (3 saniyə)
Total (user üçün): 50ms ⚡
```

### Async-in üstünlükləri

✅ **Fast Response**: İstifadəçi dərhal cavab alır  
✅ **Better UX**: UI bloklanmır  
✅ **Scalability**: Çoxlu request-i eyni anda handle edə bilir  
✅ **Resource Management**: Thread pool ilə optimal resurdan istifadə

### Single Async Email

**Request:**
```bash
curl -X POST http://localhost:8080/api/v1/notifications/email/send-async \
  -H "Content-Type: application/json" \
  -d '{
    "to": ["recipient@example.com"],
    "subject": "Async Email Test",
    "body": "This email is sent asynchronously!",
    "isHtml": false
  }'
```

**Response (dərhal qaytarılır):**
```json
{
  "success": true,
  "message": "Email sent successfully",
  "messageId": "async-msg-001",
  "timestamp": 1706284800000
}
```

Email background-da göndərilir, cavab isə dərhal gəlir.

### Async Batch Email

**Request:**
```bash
curl -X POST http://localhost:8080/api/v1/notifications/email/send-batch-async \
  -H "Content-Type: application/json" \
  -d '{
    "emails": [
      {
        "to": ["user1@example.com"],
        "subject": "Newsletter #1",
        "body": "Content for user 1"
      },
      {
        "to": ["user2@example.com"],
        "subject": "Newsletter #2",
        "body": "Content for user 2"
      },
      {
        "to": ["user3@example.com"],
        "subject": "Newsletter #3",
        "body": "Content for user 3"
      }
    ]
  }'
```

**Cavab dərhal gəlir, email-lər isə parallel göndərilir!**

### Async necə işləyir? (Behind the scenes)

#### 1. Thread Pool Configuration

```java
// AsyncConfiguration.java
@Bean(name = "emailTaskExecutor")
public Executor emailTaskExecutor() {
    ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
    executor.setCorePoolSize(2);        // Minimum 2 thread
    executor.setMaxPoolSize(5);         // Maximum 5 thread
    executor.setQueueCapacity(100);     // 100 task queue-da gözləyə bilər
    executor.setThreadNamePrefix("email-async-");
    executor.initialize();
    return executor;
}
```

#### 2. Async Method

```java
// EmailService.java
@Async("emailTaskExecutor")  // Bu annotation metodu async edir
public CompletableFuture<EmailResponse> sendEmailAsync(EmailRequest request) {
    // Bu kod ayrı thread-də işləyir
    EmailResponse response = sendEmail(request);
    return CompletableFuture.completedFuture(response);
}
```

#### 3. Async Batch Processing

```java
@Async("emailTaskExecutor")
public CompletableFuture<BatchEmailResponse> sendBatchEmailsAsync(BatchEmailRequest request) {
    // Hər email üçün ayrı async task yarat
    List<CompletableFuture<EmailResponse>> futures = request.emails().stream()
        .map(this::sendEmailAsync)  // Hər biri ayrı thread-də
        .toList();
    
    // Hamısının bitməsini gözlə (parallel execution)
    return CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]))
        .thenApply(v -> {
            // Nəticələri topla
            List<EmailResponse> results = futures.stream()
                .map(CompletableFuture::join)
                .toList();
            
            int successful = (int) results.stream().filter(EmailResponse::success).count();
            int failed = results.size() - successful;
            
            return new BatchEmailResponse(results.size(), successful, failed, results);
        });
}
```

### Async vs Sync Performance Comparison

**1000 email göndərmə:**

| Metod | Vaxt | Açıqlama |
|-------|------|----------|
| Sync Single | ~3000 saniyə | 1000 × 3s hər biri üçün |
| Sync Batch | ~3000 saniyə | Ardıcıl göndərmə |
| Async Batch | ~600 saniyə | 5 parallel thread ilə |

### Thread Pool Settings (application.yml)

```yaml
notification:
  async:
    core-pool-size: 2      # Minimum thread sayı
    max-pool-size: 5       # Maximum thread sayı
    queue-capacity: 100    # Queue tutumu
```

**Necə seçmək:**

- **core-pool-size**: Server CPU sayı (4 CPU → 2-4 thread)
- **max-pool-size**: Peak yük üçün (core × 2)
- **queue-capacity**: Gözləmə queue-su (orta yük × 2)

---

## 🎨 Template System

### Template nədir?

Template - dinamik məzmunlu email-lər üçün HTML şablonudur. Eyni dizayn, fərqli məlumatlar.

### Thymeleaf Templates

Layihədə `src/main/resources/templates/email/` qovluğunda template-lər saxlanılır.

### Mövcud Template: welcome.html

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <style>
        body { font-family: Arial, sans-serif; }
        .header { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); }
    </style>
</head>
<body>
    <div class="header">
        <h1>Welcome to Our Service!</h1>
    </div>
    <div class="content">
        <h2>Hello, <span th:text="${username}">User</span>!</h2>
        <p>Your email: <span th:text="${email}">user@example.com</span></p>
        <p>Registration: <span th:text="${registrationDate}">2024-01-01</span></p>
        <a th:href="${actionUrl}" class="button">Get Started</a>
    </div>
</body>
</html>
```

### Yeni Template Yaratmaq

**1. Template faylı yarat:** `src/main/resources/templates/email/invoice.html`

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<body>
    <h1>Invoice #<span th:text="${invoiceNumber}">001</span></h1>
    <p>Customer: <span th:text="${customerName}">John</span></p>
    <p>Total: $<span th:text="${totalAmount}">0.00</span></p>
    
    <!-- Loop example -->
    <table>
        <tr th:each="item : ${items}">
            <td th:text="${item.name}">Product</td>
            <td th:text="${item.price}">$0.00</td>
        </tr>
    </table>
</body>
</html>
```

**2. Template istifadə et:**

```bash
curl -X POST http://localhost:8080/api/v1/notifications/email/send-template \
  -H "Content-Type: application/json" \
  -d '{
    "to": ["customer@example.com"],
    "subject": "Your Invoice",
    "templateName": "invoice",
    "variables": {
      "invoiceNumber": "INV-2024-001",
      "customerName": "John Doe",
      "totalAmount": "125.50",
      "items": [
        {"name": "Product A", "price": "50.00"},
        {"name": "Product B", "price": "75.50"}
      ]
    }
  }'
```

### Template Syntax (Thymeleaf)

| Sintaksis | Məqsəd | Nümunə |
|-----------|--------|--------|
| `th:text="${var}"` | Text əlavə et | `<span th:text="${name}">` |
| `th:href="${url}"` | Link əlavə et | `<a th:href="${actionUrl}">` |
| `th:if="${condition}"` | Şərt | `<div th:if="${isActive}">` |
| `th:each="item : ${list}"` | Loop | `<tr th:each="user : ${users}">` |
| `th:style="'color:' + ${color}"` | Dynamic style | Background color |

---

## 📎 Attachment Göndərmə

### Attachment necə göndərilir?

Fayllar **Base64 encoded** formatda göndərilir.

### Addım 1: Faylı Base64-ə encode et

**Linux/Mac:**
```bash
base64 -i document.pdf -o encoded.txt
# Və ya birbaşa:
base64 -i document.pdf | pbcopy  # Mac (clipboard-a kopyalayır)
base64 -i document.pdf | xclip   # Linux
```

**Windows PowerShell:**
```powershell
[Convert]::ToBase64String([IO.File]::ReadAllBytes("document.pdf")) | Set-Clipboard
```

**Python:**
```python
import base64

with open("document.pdf", "rb") as f:
    encoded = base64.b64encode(f.read()).decode('utf-8')
    print(encoded)
```

**JavaScript/Node.js:**
```javascript
const fs = require('fs');
const base64 = fs.readFileSync('document.pdf', 'base64');
console.log(base64);
```

### Addım 2: Email göndər

```bash
curl -X POST http://localhost:8080/api/v1/notifications/email/send \
  -H "Content-Type: application/json" \
  -d '{
    "to": ["recipient@example.com"],
    "subject": "Document Attached",
    "body": "Please find the attached document.",
    "isHtml": false,
    "attachments": [
      {
        "filename": "report.pdf",
        "content": "JVBERi0xLjQKJeLjz9MKM...==",
        "contentType": "application/pdf"
      },
      {
        "filename": "data.xlsx",
        "content": "UEsDBBQABgAIAAAAI...==",
        "contentType": "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
      }
    ]
  }'
```

### Content Types

| File Type | Content Type |
|-----------|--------------|
| PDF | `application/pdf` |
| Excel | `application/vnd.openxmlformats-officedocument.spreadsheetml.sheet` |
| Word | `application/vnd.openxmlformats-officedocument.wordprocessingml.document` |
| Image (PNG) | `image/png` |
| Image (JPEG) | `image/jpeg` |
| Text | `text/plain` |
| CSV | `text/csv` |
| ZIP | `application/zip` |

### Attachment Limits

- **Maksimum fayl ölçüsü**: 10MB (hər fayl)
- **Maksimum attachment sayı**: 5 (bir email-də)
- **Base64 overhead**: Fayl ölçüsü ~33% artır

---

## 🐳 Docker Setup

### Docker nə üçün lazımdır?

Bu layihədə Docker **isteğe bağlıdır**, çünki:

✅ **Xarici asılılıq yoxdur** - yalnız SMTP server lazımdır (Gmail)  
✅ **Database lazım deyil** - email göndərmə stateless prosesdir  
✅ **Message queue lazım deyil** - Spring Async kifayətdir

**Lakin Docker-i istifadə edə bilərsiniz:**

- **Containerization** - izolə edilmiş environment
- **Easy deployment** - production-da rahat deploy
- **Consistent environment** - hər yerdə eyni işləyir

### Option 1: Docker-suz (Sadə)

```bash
# Environment variables set et
export MAIL_USERNAME=your-email@gmail.com
export MAIL_PASSWORD=your-app-password

# Run
./gradlew bootRun
```

### Option 2: Docker ilə

**Dockerfile:**
```dockerfile
FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app
COPY gradle gradle
COPY build.gradle settings.gradle gradlew ./
COPY src src
RUN ./gradlew build -x test

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar

ENV MAIL_USERNAME=""
ENV MAIL_PASSWORD=""
ENV MAIL_FROM=""
ENV MAIL_FROM_NAME="Notification Service"

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

**docker-compose.yml:**
```yaml
version: '3.8'

services:
  notification-service:
    build: .
    container_name: notification-service
    ports:
      - "8080:8080"
    environment:
      MAIL_USERNAME: ${MAIL_USERNAME}
      MAIL_PASSWORD: ${MAIL_PASSWORD}
      MAIL_FROM: ${MAIL_FROM:-noreply@example.com}
      MAIL_FROM_NAME: "My Notification Service"
      SPRING_PROFILES_ACTIVE: prod
    restart: unless-stopped
    healthcheck:
      test: ["CMD", "curl", "-f", "http://localhost:8080/api/v1/notifications/email/health"]
      interval: 30s
      timeout: 10s
      retries: 3
```

**Run with Docker:**
```bash
# .env faylı yarat
echo "MAIL_USERNAME=your-email@gmail.com" > .env
echo "MAIL_PASSWORD=your-app-password" >> .env
echo "MAIL_FROM=noreply@example.com" >> .env

# Build və run
docker-compose up -d

# Logs
docker-compose logs -f

# Stop
docker-compose down
```

### Option 3: MailHog (Development üçün - OPTIONAL)

MailHog - development üçün fake SMTP server (real email göndərmir, yalnız test üçün).

**docker-compose-dev.yml:**
```yaml
version: '3.8'

services:
  mailhog:
    image: mailhog/mailhog:latest
    container_name: mailhog
    ports:
      - "1025:1025"  # SMTP port
      - "8025:8025"  # Web UI
    restart: unless-stopped

  notification-service:
    build: .
    container_name: notification-service
    ports:
      - "8080:8080"
    environment:
      SPRING_MAIL_HOST: mailhog
      SPRING_MAIL_PORT: 1025
      SPRING_MAIL_USERNAME: ""
      SPRING_MAIL_PASSWORD: ""
      SPRING_MAIL_PROPERTIES_MAIL_SMTP_AUTH: false
      SPRING_MAIL_PROPERTIES_MAIL_SMTP_STARTTLS_ENABLE: false
    depends_on:
      - mailhog
```

**Run:**
```bash
docker-compose -f docker-compose-dev.yml up -d

# Email göndər (test)
curl -X POST http://localhost:8080/api/v1/notifications/email/send \
  -H "Content-Type: application/json" \
  -d '{"to":["test@example.com"],"subject":"Test","body":"Hello"}'

# Web UI-da görün: http://localhost:8025
```

---

## 📚 API Documentation

### Bütün Endpoints

| Method | Endpoint | Təsvir | Async? |
|--------|----------|--------|--------|
| POST | `/api/v1/notifications/email/send` | Sadə email göndər | ❌ |
| POST | `/api/v1/notifications/email/send-template` | Template email göndər | ❌ |
| POST | `/api/v1/notifications/email/send-async` | Async email göndər | ✅ |
| POST | `/api/v1/notifications/email/send-batch` | Batch emails göndər | ❌ |
| POST | `/api/v1/notifications/email/send-batch-async` | Async batch göndər | ✅ |
| GET | `/api/v1/notifications/email/health` | Health check | - |

---

## 📋 Complete Request/Response Examples

### 1. Sadə Email (Simple Email)

**Request:**
```json
{
  "to": [
    "nuruyev03@list.ru",
    "second.user@example.com"
  ],
  "cc": [
    "manager@company.com"
  ],
  "bcc": [
    "archive@company.com"
  ],
  "subject": "Quarterly Business Report - Q1 2024",
  "body": "Dear Team,\n\nPlease find attached the quarterly business report for Q1 2024.\n\nBest regards,\nManagement Team",
  "isHtml": false
}
```

**cURL:**
```bash
curl -X POST http://localhost:8080/api/v1/notifications/email/send \
  -H "Content-Type: application/json" \
  -d '{
    "to": ["nuruyev03@list.ru"],
    "cc": ["manager@company.com"],
    "bcc": ["archive@company.com"],
    "subject": "Quarterly Business Report - Q1 2024",
    "body": "Dear Team,\n\nPlease find attached the quarterly business report for Q1 2024.\n\nBest regards,\nManagement Team",
    "isHtml": false
  }'
```

**Response:**
```json
{
  "success": true,
  "message": "Email sent successfully",
  "messageId": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "timestamp": 1706284800000
}
```

---

### 2. HTML Email

**Request:**
```json
{
  "to": [
    "nuruyev03@list.ru"
  ],
  "cc": [],
  "bcc": [],
  "subject": "Weekly Newsletter - Tech Updates",
  "body": "<html><body style='font-family: Arial, sans-serif;'><div style='background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); padding: 20px; color: white;'><h1>Weekly Tech Newsletter</h1></div><div style='padding: 20px;'><h2>Top Stories This Week</h2><ul><li><strong>AI Breakthrough:</strong> New language model released</li><li><strong>Cloud Computing:</strong> AWS announces new services</li><li><strong>Cybersecurity:</strong> Important security patch available</li></ul><p>Read more at <a href='https://example.com/newsletter'>our website</a></p><hr><p style='color: #666; font-size: 12px;'>You are receiving this because you subscribed to our newsletter.<br><a href='https://example.com/unsubscribe'>Unsubscribe</a></p></div></body></html>",
  "isHtml": true
}
```

**cURL:**
```bash
curl -X POST http://localhost:8080/api/v1/notifications/email/send \
  -H "Content-Type: application/json" \
  -d '{
    "to": ["nuruyev03@list.ru"],
    "subject": "Weekly Newsletter - Tech Updates",
    "body": "<html><body><h1>Weekly Newsletter</h1><p>Your content here...</p></body></html>",
    "isHtml": true
  }'
```

---

### 3. Template Email (FULL EXAMPLE)

**Request:**
```json
{
  "to": [
    "nuruyev03@list.ru"
  ],
  "cc": [],
  "bcc": [],
  "subject": "Welcome to TechCorp Platform!",
  "templateName": "welcome",
  "variables": {
    "username": "Nurlan Aliyev",
    "email": "nuruyev03@list.ru",
    "registrationDate": "2024-10-22",
    "actionUrl": "https://techcorp.com/activate?token=abc123xyz789"
  },
  "attachments": []
}
```

**cURL:**
```bash
curl -X POST http://localhost:8080/api/v1/notifications/email/send-template \
  -H "Content-Type: application/json" \
  -d '{
    "to": ["nuruyev03@list.ru"],
    "subject": "Welcome to TechCorp Platform!",
    "templateName": "welcome",
    "variables": {
      "username": "Nurlan Aliyev",
      "email": "nuruyev03@list.ru",
      "registrationDate": "2024-10-22",
      "actionUrl": "https://techcorp.com/activate?token=abc123xyz789"
    }
  }'
```

**Daha kompleks template nümunəsi (invoice template):**
```json
{
  "to": [
    "nuruyev03@list.ru"
  ],
  "subject": "Invoice #INV-2024-0042",
  "templateName": "invoice",
  "variables": {
    "invoiceNumber": "INV-2024-0042",
    "customerName": "Nurlan Aliyev",
    "customerEmail": "nuruyev03@list.ru",
    "invoiceDate": "2024-10-22",
    "dueDate": "2024-11-22",
    "totalAmount": "1250.00",
    "currency": "USD",
    "items": [
      {
        "name": "Professional Plan - Annual",
        "quantity": 1,
        "unitPrice": "999.00",
        "total": "999.00"
      },
      {
        "name": "Additional Storage (500GB)",
        "quantity": 5,
        "unitPrice": "50.00",
        "total": "250.00"
      }
    ],
    "subtotal": "1249.00",
    "tax": "0.00",
    "discount": "0.00",
    "paymentUrl": "https://pay.example.com/invoice/INV-2024-0042"
  }
}
```

---

### 4. Email with Attachments (FULL EXAMPLE)

**Praktik nümunə - PDF və Excel report göndərmək:**

```json
{
  "to": [
    "nuruyev03@list.ru"
  ],
  "cc": [
    "finance@company.com"
  ],
  "bcc": [],
  "subject": "Monthly Financial Report - October 2024",
  "body": "<html><body><h2>Monthly Financial Report</h2><p>Dear Nurlan,</p><p>Please find attached the financial reports for October 2024:</p><ul><li><strong>financial_report.pdf</strong> - Detailed analysis</li><li><strong>data_summary.xlsx</strong> - Raw data spreadsheet</li></ul><p>If you have any questions, please don't hesitate to contact us.</p><p>Best regards,<br>Finance Department</p></body></html>",
  "isHtml": true,
  "attachments": [
    {
      "filename": "financial_report.pdf",
      "content": "JVBERi0xLjQKJeLjz9MKMSAwIG9iago8PC9UeXBlL0NhdGFsb2cvUGFnZXMgMiAwIFI+PgplbmRvYmoKMiAwIG9iago8PC9UeXBlL1BhZ2VzL0tpZHNbMyAwIFJdL0NvdW50IDE+PgplbmRvYmoKMyAwIG9iago8PC9UeXBlL1BhZ2UvUGFyZW50IDIgMCBSL01lZGlhQm94WzAgMCA2MTIgNzkyXT4+CmVuZG9iagp4cmVmCjAgNAowMDAwMDAwMDAwIDY1NTM1IGYKMDAwMDAwMDAwOSAwMDAwMCBuCjAwMDAwMDAwNTggMDAwMDAgbgowMDAwMDAwMTE1IDAwMDAwIG4KdHJhaWxlcgo8PC9TaXplIDQvUm9vdCAxIDAgUj4+CnN0YXJ0eHJlZgoxODUKJSVFT0Y=",
      "contentType": "application/pdf"
    },
    {
      "filename": "data_summary.xlsx",
      "content": "UEsDBBQABgAIAAAAIQBi7p1oXgEAAJAEAAATAAgCW0NvbnRlbnRfVHlwZXNdLnhtbCCiBAIooAAC",
      "contentType": "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
    }
  ]
}
```

**Necə attachment prepare etmək (Python):**
```python
import base64
import json

# PDF faylı encode et
with open('financial_report.pdf', 'rb') as pdf_file:
    pdf_content = base64.b64encode(pdf_file.read()).decode('utf-8')

# Excel faylı encode et
with open('data_summary.xlsx', 'rb') as excel_file:
    excel_content = base64.b64encode(excel_file.read()).decode('utf-8')

# Request JSON
request_data = {
    "to": ["nuruyev03@list.ru"],
    "subject": "Monthly Financial Report",
    "body": "Please find attached reports",
    "isHtml": False,
    "attachments": [
        {
            "filename": "financial_report.pdf",
            "content": pdf_content,
            "contentType": "application/pdf"
        },
        {
            "filename": "data_summary.xlsx",
            "content": excel_content,
            "contentType": "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
        }
    ]
}

# JSON-a convert et
print(json.dumps(request_data, indent=2))
```

**cURL ilə göndərmək:**
```bash
# Faylları encode et
PDF_BASE64=$(base64 -i financial_report.pdf)
EXCEL_BASE64=$(base64 -i data_summary.xlsx)

# Email göndər
curl -X POST http://localhost:8080/api/v1/notifications/email/send \
  -H "Content-Type: application/json" \
  -d "{
    \"to\": [\"nuruyev03@list.ru\"],
    \"subject\": \"Monthly Financial Report\",
    \"body\": \"Please find attached reports\",
    \"isHtml\": false,
    \"attachments\": [
      {
        \"filename\": \"financial_report.pdf\",
        \"content\": \"$PDF_BASE64\",
        \"contentType\": \"application/pdf\"
      },
      {
        \"filename\": \"data_summary.xlsx\",
        \"content\": \"$EXCEL_BASE64\",
        \"contentType\": \"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet\"
      }
    ]
  }"
```

---

### 5. Batch Email (REAL SCENARIO)

**Scenario: 100 müştəriyə fərqli invoice-lar göndərmək**

```json
{
  "emails": [
    {
      "to": ["nuruyev03@list.ru"],
      "subject": "Invoice #INV-001 - Your Monthly Subscription",
      "body": "<h2>Invoice INV-001</h2><p>Dear Nurlan,</p><p>Amount: $29.99</p><p>Due: 2024-11-01</p>",
      "isHtml": true
    },
    {
      "to": ["customer2@example.com"],
      "subject": "Invoice #INV-002 - Your Monthly Subscription",
      "body": "<h2>Invoice INV-002</h2><p>Dear Customer,</p><p>Amount: $49.99</p><p>Due: 2024-11-01</p>",
      "isHtml": true
    },
    {
      "to": ["customer3@example.com"],
      "subject": "Invoice #INV-003 - Your Monthly Subscription",
      "body": "<h2>Invoice INV-003</h2><p>Dear Customer,</p><p>Amount: $99.99</p><p>Due: 2024-11-01</p>",
      "isHtml": true
    }
  ]
}
```

**cURL:**
```bash
curl -X POST http://localhost:8080/api/v1/notifications/email/send-batch \
  -H "Content-Type: application/json" \
  -d '{
    "emails": [
      {
        "to": ["nuruyev03@list.ru"],
        "subject": "Invoice #INV-001",
        "body": "Your invoice is ready",
        "isHtml": false
      },
      {
        "to": ["customer2@example.com"],
        "subject": "Invoice #INV-002",
        "body": "Your invoice is ready",
        "isHtml": false
      }
    ]
  }'
```

**Response:**
```json
{
  "total": 3,
  "successful": 2,
  "failed": 1,
  "results": [
    {
      "success": true,
      "message": "Email sent successfully",
      "messageId": "msg-001",
      "timestamp": 1706284800000
    },
    {
      "success": true,
      "message": "Email sent successfully",
      "messageId": "msg-002",
      "timestamp": 1706284801000
    },
    {
      "success": false,
      "message": "Invalid email address",
      "messageId": null,
      "timestamp": 1706284802000
    }
  ]
}
```

---

### 6. Async Batch Email (PERFORMANCE SCENARIO)

**Scenario: 1000 newsletter göndərmək (fast)**

```json
{
  "emails": [
    {
      "to": ["nuruyev03@list.ru"],
      "subject": "Weekly Newsletter #42",
      "templateName": "newsletter",
      "variables": {
        "username": "Nurlan",
        "weekNumber": "42",
        "articles": [
          {"title": "AI News", "url": "https://..."},
          {"title": "Tech Updates", "url": "https://..."}
        ]
      }
    },
    {
      "to": ["user2@example.com"],
      "subject": "Weekly Newsletter #42",
      "templateName": "newsletter",
      "variables": {
        "username": "User 2",
        "weekNumber": "42",
        "articles": [
          {"title": "AI News", "url": "https://..."},
          {"title": "Tech Updates", "url": "https://..."}
        ]
      }
    }
    // ... 998 more emails
  ]
}
```

**cURL:**
```bash
curl -X POST http://localhost:8080/api/v1/notifications/email/send-batch-async \
  -H "Content-Type: application/json" \
  -d @newsletter_batch.json
```

**Async response (dərhal qaytarılır):**
```json
{
  "total": 1000,
  "successful": 995,
  "failed": 5,
  "results": [...]
}
```

---

## 🔥 Real-World Integration Examples

### Java/Spring Boot Application-da istifadə

```java
@Service
public class UserService {
    
    @Autowired
    private RestTemplate restTemplate;
    
    public void sendWelcomeEmail(User user) {
        TemplateEmailRequest request = new TemplateEmailRequest(
            List.of(user.getEmail()),
            null, null,
            "Welcome to Our Platform",
            "welcome",
            Map.of(
                "username", user.getName(),
                "email", user.getEmail(),
                "registrationDate", LocalDate.now().toString(),
                "actionUrl", "https://example.com/activate?token=" + user.getActivationToken()
            ),
            null
        );
        
        restTemplate.postForObject(
            "http://localhost:8080/api/v1/notifications/email/send-template",
            request,
            EmailResponse.class
        );
    }
}
```

### Python-da istifadə

```python
import requests
import base64

def send_invoice_email(customer_email, invoice_pdf_path):
    # PDF-i encode et
    with open(invoice_pdf_path, 'rb') as f:
        pdf_content = base64.b64encode(f.read()).decode('utf-8')
    
    # Request
    payload = {
        "to": [customer_email],
        "subject": "Your Invoice",
        "body": "Please find your
