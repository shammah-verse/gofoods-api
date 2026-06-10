# GoFoods API

GoFoods API is a secure, cloud-ready RESTful backend built for the GoFoods platform. It handles user authentication, food item management, recipes, bookmarks, and real-time chat, serving data securely to connected clients.

## 🚀 Architecture & Features

This project is a standalone backend service designed to power frontend applications (such as a React/Vercel app) through robust APIs.

- **Secure Authentication**: Custom JWT-based authentication system.
- **Data Management**: Full CRUD operations for Users, Food Items, Recipes, and Bookmarks.
- **Strict Security**: Enforces a "Deny All by Default" security pattern. All unmapped endpoints are blocked (`403 Forbidden`). Only predefined `/api/v1/**` and websocket routes are accessible via strict CORS configurations.
- **Cloud-Ready Deployment**: Includes a multi-stage `Dockerfile` tailored for deployment as a Web Service on platforms like Render.

## 🛠️ Technology Stack

- **Java 21**
- **Spring Boot 3**
- **Spring Security (JWT)**
- **Spring Data JPA**
- **PostgreSQL**
- **Maven**
- **Docker**

## 🚦 Getting Started (Local Development)

### Prerequisites
- Java 21
- Maven
- PostgreSQL (running locally on port 5432)

### 1. Database Setup
Ensure PostgreSQL is running on your machine. Create a local database named `gofoods`:
```sql
CREATE DATABASE gofoods;
```

### 2. Run the Application
Navigate to the project root and start the Spring Boot server using the Maven wrapper:
```bash
./mvnw clean install
./mvnw spring-boot:run
```
*The backend will start and run locally on `http://localhost:8081`.*

## ☁️ Deployment (Render)

This project is fully containerized and pre-configured for deployment on Render.

1. Commit and push the repository to GitHub.
2. In your Render Dashboard, create a **PostgreSQL** database and copy the Internal Database URL.
3. Create a **Web Service** connected to your repository. Render will automatically detect the `Dockerfile` and use the Docker environment.
4. Add the following Environment Variables in the Web Service settings:
   - `SPRING_DATASOURCE_URL` (Paste the Internal DB URL and change `postgres://` to `jdbc:postgresql://`)
   - `SPRING_DATASOURCE_USERNAME` (Your DB user)
   - `SPRING_DATASOURCE_PASSWORD` (Your DB password)
   - `PORT` (Render handles this dynamically, but `application.yaml` is configured to map it)

Once deployed, provide the new production URL to your frontend application.

## 🛡️ Security Note
The CORS configuration is currently mapped to allow specific frontend domains (e.g., `https://gofoods-eight.vercel.app` and `localhost:3000`). If your frontend domain changes, update the allowed origins in `src/main/java/com/gofoods/config/SecurityConfig.java`.

## 📄 License
This project is licensed under the MIT License.
