# 💬 ChatApp Java (Spring Boot + WebSocket + OpenAI Integration)

## 🧩 Tổng quan

Dự án **ChatApp** là một ứng dụng trò chuyện (chat) realtime được xây dựng bằng **Spring Boot**, hỗ trợ:

- Giao tiếp **người dùng ↔ người dùng** thông qua **WebSocket**.
- Chatbot AI sử dụng **OpenAI API** nếu có khóa `OPEN_API_KEY`.
- Nếu không có API key, hệ thống sẽ dùng **AI nội bộ (LocalChatbotService)**.
- CSDL sử dụng **H2 Database** (có thể chạy in-memory hoặc lưu file vật lý).

---

## ⚙️ Cấu hình môi trường

Tạo file `.env` hoặc thêm biến môi trường hệ thống:

```env
OPEN_API_KEY=sk-your-openai-key
```

Cấu hình database trong src/main/resources/application.properties:

```
spring.datasource.url=jdbc:h2:file:./data/chatdb
spring.datasource.driverClassName=org.h2.Driver
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
OPEN_API_KEY=
```

## 🚀 Cách chạy

### 1️⃣ Chạy bằng Maven

`mvn spring-boot:run`

### 2️⃣ Build thành file JAR

`mvn clean package`

File JAR sẽ nằm tại:
`target/chatapp-java-1.0.0.jar`

### 3️⃣ Chạy file JAR

`java -jar target/chatapp-java-1.0.0.jar`

## 💡 Giao diện kiểm thử (UI)

Ứng dụng có thể được kiểm thử thông qua file chat.html trong thư mục resources/static/.
Mở trình duyệt và truy cập:
`http://localhost:8080/chat-test.html`
Tại đây bạn có thể:
Chat giữa 2 người dùng theo realtime WebSocket.
Chat với bot (nếu cấu hình API key).

## 🧠 Cấu trúc chính

```
chatapp-java/
├─ data/
│  ├─ chatdb.mv.db
│  └─ chatdb.trace.db
├─ src/
│  ├─ main/
│  │  ├─ java/
│  │  │  └─ com/
│  │  │     └─ chatapp/
│  │  │        ├─ chatbot/
│  │  │        │  ├─ ChatbotService.java
│  │  │        │  ├─ LocalChatbotService.java
│  │  │        │  └─ OpenAiChatbotService.java
│  │  │        ├─ config/
│  │  │        │  ├─ AppConfig.java
│  │  │        │  └─ WebSocketConfig.java
│  │  │        ├─ controllers/
│  │  │        │  ├─ BotController.java
│  │  │        │  ├─ BotSocketController.java
│  │  │        │  ├─ ChatController.java
│  │  │        │  └─ ChatSocketController.java
│  │  │        ├─ decorators/
│  │  │        │  └─ LoggingChatServiceDecorator.java
│  │  │        ├─ dtos/
│  │  │        │  ├─ ChatMessageDto.java
│  │  │        │  └─ PagedResult.java
│  │  │        ├─ factories/
│  │  │        │  └─ ServiceFactory.java
│  │  │        ├─ models/
│  │  │        │  └─ ChatMessage.java
│  │  │        ├─ repositories/
│  │  │        │  └─ ChatMessageRepository.java
│  │  │        ├─ services/
│  │  │        │  ├─ ChatServiceImpl.java
│  │  │        │  └─ IChatService.java
│  │  │        ├─ singletons/
│  │  │        │  └─ AppInstance.java
│  │  │        ├─ strategies/
│  │  │        │  ├─ EchoStrategy.java
│  │  │        │  ├─ MessageProcessingStrategy.java
│  │  │        │  └─ UppercaseStrategy.java
│  │  │        └─ Application.java
│  │  └─ resources/
│  │     ├─ static/
│  │     │  └─ chat-test.html
│  │     ├─ application.properties
│  │     └─ application.yml
│  └─ test/
│     └─ java/
├─ target/
│  ├─ classes/
│  │  ├─ com/
│  │  │  └─ chatapp/
│  │  │     ├─ chatbot/
│  │  │     │  ├─ ChatbotService.class
│  │  │     │  ├─ LocalChatbotService.class
│  │  │     │  └─ OpenAiChatbotService.class
│  │  │     ├─ config/
│  │  │     │  ├─ AppConfig.class
│  │  │     │  └─ WebSocketConfig.class
│  │  │     ├─ controllers/
│  │  │     │  ├─ BotController.class
│  │  │     │  ├─ BotSocketController.class
│  │  │     │  ├─ ChatController.class
│  │  │     │  └─ ChatSocketController.class
│  │  │     ├─ decorators/
│  │  │     │  └─ LoggingChatServiceDecorator.class
│  │  │     ├─ dtos/
│  │  │     │  ├─ ChatMessageDto.class
│  │  │     │  └─ PagedResult.class
│  │  │     ├─ factories/
│  │  │     │  └─ ServiceFactory.class
│  │  │     ├─ models/
│  │  │     │  └─ ChatMessage.class
│  │  │     ├─ repositories/
│  │  │     │  └─ ChatMessageRepository.class
│  │  │     ├─ services/
│  │  │     │  ├─ ChatServiceImpl.class
│  │  │     │  └─ IChatService.class
│  │  │     ├─ singletons/
│  │  │     │  └─ AppInstance.class
│  │  │     ├─ strategies/
│  │  │     │  ├─ EchoStrategy.class
│  │  │     │  ├─ MessageProcessingStrategy.class
│  │  │     │  └─ UppercaseStrategy.class
│  │  │     └─ Application.class
│  │  ├─ static/
│  │  │  └─ chat-test.html
│  │  ├─ application.properties
│  │  └─ application.yml
│  ├─ generated-sources/
│  │  └─ annotations/
│  ├─ generated-test-sources/
│  │  └─ test-annotations/
│  ├─ maven-archiver/
│  │  └─ pom.properties
│  ├─ maven-status/
│  │  └─ maven-compiler-plugin/
│  │     ├─ compile/
│  │     │  └─ default-compile/
│  │     │     ├─ createdFiles.lst
│  │     │     └─ inputFiles.lst
│  │     └─ testCompile/
│  │        └─ default-testCompile/
│  │           ├─ createdFiles.lst
│  │           └─ inputFiles.lst
│  ├─ test-classes/
│  ├─ chatapp-java-1.0.0.jar
│  └─ chatapp-java-1.0.0.jar.original
├─ .gitignore
├─ pom.xml
└─ README.md
```

## 🧪 Kiểm thử API

Bạn có thể test các API bằng Postman hoặc cURL:
`GET http://localhost:8080/api/bot/ask?q=Hello`

## 🧱 Công nghệ sử dụng

- Java 17+
- Spring Boot 3.x
- Spring WebSocket
- H2 Database
- Maven
- OpenAI API (tùy chọn)
