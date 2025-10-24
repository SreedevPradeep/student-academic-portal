# 🎓 Student Academic Portal

## Project Overview
A complete web-based Academic Management System prototype for colleges and universities. This system demonstrates Object-Oriented Programming principles while providing real-world functionality for managing student academic records.

## Features

### For Students:
- ✅ Secure login with institutional ID
- ✅ View personal academic dashboard
- ✅ Check internal and external marks
- ✅ View automatically calculated CGPA
- ✅ Subject-wise performance tracking
- ✅ Comprehensive marksheet display

### For Teachers:
- ✅ Secure login system
- ✅ Upload and update student marks
- ✅ View all uploaded marks
- ✅ Access complete student list
- ✅ Automatic grade calculation

### For Administrators:
- ✅ Register new students and teachers
- ✅ Manage user accounts
- ✅ Database management

## Technology Stack

### Backend:
- **Language:** Java (JDK 17+)
- **Server:** Apache Tomcat 10.1
- **Framework:** Jakarta Servlets & JSP
- **Build Tool:** Maven

### Database:
- **DBMS:** MySQL 8.0
- **Driver:** MySQL Connector/J

### Frontend:
- **HTML5** - Structure
- **CSS3** - Styling with gradients and animations
- **JavaScript** - Dynamic form handling

## OOP Concepts Demonstrated

### 1. Inheritance
```java
User (Abstract Parent Class)
  ├── Student extends User
  └── Teacher extends User
```

### 2. Polymorphism
- **Interface Implementation:** UserDAO interface with multiple implementations (StudentDAO, TeacherDAO)
- **Method Overriding:** Abstract methods from User class overridden in subclasses

### 3. Encapsulation
- All model classes use private fields with public getters/setters
- Data hiding and controlled access

### 4. Abstraction
- Abstract User class with abstract methods
- UserDAO interface defining contract for data access

### 5. Design Patterns
- **Singleton Pattern:** DatabaseConnection class ensures single database connection
- **DAO Pattern:** Separates business logic from data access

## Database Schema

### Tables:
1. **users** - Authentication and role management
2. **students** - Student personal information
3. **teachers** - Teacher personal information
4. **subjects** - Course catalog
5. **marks** - Academic performance records

### Key Features:
- Foreign key relationships for data integrity
- Automatic CGPA calculation
- Computed column for total marks
- Unique constraints to prevent duplicate entries

## Installation & Setup

### Prerequisites:
- JDK 17 or higher
- MySQL 8.0
- Apache Tomcat 10.1
- Maven

### Steps:
1. Clone/Download project
2. Run database SQL script in MySQL
3. Update `DatabaseConnection.java` with your MySQL credentials
4. Build project: `mvn clean install`
5. Deploy WAR to Tomcat
6. Access at `http://localhost:8080/`

## Usage

### First Time Setup:
1. Access `/register.jsp` to register admin/teacher
2. Teachers can then upload marks
3. Students login to view their records

### Demo Data:
For testing, you can add sample data using MySQL:
```sql
-- See SQL script for sample INSERT statements
```

## Project Structure
```
StudentAcademicPortal/
├── src/main/
│   ├── java/com/academicportal/
│   │   ├── model/          # Entity classes
│   │   ├── dao/            # Data access layer
│   │   ├── servlet/        # Request handlers
│   │   └── util/           # Utility classes
│   └── webapp/
│       ├── student/        # Student pages
│       ├── teacher/        # Teacher pages
│       ├── WEB-INF/        # Configuration
│       └── *.html/jsp      # Web pages
└── pom.xml                 # Maven configuration
```

## Future Enhancements
- Email notifications for mark updates
- PDF marksheet generation
- Attendance tracking
- Fee management
- Mobile app version
- Multi-semester report cards
- Performance analytics dashboard

## Security Features
- Session-based authentication
- Role-based access control
- SQL injection prevention (PreparedStatements)
- Password encryption (can be enhanced with BCrypt)

## Team
- Developed as B.Tech OOP Project
- Demonstrates full-stack Java web development skills

## License
Educational Project - Free to use and modify

---
**Note:** This is a prototype system. For production use, implement additional security measures like password hashing (BCrypt), HTTPS, input validation, and comprehensive error handling.
```

---

## 5️⃣ **PRESENTATION PREPARATION**

### **Key Points to Highlight:**

#### **A) OOP Concepts Implementation:**

**Show the code and explain:**

1. **Inheritance Example:**
```
"Here you can see Student class extends User class, inheriting common properties like userId, password, role, while adding student-specific properties like CGPA, semester."
```

2. **Polymorphism Example:**
```
"We have UserDAO interface with login() method. StudentDAO and TeacherDAO both implement this interface but provide different implementations - this is polymorphism."
```

3. **Encapsulation Example:**
```
"All fields in Student class are private. We access them only through public getter and setter methods, maintaining data security."
```

4. **Abstraction Example:**
```
"User is an abstract class with abstract method getDisplayInfo(). Each subclass must implement it according to their needs."
```

#### **B) Database Integration:**
```
"We use JDBC to connect Java with MySQL. The DatabaseConnection class uses Singleton pattern ensuring only one connection exists."
```

#### **C) MVC Architecture:**
```
"Model: Student, Teacher classes
View: JSP pages
Controller: Servlets handle requests and responses"