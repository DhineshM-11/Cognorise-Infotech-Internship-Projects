# Student Result Management System

## 📌 Project Overview

The **Student Result Management System** is a Java console-based application developed to manage student academic records efficiently.

It allows users to add, view, search, update, delete, and sort student records. The application automatically calculates student grades based on their marks.

This project is developed using Core Java concepts, Object-Oriented Programming (OOP), and the Java Collections Framework.

## 🚀 Features

- **Add Student:** Add student details such as ID, name, and marks.
- **View Students:** Display all student records with their grades.
- **Search Student:** Search for a student using their unique ID.
- **Delete Student:** Remove student records using their ID.
- **Update Student:** Modify existing student names and marks.
- **Sort by Name:** Sort student records alphabetically by name.
- **Sort by Marks:** Sort student records in descending order of marks.
- **Automatic Grade Calculation:** Calculate grades based on student marks.
- **Input Validation:** Validate student IDs and names and handle invalid menu inputs.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **Concepts:** Object-Oriented Programming (OOP)
- **Collections Framework:** ArrayList
- **Sorting:** Collections.sort(), Comparator
- **Input Handling:** Scanner
- **Exception Handling:** try-catch

## 📂 Project Structure

```text
StudentResultManagement/
│
├── Main.java
├── Student.java
├── StudentService.java
│
└── README.md
```

### Class Responsibilities

**1. Main.java**
- Displays the main menu.
- Accepts user choices.
- Calls the appropriate methods from StudentService.
- Handles invalid menu inputs.

**2. Student.java**
- Defines student attributes such as student ID, name, marks, and grade.
- Provides getter and setter methods.
- Calculates grades based on student marks.

**3. StudentService.java**
- Implements student management operations.
- Maintains student records using ArrayList.
- Performs CRUD operations.
- Implements searching and sorting functionality.
- Validates student IDs and names.

## 📊 Grading System

| Marks | Grade |
|---|---|
| 90 and above | A+ |
| 80 – 89 | A |
| 70 – 79 | B+ |
| 60 – 69 | B |
| 50 – 59 | C |
| Below 50 | F |

## ⚙️ How to Run the Project

**Prerequisites:**
- Install JDK (Java Development Kit).
- Install an IDE such as Eclipse, IntelliJ IDEA, or VS Code.

**Step 1: Clone the Repository**

```bash
git clone https://github.com/your-username/StudentResultManagement.git
```

**Step 2: Open the Project**

Open the project folder in your preferred IDE.

**Step 3: Compile the Java Files**

Navigate to the project directory containing the Java source files and run:

```bash
javac -d . Main.java Student.java StudentService.java
```

**Step 4: Run the Application**

```bash
java StudentResultManagement.Main
```

## 💻 Application Menu

```text
===== STUDENT RESULT MANAGEMENT SYSTEM =====
1. Add Student
2. View Students
3. Search Student
4. Delete Student
5. Update Student
6. Sort by Name
7. Sort by Marks
8. Exit

Enter your choice:
```

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Implementing CRUD operations using Java.
- Understanding Object-Oriented Programming concepts.
- Working with ArrayList to store and manage records.
- Implementing sorting using Comparator.
- Handling exceptions using try-catch.
- Applying input validation and conditional statements.
- Organizing Java applications using separate classes.

## 👨‍💻 Author

**Dhinesh**

Java Developer | Java Full Stack Developer

---

⭐ If you find this project useful, feel free to star the repository!