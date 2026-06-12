# Public Asset Management System (PAMS)
### Municipal Grievance Redressal Portal

A comprehensive web-based platform built using **Java Spring Boot**, **JSP**, **Spring Data JPA**, and **MySQL**. This system serves as a bridge between citizens and municipal authorities, allowing users to report issues regarding public infrastructure (e.g., streetlights, roads, water pumps, parks) and enabling administrators to track, assign, and resolve these grievances efficiently.

---

## 🚀 Key Features

### Citizen (User) Portal
* **User Accounts**: Register, log in, secure session handling, and password reset functionalities.
* **Raise Grievances**: Submit complaints linked to specific public assets, select asset categories, provide details, specify the location, and report fault dates.
* **Track Status**: Monitor complaints in real-time (statuses: `PENDING`, `IN_PROGRESS`, `RESOLVED`, `DAMAGED`).
* **History Log**: View a history of all raised complaints.

### Admin Portal
* **Interactive Dashboard**: Overview of key statistics, total active complaints, and quick action panels.
* **Asset Management**: Catalog and track public assets, register new assets, and update their health statuses.
* **Complaint Assignment**: Review pending grievances and assign specific complaints to available technicians.
* **Technician Database**: Manage a team of technicians, categorized by specializations (Electrical, Plumbing, Road Maintenance, Civil) and track their availability.
* **Maintenance Logs**: Track historical records of actions taken on any grievance by technicians.

---

## 🛠️ Technology Stack

* **Backend Framework**: Spring Boot 3.2.3 (Java 17+)
* **Database Access**: Spring Data JPA & Hibernate
* **Database**: MySQL Database
* **Frontend UI**: JSP (JavaServer Pages), JSTL, HTML5, CSS3, JavaScript
* **Build Tool**: Maven

---

## 📋 Prerequisites

Before running the application, make sure you have the following installed:
* **Java Development Kit (JDK)**: Version 17 or higher
* **MySQL Server**: Running on port `3306`
* **Apache Maven**: (Or use the bundled Maven wrapper `./mvnw`)

---

## ⚙️ Configuration & Database Setup

1. **MySQL Database Configuration**:
   The project connects to your local MySQL database. The database connection properties can be updated in `src/main/resources/application.properties`:
   
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/pams_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
   spring.datasource.username=root
   spring.datasource.password=root
   ```
   *Replace the username/password with your local MySQL credentials.*

2. **Automatic DB Creation & Seeding**:
   * The database `pams_db` is automatically created on startup if it does not exist.
   * Hibernate creates the tables dynamically (`spring.jpa.hibernate.ddl-auto=update`).
   * Default test data is seeded automatically from `src/main/resources/data.sql` during the first startup.

---

## 🏃 How to Run the Application

You can launch the application locally using the Maven wrapper:

```bash
# Windows
.\mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

Once started, open your browser and navigate to:
🌐 **[http://localhost:8083](http://localhost:8083)**

---

## 🔑 Test Credentials

To test the application, log in with the following preset credentials:

| Role | Email Address | Password | Name |
| :--- | :--- | :--- | :--- |
| **Admin** | `admin@pams.com` | `admin123` | Admin User |
| **User (Citizen)** | `vedant@example.com` | `password123` | Vedant Joshi |
| **User (Citizen)** | `priya.k@example.com` | `password123` | Priya Kulkarni |

---

## 📁 Project Structure

```text
PAMS
├── src/
│   ├── main/
│   │   ├── java/com/pams/
│   │   │   ├── config/          # CORS & Web config
│   │   │   ├── controller/      # Auth & Complaint Controllers
│   │   │   ├── model/           # JPA Entities (Asset, Complaint, Tech, User, Log)
│   │   │   ├── repository/      # Spring Data JPA Repositories
│   │   │   └── service/         # Business logic & Email notifications
│   │   ├── resources/
│   │   │   ├── application.properties  # Database & Spring configuration
│   │   │   └── data.sql                # Initial seed data script
│   │   └── webapp/
│   │       └── WEB-INF/jsp/     # JSP Pages (Views)
│   └── test/                    # JUnit and integration tests
├── pom.xml                      # Maven project dependencies
└── README.md                    # Project documentation
```