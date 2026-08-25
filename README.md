# My Greetings App 🎉

## 📌 Project Overview
The **My Greetings App** is a simple Java-based web application that allows users to manage greeting messages.  
Users can **create, view, update, delete, and search** greetings, with all data stored in a relational database.

---

## 🚀 Features
- Create new greetings
- View a specific greeting by ID
- View all greetings
- Update existing greetings
- Delete greetings
- Search greetings by name
- View greetings created by a particular user

---

## 🧑‍💻 Tech Stack
- **Java** (Core language)
- **Spring MVC** (Controller & Dispatcher Servlet)
- **Maven** (Build & dependency management)
- **Relational Database** (e.g., MySQL/PostgreSQL)
- **JSP/Servlets** (Web layer)
- **JUnit** (Testing)

---
## 📂 Project Structure

MyGreetingsApp/
├── controller/       # Handles HTTP requests
├── service/          # Business logic
├── repository/       # Database access layer
├── model/            # Data models/entities
├── resources/        # Config files (ApplicationContext.xml)
├── webapp/WEB-INF/   # Web configs (dispatcher-servlet.xml, web.xml)
├── test/             # Unit & integration tests
├── target/           # Build artifacts (ignored in Git)
├── pom.xml           # Maven build file
└── README.md         # Project documentation


---

## ⚙️ Configuration Files
- `resources/ApplicationContext.xml` → Spring bean configuration
- `webapp/WEB-INF/dispatcher-servlet.xml` → Dispatcher servlet mapping
- `webapp/WEB-INF/web.xml` → Deployment descriptor
- `pom.xml` → Maven dependencies and build setup

---

## 🛠 Setup & Installation
1. **Clone the repository**
   ```bash
   git clone https://github.com/<your-username>/MyGreetingsApp.git
   cd MyGreetingsApp
2.**Build the project**
```bash 
   mvn clean install

3. **Run the application**
```bash
mvn tomcat7:run

or deploy the WAR file to your preferred servlet container (Tomcat/Jetty).

---

📖 API Endpoints
Use Case ID	Endpoint	Method	Description
UC-01	/greetings	POST	Create Greeting
UC-02	/greetings/{id}	GET	Get Greeting by ID
UC-03	/greetings	GET	Get All Greetings
UC-04	/greetings/{id}	PUT	Update Greeting
UC-05	/greetings/{id}	DELETE	Delete Greeting
UC-06	/greetings/search?name={name}	GET	Search Greetings by Name
UC-07	/greetings/user/{name}	GET	Get Greetings by User

✅ Business Rules
Greeting name cannot be empty.

Greeting message cannot be empty.

Every greeting must have a unique ID.

A user can create multiple greetings.

A greeting can be updated or deleted using its ID.

If a greeting does not exist, return an appropriate error.


👨‍💻 Author
Developed by R  
Feel free to connect and contribute!
