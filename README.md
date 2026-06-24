# Auth App - Sign Up / Sign In Backend

A simple backend application built with Java (Spring Boot) and MongoDB.

---

## Tech Stack

- Java 17
- Spring Boot 3.2
- Spring Data MongoDB
- Spring Security (BCrypt for password hashing)

---

## Project Structure

```
auth-app/
├── pom.xml
└── src/
    └── main/
        ├── java/com/example/authapp/
        │   ├── AuthAppApplication.java       ← Entry point
        │   ├── config/
        │   │   └── SecurityConfig.java       ← Disables default Spring login page
        │   ├── controller/
        │   │   └── AuthController.java       ← API endpoints
        │   ├── model/
        │   │   ├── User.java                 ← MongoDB document
        │   │   ├── SignUpRequest.java         ← Request body for signup
        │   │   └── SignInRequest.java         ← Request body for signin
        │   ├── repository/
        │   │   └── UserRepository.java       ← MongoDB queries
        │   └── service/
        │       └── AuthService.java          ← Business logic
        └── resources/
            └── application.properties        ← Config (MongoDB URI, port)
```

---

## Setup Instructions

### 1. MongoDB Setup

- Create a free cluster at https://cloud.mongodb.com
- Create a database user with read/write access
- Whitelist your IP address (or use 0.0.0.0/0 for open access)
- Copy your connection string

### 2. Configure the App

Open `src/main/resources/application.properties` and update:

```properties
spring.data.mongodb.uri=mongodb+srv://YOUR_USERNAME:YOUR_PASSWORD@YOUR_CLUSTER.mongodb.net/authdb
```

### 3. Run the App

```bash
mvn spring-boot:run
```

The server starts at: `http://localhost:8080`

---

## API Endpoints

### Sign Up
**POST** `/api/auth/signup`

Request body:
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "mypassword"
}
```

Success response (200):
```json
{
  "message": "Sign up successful! Welcome, John Doe."
}
```

Error response (400):
```json
{
  "error": "Email is already registered. Please use a different email."
}
```

---

### Sign In
**POST** `/api/auth/signin`

Request body:
```json
{
  "email": "john@example.com",
  "password": "mypassword"
}
```

Success response (200):
```json
{
  "message": "Sign in successful! Welcome back, John Doe."
}
```

Error response (401):
```json
{
  "error": "Incorrect password. Please try again."
}
```

---

## Deploying to Render (Free)

1. Push this project to a GitHub repository
2. Go to https://render.com and create a new Web Service
3. Connect your GitHub repo
4. Set the build command: `mvn clean package -DskipTests`
5. Set the start command: `java -jar target/auth-app-1.0.0.jar`
6. Add environment variable: `SPRING_DATA_MONGODB_URI` = your MongoDB URI
7. Click Deploy

Your app will be live at: `https://your-app-name.onrender.com`

---

## Notes

- Passwords are hashed using BCrypt before storing in MongoDB
- Plain text passwords are never saved to the database
- The `email` field is indexed and must be unique per user
