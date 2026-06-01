# Student Record Management System

A simple Java console application to manage student records using basic CRUD operations — built as part of the ElevateLabs Java Developer Internship (Task 2).

---

## What it does

You can run this program in the terminal and manage student data through a menu-driven interface. The four things it lets you do:

- **Add** a new student with an ID, name, and marks
- **View** all existing student records in a table
- **Update** a student's name or marks using their ID
- **Delete** a student record by ID

---

## How to run it

Make sure you have Java installed. You can check by running `java -version` in your terminal.

**Compile:**
```bash
javac Student.java StudentManager.java Main.java
```

**Run:**
```bash
java Main
```

---

## Project files

- `Student.java` — defines the Student class with fields for ID, name, and marks
- `StudentManager.java` — handles all the add, view, update, and delete logic using an ArrayList
- `Main.java` — the entry point; shows the menu and takes user input

---

## Concepts used

- Classes and Objects
- Encapsulation (private fields with getters and setters)
- ArrayList for storing student data
- Loops and switch-case for the menu
- Scanner for user input

---

Made by Khushi Choudhury — ElevateLabs Java Developer Internship
