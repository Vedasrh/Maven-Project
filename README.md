# Employee Management System
**Day 11 — Maven Fundamentals**

## Project Info
| Field | Value |
|---|---|
| GroupId | com.company.training |
| ArtifactId | employee-management |
| Version | 1.0 |
| Java | 21 |
| Maven | 3.8.7 |

## Directory Structure
```
employee-management/
├── src/
│   ├── main/java/com/company/training/
│   │   ├── Employee.java
│   │   ├── EmployeeManager.java
│   │   └── Main.java
│   └── test/java/com/company/training/
│       └── EmployeeTest.java
├── pom.xml
└── README.md
```

## Build & Run Commands
```bash
# Compile
mvn compile

# Run Tests
mvn test

# Package (generates JAR)
mvn package

# Clean build
mvn clean package

# Run the JAR
java -jar target/employee-management-1.0.jar
```

## Git Commands
```bash
git init
git add .
git commit -m "Day11 Maven Project Setup"
git remote add origin <your-repo-url>
git push -u origin main
```

## Dependencies
- **commons-lang3 3.14.0** — Apache Commons Lang (string utilities)
- **junit 4.13.2** — Unit testing (test scope)
