# Java MVC-Based Management System

A mini Java project demonstrating the **Model-View-Controller (MVC)** design pattern — a professional architecture that cleanly separates data, display, and logic.

---

## Architecture

| Layer | File | Responsibility |
|---|---|---|
| **Model** | `Student.java` | Holds student data (id, name) |
| **View** | `StudentView.java` | Handles formatted console output |
| **Controller** | `StudentController.java` | Connects model & view; contains logic & getters/setters |
| **Entry Point** | `MVCMain.java` | Creates objects and drives the program |

```
MVCMain
   └── StudentController
         ├── Student        (Model)
         └── StudentView    (View)
```

---

## Project Structure

```
Week10_MVC/
├── src/
│   ├── Student.java
│   ├── StudentView.java
│   ├── StudentController.java
│   └── MVCMain.java
└── README.md
```

---

## How to Compile & Run

```bash
cd src
javac *.java
java MVCMain
```

> Requires **Java 8 or above**. Verify with `java -version`.

---

## Expected Output

```
--- Initial Student Data ---
============================
       Student Details
============================
Student ID   : 1
Student Name : Yashaswi
============================

--- Updated Student Data ---
============================
       Student Details
============================
Student ID   : 2
Student Name : Seven
============================
```

---

## Key Concepts

- **Model** stores raw data — no display logic
- **View** only handles output — no business logic
- **Controller** is the bridge — updates the model and triggers the view
- Changes to one layer don't break the others *(separation of concerns)*

---

## Learning Outcomes

- Understand and implement MVC architecture in Java
- Apply clean separation of concerns across classes
- Use getters and setters through a controller layer
- Build project-level, industry-ready Java structure