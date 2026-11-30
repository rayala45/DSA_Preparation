# Week 1 – Day 1: Development Environment Setup

## 1. Objective

Set up the basic development environment required for Java development and project management.

## 2. Tools Installed

### 2.1 JDK (Java Development Kit) – 17/21

JDK is a software development kit used to develop, compile, and execute Java applications.

**Important components:**

- JDK – Provides tools required for Java development.
- JRE – Provides the runtime environment for executing Java applications (as a concept; modern JDK distributions package runtime components).
- JVM – Executes Java bytecode.

**Verify installation:**

```bash
java -version
javac -version
```

### 2.2 IDE (Integrated Development Environment)

An IDE provides tools to write, debug, compile, and run programs.

Examples:

- IntelliJ IDEA
- Eclipse
- Visual Studio Code

**Advantages:**

- Code completion
- Syntax highlighting
- Debugging support
- Error detection
- Project management

### 2.3 Git

Git is a distributed version control system used to track source code changes.

**Important commands:**

```bash
git --version
git init
git status
git add .
git commit -m "Initial commit"
git branch
git push
git pull
```

**Advantages:**

- Tracks code changes.
- Maintains project history.
- Supports multiple branches.
- Enables collaboration between developers.

### 2.4 Database Client

A database client is an application used to connect to, manage, and interact with databases.

Examples:

- MySQL Workbench
- DBeaver
- SQL Server Management Studio (SSMS)

**Common database operations:**

```sql
-- Create a database
CREATE DATABASE practice_db;

-- Select the database (MySQL)
USE practice_db;

-- Create a table
CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(100)
);

-- Retrieve records
SELECT * FROM students;
```

### 2.5 Repository Creation

A repository is a storage location where project source code and its version history are maintained.

**Steps:**

1. Create a repository on GitHub.
2. Clone the repository or initialize a local Git repository.
3. Add project files.
4. Commit changes.
5. Push changes to GitHub.

**Useful commands:**

```bash
git clone <repository-url>
git add .
git commit -m "Initial project setup"
git push origin main
```

## 3. Summary

| Tool              | Purpose                        |
| ----------------- | ------------------------------ |
| JDK 17/21         | Java development and execution |
| IDE               | Writing and debugging code     |
| Git               | Version control                |
| Database Client   | Database management            |
| GitHub Repository | Remote source code storage     |

## 4. Key Takeaways

- JDK is required to develop Java applications.
- An IDE makes coding and debugging easier.
- Git tracks changes in source code.
- GitHub stores repositories remotely and supports collaboration.
- A database client helps manage database operations.

## 5. Day 1 Completion Checklist

- [ ] JDK 17/21 installed and verified.
- [ ] IDE installed and configured.
- [ ] Git installed and configured.
- [ ] Database client installed.
- [ ] GitHub repository created.
- [ ] Local repository connected to GitHub.

## 6. Next Steps

- Create a basic Java project.
- Write and execute the first Java program.
- Practice basic Git commands.
- Connect to a database and execute basic SQL queries.
