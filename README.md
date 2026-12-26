# Portfolio Backend API

A RESTful backend application developed using **Java and Spring Boot** to manage personal portfolio content dynamically. It provides APIs for managing profile information, technical skills, projects, education, experience, coding profiles, social media links, and media resources.

The application follows a layered architecture with centralized exception handling, standardized API responses, database integration, and secure backend development practices.

## 🚀 Tech Stack

| Technology | Purpose |
|---|---|
| Java | Programming Language |
| Spring Boot | Backend Framework |
| Spring Security | Application Security |
| Spring Data JPA | Database Operations |
| Hibernate | ORM |
| MySQL | Relational Database |
| Cloudinary | Media Storage |
| Maven | Build and Dependency Management |
| Git & GitHub | Version Control |

## ✨ Features

- **Profile Management** – Create, retrieve, and update personal profile information.
- **Project Management** – Manage portfolio projects and their details.
- **Skills Management** – Organize technical skills into categories.
- **Education Management** – Store and manage educational qualifications.
- **Experience Management** – Manage professional experience details.
- **Coding Profiles** – Manage coding platform profiles.
- **Social Media Profiles** – Manage social media links.
- **Media Management** – Upload and manage media using Cloudinary.
- **Spring Security** – Secure backend application endpoints.
- **Centralized Exception Handling** – Handle application exceptions consistently.
- **Standardized API Responses** – Maintain a consistent response structure across APIs.

## 🏗️ Project Architecture

The application follows a layered architecture to separate API handling, business logic, database operations, and application configuration.

## 📁 Project Structure

```text
portfolio/
│
├── .mvn/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── portfolio/
│   │   │           └── portfolio/
│   │   │               │
│   │   │               ├── advices/
│   │   │               │   ├── ApiResponse.java
│   │   │               │   └── Code.java
│   │   │               │
│   │   │               ├── configuration/
│   │   │               ├── controller/
│   │   │               ├── dto/
│   │   │               ├── entity/
│   │   │               ├── exception/
│   │   │               ├── repository/
│   │   │               ├── service/
│   │   │               ├── ServiceImplementation/
│   │   │               ├── utils/
│   │   │               │
│   │   │               └── PortfolioApplication.java
│   │   │
│   │   └── resources/
│   │       ├── application.yml
│   │       ├── static/
│   │       └── templates/
│   │
│   └── test/
│       └── java/
│
├── .gitattributes
├── .gitignore
├── mvnw
├── mvnw.cmd
└── pom.xml
```

### Package Responsibilities

| Package | Responsibility |
|---|---|
| `advices` | Standardized API responses and response codes |
| `configuration` | Application and security configurations |
| `controller` | REST API endpoints |
| `dto` | Request and response data transfer objects |
| `entity` | JPA entity classes |
| `exception` | Custom exceptions and global exception handling |
| `repository` | Database operations using Spring Data JPA |
| `service` | Service interfaces and business logic contracts |
| `ServiceImplementation` | Service implementation classes |
| `utils` | Reusable utility classes |

## ⚙️ Getting Started

### Prerequisites

Make sure you have installed:

- Java JDK
- Maven
- MySQL Server
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/mdjehidalam/portfolio-backend-spring-boot.git
```

### 2. Navigate to the Project

```bash
cd portfolio-backend-spring-boot
```

### 3. Create MySQL Database

Create a database in MySQL:

```sql
CREATE DATABASE portfolio;
```

### 4. Configure Environment Variables

Configure your database and Cloudinary credentials using environment variables.

Example:

```properties
SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/portfolio
SPRING_DATASOURCE_USERNAME=your_username
SPRING_DATASOURCE_PASSWORD=your_password

CLOUDINARY_CLOUD_NAME=your_cloud_name
CLOUDINARY_API_KEY=your_api_key
CLOUDINARY_API_SECRET=your_api_secret
```

Make sure the environment variable names match the placeholders used in your `application.yml`.

**Important:** Never commit actual database passwords, API keys, or other sensitive credentials to GitHub.

### 5. Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

Or on Windows using Maven Wrapper:

```bash
mvnw.cmd spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

## 📡 API Response Format

The application uses a standardized generic API response structure to maintain consistency across endpoints.

Example:

```json
{
  "code": "PF_2001",
  "message": "User fetched successfully",
  "data": {
    "name": "Your Name",
    "email": "your@email.com"
  }
}
```

| Field | Description |
|---|---|
| `code` | Application-specific response code |
| `message` | Response description |
| `data` | Response payload |

## 🗄️ Database

The application uses **MySQL** as its relational database and **Spring Data JPA with Hibernate** for object-relational mapping and database interaction.

## ☁️ Media Storage

**Cloudinary** is used to upload and manage media resources. The application integrates media storage with backend operations to manage uploaded files and their associated URLs.

## 🔐 Security

Spring Security is integrated to provide backend security and control access to protected application resources.

## 🔗 Repository

**GitHub:** [Portfolio Backend – Spring Boot](https://github.com/mdjehidalam/portfolio-backend-spring-boot)

## 👨‍💻 Author

**Md Jehid Alam**

- GitHub: [@mdjehidalam](https://github.com/mdjehidalam)
- LinkedIn: [Md Jehid Alam](https://www.linkedin.com/in/mdjehidalamindia/)

---

If you find this project useful, consider giving it a ⭐ on GitHub!

