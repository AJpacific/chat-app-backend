# 🚀 High-Performance Real-Time Chat Backend

A robust, scalable, and secure backend infrastructure designed for modern real-time messaging applications. Built with **Spring Boot 4.0** and **Java 21**, this system delivers low-latency communication, secure authentication, and reliable data persistence.

## 🏗️ System Architecture

The application follows a **Layered Architecture** pattern, ensuring separation of concerns and maintainability.

*   **API Layer**: RESTful endpoints for resource management (Users, Chats, Messages).
*   **Real-Time Layer**: WebSocket (STOMP over SockJS) for bi-directional, event-driven communication.
*   **Service Layer**: Business logic, validation, and transaction management.
*   **Data Layer**: JPA/Hibernate with PostgreSQL for reliable relational data storage.
*   **Security Layer**: Spring Security with JWT (Stateless Authentication).

## 🛠️ Tech Stack & Performance

This project leverages the latest enterprise-grade technologies optimized for performance and scalability.

| Component | Technology | Version | Performance Benefit |
| :--- | :--- | :--- | :--- |
| **Framework** | Spring Boot | **4.0.0** | Optimized startup time, reduced memory footprint, and native image support. |
| **Language** | Java | **21 (LTS)** | Virtual Threads (Project Loom) readiness for high-concurrency handling. |
| **Database** | PostgreSQL | Latest | ACID compliance, robust indexing, and JSONB support for flexible data. |
| **Real-Time** | WebSocket / STOMP | Standard | Full-duplex communication with lower overhead than HTTP polling. |
| **Security** | JWT (JJWT) | **0.13.0** | Stateless authentication, reducing server memory load (no session storage). |
| **Testing** | H2 Database | In-Memory | Ultra-fast integration testing execution. |

### ⚡ Key Performance Features
*   **Connection Pooling**: Uses **HikariCP**, the fastest JDBC connection pool, for optimal database throughput.
*   **Stateless Architecture**: JWT-based authentication allows for easy horizontal scaling across multiple server instances.
*   **Asynchronous Processing**: WebSocket message handling is non-blocking, ensuring the server remains responsive under load.
*   **Optimized Builds**: Maven build system with dependency management for reproducible and cached builds.

## 🔌 API Reference

### Authentication (`/auth`)
*   `POST /auth/signup`: Register a new user account.
*   `POST /auth/signin`: Authenticate and receive a JWT access token.

### User Management (`/api/users`)
*   `GET /api/users/profile`: Get current user's profile.
*   `GET /api/users/search`: Search for users by name.
*   `PUT /api/users/update`: Update user profile details.

### Chat Management (`/api/chats`)
*   `POST /api/chats/single`: Create or retrieve a one-on-one chat.
*   `POST /api/chats/group`: Create a new group chat.
*   `GET /api/chats/user`: Retrieve all chats for the logged-in user.
*   `PUT /api/chats/{chatId}/add/{userId}`: Add a user to a group.
*   `PUT /api/chats/{chatId}/remove/{userId}`: Remove a user from a group.

### Messaging (`/api/messages`)
*   `POST /api/messages/create`: Send a new message.
*   `GET /api/messages/chat/{chatId}`: Get message history for a specific chat.

### Real-Time Events (WebSocket)
*   **Endpoint**: `/ws`
*   **Subscribe**: `/topic/message` (Receive real-time updates)
*   **Application Prefix**: `/app`

## 💾 Data Model

The database schema is designed for integrity and speed.

*   **User**: Stores credentials, profile info.
*   **Chat**: Represents a conversation (Single or Group).
    *   *One-to-Many* with Messages.
    *   *Many-to-Many* with Users (Participants).
*   **Message**: Individual text messages.
    *   *Many-to-One* with User (Sender).
    *   *Many-to-One* with Chat.

## 🚀 Getting Started

### Prerequisites
*   **Java 21** Development Kit (JDK)
*   **Maven** (or use the included `mvnw` wrapper)
*   **PostgreSQL** Database

### Installation & Setup

1.  **Clone the repository**
    ```bash
    git clone <repository-url>
    cd backend
    ```

2.  **Configure Database**
    Update `src/main/resources/application.properties` with your PostgreSQL credentials:
    ```properties
    spring.datasource.url=jdbc:postgresql://localhost:5432/chat_app
    spring.datasource.username=your_username
    spring.datasource.password=your_password
    ```

3.  **Build the Project**
    Use the Maven Wrapper to ensure the correct version is used:
    ```bash
    ./mvnw clean install
    ```

4.  **Run the Application**
    ```bash
    ./mvnw spring-boot:run
    ```
    The server will start on `http://localhost:5454` (or your configured port).

## 🧪 Testing

The project includes a comprehensive test suite using **JUnit 5** and **H2 In-Memory Database** for isolation.

Run all tests with:
```bash
./mvnw test
```

---
*Built with ❤️ for high-performance communication.*

 
