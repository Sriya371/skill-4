# Spring Core - Student Management System

A comprehensive Spring Boot application demonstrating **Dependency Injection** concepts including Constructor Injection and Setter Injection using XML-based configuration.

---

## 📋 Project Overview

This project showcases:
- ✅ **Constructor Injection** - Injecting dependencies via constructor
- ✅ **Setter Injection** - Injecting dependencies via setter methods
- ✅ **XML-based Configuration** - Spring Bean configuration using `applicationContext.xml`
- ✅ **Spring Boot Integration** - Modern Spring Boot application structure
- ✅ **User Input Handling** - Interactive console application with input validation
- ✅ **Error Handling** - Graceful exception handling for invalid inputs

---

## 🏗️ Project Structure

```
springcore-student/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/klu/
│   │   │       ├── model/
│   │   │       │   ├── Course.java          # Course model with constructor injection
│   │   │       │   └── Student.java         # Student model with constructor & setter injection
│   │   │       ├── config/                  # (Optional) For future Java-based config
│   │   │       └── SpringcoreStudentApplication.java  # Main application class
│   │   └── resources/
│   │       ├── application.properties       # Spring Boot configuration
│   │       └── applicationContext.xml       # Spring Bean definitions
│   └── test/
│       └── java/
│           └── com/klu/
│               └── SpringcoreStudentApplicationTests.java
├── pom.xml                                  # Maven configuration
└── README.md                                # This file
```

---

## 🔧 Technologies & Dependencies

| Technology | Version |
|-----------|---------|
| Java | 21 |
| Spring Boot | 4.0.3 |
| Spring Context | Included in spring-boot-starter |
| Maven | 3.x |

### Key Dependencies (pom.xml):
```xml
<!-- Spring Boot Starter (includes Spring Framework) -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter</artifactId>
</dependency>

<!-- Spring Boot DevTools (optional - for auto-reload) -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-devtools</artifactId>
    <scope>runtime</scope>
    <optional>true</optional>
</dependency>

<!-- Testing -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-test</artifactId>
    <scope>test</scope>
</dependency>
```

---

## 📦 Model Classes

### 1. **Course.java** - Constructor Injection Example
```java
public class Course {
    private String courseName;
    private int duration;      // in months
    
    // Constructor Injection
    public Course(String courseName, int duration) {
        this.courseName = courseName;
        this.duration = duration;
    }
    
    // Getters and toString()
}
```

**Key Concept:** Dependencies are injected through the constructor. Spring must know the values at construction time.

---

### 2. **Student.java** - Constructor & Setter Injection
```java
public class Student {
    private long studentId;
    private String name;
    private int year;
    private Course course;          // Injected via setter
    private String email;           // Injected via setter
    private String phoneNumber;     // Injected via setter
    
    // Constructor Injection (required fields)
    public Student(long studentId, String name, int year) {
        this.studentId = studentId;
        this.name = name;
        this.year = year;
    }
    
    // Setter Injection (optional fields)
    public void setCourse(Course course) { ... }
    public void setEmail(String email) { ... }
    public void setPhoneNumber(String phoneNumber) { ... }
    
    public void display() { ... }
}
```

**Key Concept:** 
- Required fields via constructor (Constructor Injection)
- Optional fields via setters (Setter Injection)
- Display method shows all student details

---

## ⚙️ Spring Configuration (XML)

**File:** `src/main/resources/applicationContext.xml`

```xml
<?xml version="1.0" encoding="UTF-8"?>
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xsi:schemaLocation="
       http://www.springframework.org/schema/beans
       https://www.springframework.org/schema/beans/spring-beans.xsd">

    <!-- Course Bean - Constructor Injection -->
    <bean id="course" class="com.klu.model.Course">
        <constructor-arg value="Spring Framework"/>
        <constructor-arg value="6"/>
    </bean>

    <!-- Student Bean - Constructor & Setter Injection -->
    <bean id="student" class="com.klu.model.Student">
        <!-- Constructor Arguments -->
        <constructor-arg value="101"/>
        <constructor-arg value="ram"/>
        <constructor-arg value="2026"/>
        
        <!-- Setter Injection -->
        <property name="course" ref="course"/>
        <property name="email" value="ram@klu.edu"/>
        <property name="phoneNumber" value="9876543210"/>
    </bean>

</beans>
```

---

## 🚀 Getting Started

### Prerequisites
- Java 21+ installed
- Maven 3.6+ installed
- Git (optional, for version control)

### Installation Steps

1. **Extract the Project**
   ```bash
   unzip springcore-student.zip
   cd springcore-student
   ```

2. **Build the Project**
   ```bash
   mvn clean install
   ```
   You should see: `BUILD SUCCESS`

3. **Run the Application**
   
   **Option 1: Using Maven**
   ```bash
   mvn spring-boot:run
   ```
   
   **Option 2: Using Java**
   ```bash
   java -jar target/springcore-student-0.0.1-SNAPSHOT.jar
   ```
   
   **Option 3: Using VS Code**
   - Open `src/main/java/com/klu/SpringcoreStudentApplication.java`
   - Click **Run** button above the `main` method
   - Or press `F5` to debug

---

## 💻 Usage

When you run the application, it will prompt you for student information:

```
=== Spring Dependency Injection - Student Information ===

Enter Student ID: 101
Enter Student Name: ram
Enter Academic Year: 2026
Enter Email: ram@klu.edu
Enter Phone Number: 9876543210
Enter Course Name: Spring Framework
Enter Course Duration (months): 6

=== Student Details ===

Student ID      : 101
Student Name    : ram
Academic Year   : 2026
Email           : ram@klu.edu
Phone Number    : 9876543210
Course          : Spring Framework (6 months)
```

### Input Validation
- **Student ID & Duration:** Must be numeric (supports large numbers up to 9.2 trillion)
- **Year & Duration:** Must be integers
- **Text Fields:** Can contain any string
- **Error Handling:** Invalid input shows error message with guidance

---

## 🔑 Key Learning Points

### 1. Constructor Injection
- **Pros:** Immutability, mandatory fields clear, easier to test
- **Cons:** More verbose, difficult with many parameters
- **Use Case:** Required dependencies

```xml
<bean id="course" class="com.klu.model.Course">
    <constructor-arg value="Spring Framework"/>
    <constructor-arg value="6"/>
</bean>
```

### 2. Setter Injection
- **Pros:** Flexible, easy to understand, optional fields
- **Cons:** Mutability, order doesn't matter
- **Use Case:** Optional dependencies

```xml
<property name="email" value="ram@klu.edu"/>
<property name="course" ref="course"/>
```

### 3. Bean References
- Use `ref` attribute to reference other beans
- Use `value` attribute for primitive types and Strings

```xml
<!-- Reference to another bean -->
<property name="course" ref="course"/>

<!-- Literal values -->
<property name="email" value="ram@klu.edu"/>
```

---

## 📊 How Spring Dependency Injection Works

```
1. Spring reads applicationContext.xml
   ↓
2. Identifies bean definitions (Course, Student)
   ↓
3. For Course bean:
   - Creates new Course object via constructor
   - Passes values: "Spring Framework", 6
   ↓
4. For Student bean:
   - Creates new Student object via constructor
   - Passes values: 101, "ram", 2026
   ↓
5. Sets properties via setter methods:
   - setCourse(course) → reference to Course bean
   - setEmail("ram@klu.edu") → literal value
   - setPhoneNumber("9876543210") → literal value
   ↓
6. Bean is fully initialized and ready to use
```

---

## 🧪 Testing

Run the test suite:
```bash
mvn test
```

Expected output:
```
Running com.klu.SpringcoreStudentApplicationTests
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
```

---

## 🐛 Troubleshooting

### Issue: "Cannot find applicationContext.xml"
**Solution:** Ensure the file is in `src/main/resources/` (not in src/main/java/)

### Issue: "Class not found"
**Solution:** Run `mvn clean compile` to recompile

### Issue: "InputMismatchException"
**Solution:** Enter correct data type (numbers for ID/Year, text for names)

### Issue: "BUILD FAILURE"
**Solution:** 
```bash
mvn clean install -X  # Verbose output for debugging
```

---

## 📈 Next Steps / Extensions

### Annotation-Based Configuration
Replace XML config with Java annotations:
```java
@Component
public class Course { ... }

@Component
public class Student { ... }

@Autowired
private Course course;
```

### Java-Based Configuration
Use `@Configuration` and `@Bean`:
```java
@Configuration
public class AppConfig {
    @Bean
    public Course course() {
        return new Course("Spring Boot", 8);
    }
}
```

### Database Integration
Add JPA/Hibernate to persist students:
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>
```

### REST API
Convert to REST service using Spring Web:
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
```

---

## 📚 Additional Resources

- [Spring Framework Documentation](https://spring.io/projects/spring-framework)
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Dependency Injection Guide](https://docs.spring.io/spring-framework/docs/current/reference/html/core.html#beans-introduction)
- [Maven Documentation](https://maven.apache.org/guides/)

---

## 📄 License

This project is part of the Spring Core learning series.

---

## 👤 Author

Created for educational purposes to understand Spring Framework fundamentals.

---

## ✅ Checklist

- [x] Project structure created
- [x] Model classes implemented
- [x] XML configuration setup
- [x] Constructor injection working
- [x] Setter injection working
- [x] User input handling
- [x] Error handling & validation
- [x] Tests passing
- [x] README documentation

---

## 🤝 Support

For issues or questions, refer to the troubleshooting section or consult the Spring Framework documentation.

**Happy Learning! 🚀**
