# 🚀 Job Portal Application (Spring Boot)

A backend **Job Portal Application** built using **Spring Boot** that allows recruiters to manage job postings and users to browse available jobs through REST APIs.

This project demonstrates real-world backend development concepts including REST API design, database integration, layered architecture, and Spring Boot best practices.

---

## 📌 Project Overview

The Job Portal system provides APIs to:

* Create job postings
* View available jobs
* Update job details
* Delete job listings
* Manage job data using a relational database

The application follows a clean **Controller → Service → Repository** architecture used in production-grade applications.

---

## 🛠️ Tech Stack

| Technology          | Usage                         |
| ------------------- | ----------------------------- |
| **Java 17**         | Core programming language     |
| **Spring Boot 3**   | Backend framework             |
| **Spring Data JPA** | Database interaction          |
| **Hibernate**       | ORM framework                 |
| **MySQL**           | Database                      |
| **Maven**           | Build & dependency management |
| **Embedded Tomcat** | Application server            |
| **Postman**         | API testing                   |

---

## 📂 Project Structure

```
src
├── main
│   ├── java/com/jobportal
│   │   ├── controller     # REST Controllers
│   │   ├── service        # Business logic
│   │   ├── repository     # Database layer (JPA)
│   │   ├── model          # Entity classes
│   │   └── JobPortalApplication.java
│   │
│   └── resources
│       ├── application.properties
│       ├── templates
│       └── static
```

---

## ⚙️ Installation & Setup

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/your-username/job-portal.git
cd job-portal
```

---

### 2️⃣ Configure MySQL Database

Create a database in MySQL:

```sql
CREATE DATABASE jobportal;
```

Open:

```
src/main/resources/application.properties
```

Update credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/jobportal
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 3️⃣ Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

OR (Windows Maven Wrapper):

```bash
mvnw spring-boot:run
```

---

### 4️⃣ Access the Application

Application runs on:

```
http://localhost:8080
```

Example API:

```
http://localhost:8080/api/jobs
```

---

## 🔌 REST API Endpoints

| Method | Endpoint         | Description     |
| ------ | ---------------- | --------------- |
| GET    | `/api/jobs`      | Fetch all jobs  |
| GET    | `/api/jobs/{id}` | Fetch job by ID |
| POST   | `/api/jobs`      | Create new job  |
| PUT    | `/api/jobs/{id}` | Update job      |
| DELETE | `/api/jobs/{id}` | Delete job      |

---

## 🧪 API Testing

You can test APIs using:

* Postman
* Thunder Client (VS Code Extension)

Example JSON Request:

```json
{
  "title": "Software Developer",
  "company": "ABC Pvt Ltd",
  "location": "Remote",
  "salary": "8 LPA"
}
```

---

## 🧠 Key Concepts Implemented

* RESTful API Architecture
* Spring Boot Auto Configuration
* Dependency Injection
* JPA Repository Pattern
* MVC Design Pattern
* Embedded Server Deployment
* Database Connection Pooling (HikariCP)

---

## 🚧 Future Enhancements

* JWT Authentication & Authorization
* User Login & Registration
* Role-based access (Admin/User)
* Resume upload system
* React frontend integration
* Docker deployment

---

## ▶️ How to Push to GitHub

```bash
git init
git add .
git commit -m "Initial commit - Job Portal"
git branch -M main
git remote add origin https://github.com/your-username/job-portal.git
git push -u origin main
```

---

## 📷 Suggested Improvements (Optional)

* Add API screenshots
* Add system architecture diagram
* Deploy backend on Render/Railway
* Connect frontend UI

---

## 👩‍💻 Author

**Ritika Chauhan**
B.Tech CSE (3rd Year) — Chitkara University
Full Stack Developer

🔗 LinkedIn:
https://www.linkedin.com/in/ritika-chauhan-6b91722a5

---

## ⭐ Interview Explanation

**How this project works:**

> The application exposes REST APIs built using Spring Boot. Controllers handle HTTP requests, Services contain business logic, and Repositories interact with MySQL using Spring Data JPA. Spring Boot runs an embedded Tomcat server allowing the application to run independently.

---

## 📜 License

This project is created for learning and educational purposes.
