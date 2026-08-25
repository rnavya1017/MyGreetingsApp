# 🎉 My Greetings App

A simple Java-based web application for managing greeting messages. The application allows users to create, view, update, delete, and search greetings, with data stored in a relational database.

---

## 📌 Project Overview

**My Greetings App** is built to demonstrate Java web application development using **Spring MVC**.

The application provides RESTful operations for managing greetings and includes features such as searching greetings by name and retrieving greetings created by a specific user.

### Key Operations

* Create a greeting
* View a greeting by ID
* View all greetings
* Update a greeting
* Delete a greeting
* Search greetings by name
* View greetings created by a particular user

---

## 🚀 Features

* ➕ Create new greetings
* 🔍 Get a greeting by ID
* 📋 View all greetings
* ✏️ Update an existing greeting
* 🗑️ Delete a greeting
* 🔎 Search greetings by name
* 👤 View greetings created by a specific user
* ❌ Handle invalid or missing greeting requests

---

## 🛠️ Tech Stack

| Technology             | Purpose                              |
| ---------------------- | ------------------------------------ |
| **Java**               | Core programming language            |
| **Spring MVC**         | Web application and request handling |
| **Maven**              | Dependency and build management      |
| **MySQL / PostgreSQL** | Relational database                  |
| **JSP / Servlets**     | Web layer                            |
| **JUnit**              | Testing                              |
| **Tomcat**             | Servlet container                    |

---

## 🏗️ Project Architecture

The application follows a layered architecture:

```text
Client
   |
   v
Controller
   |
   v
Service
   |
   v
Repository
   |
   v
Database
```

### Layer Responsibilities

#### Controller

Handles HTTP requests and sends responses.

```text
Request → Controller → Service
```

#### Service

Contains the business logic of the application.

```text
Controller → Service → Repository
```

#### Repository

Handles database operations.

```text
Repository → Database
```

#### Model

Represents the application's data.

---

## 📂 Project Structure

```text
MyGreetingsApp/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── greeting/
│   │   │           ├── controller/
│   │   │           ├── service/
│   │   │           ├── repository/
│   │   │           └── model/
│   │   │
│   │   ├── resources/
│   │   │   └── ApplicationContext.xml
│   │   │
│   │   └── webapp/
│   │       └── WEB-INF/
│   │           ├── dispatcher-servlet.xml
│   │           └── web.xml
│   │
│   └── test/
│       └── java/
│
├── pom.xml
├── README.md
└── target/
```

---

## ⚙️ Configuration Files

### `ApplicationContext.xml`

Contains the Spring bean configuration and database configuration.

```text
src/main/resources/ApplicationContext.xml
```

### `dispatcher-servlet.xml`

Configures the Spring MVC Dispatcher Servlet.

```text
src/main/webapp/WEB-INF/dispatcher-servlet.xml
```

### `web.xml`

Contains servlet mapping and application deployment configuration.

```text
src/main/webapp/WEB-INF/web.xml
```

### `pom.xml`

Contains Maven dependencies and build configuration.

---

# 📖 API Endpoints

| Use Case | Endpoint                        | Method | Description                     |
| -------- | ------------------------------- | ------ | ------------------------------- |
| UC-01    | `/greetings`                    | POST   | Create a new greeting           |
| UC-02    | `/greetings/{id}`               | GET    | Get a greeting by ID            |
| UC-03    | `/greetings`                    | GET    | Get all greetings               |
| UC-04    | `/greetings/{id}`               | PUT    | Update a greeting               |
| UC-05    | `/greetings/{id}`               | DELETE | Delete a greeting               |
| UC-06    | `/greetings/search?name={name}` | GET    | Search greetings by name        |
| UC-07    | `/greetings/user/{name}`        | GET    | Get greetings created by a user |

---

# 🔌 API Details

## 1️⃣ Create Greeting

### Endpoint

```http
POST /greetings
```

### Request Body

```json
{
  "name": "Navya",
  "message": "Hello, welcome to My Greetings App!"
}
```

---

## 2️⃣ Get Greeting by ID

### Endpoint

```http
GET /greetings/{id}
```

### Example

```http
GET /greetings/1
```

---

## 3️⃣ Get All Greetings

### Endpoint

```http
GET /greetings
```

---

## 4️⃣ Update Greeting

### Endpoint

```http
PUT /greetings/{id}
```

### Example

```http
PUT /greetings/1
```

### Request Body

```json
{
  "name": "Navya",
  "message": "Hello! Your greeting has been updated."
}
```

---

## 5️⃣ Delete Greeting

### Endpoint

```http
DELETE /greetings/{id}
```

### Example

```http
DELETE /greetings/1
```

---

## 6️⃣ Search Greeting by Name

### Endpoint

```http
GET /greetings/search?name={name}
```

### Example

```http
GET /greetings/search?name=Navya
```

---

## 7️⃣ Get Greetings by User

### Endpoint

```http
GET /greetings/user/{name}
```

### Example

```http
GET /greetings/user/Navya
```

---

# ⚙️ Setup and Installation

## 1. Clone the Repository

```bash
git clone https://github.com/rnavya1017/MyGreetingsApp.git
```

Navigate to the project directory:

```bash
cd MyGreetingsApp
```

---

## 2. Configure the Database

Create a database in MySQL or PostgreSQL.

Example:

```sql
CREATE DATABASE greetings_db;
```

Update the database configuration in:

```text
ApplicationContext.xml
```

Configure the following details:

* Database URL
* Username
* Password
* Driver Class

---

## 3. Build the Project

Run:

```bash
mvn clean install
```

This will:

* Download dependencies
* Compile the application
* Run tests
* Generate the build artifact

---

## 4. Run the Application

You can run the application using Tomcat:

```bash
mvn tomcat7:run
```

Or build the WAR file:

```bash
mvn clean package
```

Then deploy the generated WAR file to the Tomcat `webapps` directory.

Start Tomcat and access the application.

---

# 🧪 Testing

The project uses **JUnit** for testing.

Run the tests using:

```bash
mvn test
```

---

# 📌 Business Rules

The application follows these business rules:

* Greeting name cannot be empty.
* Greeting message cannot be empty.
* Every greeting must have a unique ID.
* A user can create multiple greetings.
* A greeting can be updated using its ID.
* A greeting can be deleted using its ID.
* If a greeting does not exist, an appropriate error should be returned.

---

# 🔄 Application Flow

```text
                    Client
                      |
                      | HTTP Request
                      v
                DispatcherServlet
                      |
                      v
                  Controller
                      |
                      v
                   Service
                      |
                      v
                 Repository
                      |
                      v
                  Database
                      |
                      v
                 HTTP Response
```

---

# 🎯 Learning Concepts Covered

This project demonstrates:

* Java
* Spring MVC
* Dispatcher Servlet
* REST APIs
* CRUD Operations
* Layered Architecture
* Maven
* Database Integration
* Repository Pattern
* MVC Architecture

---

# 🔮 Future Enhancements

Possible future improvements include:

* Add Spring Boot support
* Add Spring Data JPA
* Add Hibernate
* Add DTO layer
* Add validation using Bean Validation
* Add global exception handling
* Add Swagger / OpenAPI documentation
* Add Spring Security
* Add JWT authentication
* Add logging
* Add pagination and sorting
* Dockerize the application

---

# 👩‍💻 Author

**R Navya**

Developed as part of Java and Spring Framework learning.

---

## ⭐ Support

If you found this project useful, consider giving it a **star ⭐** on GitHub.

Feel free to connect, explore the project, and contribute!

