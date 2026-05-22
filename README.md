# Student Library Management System

A command-line Library Management System built with core Java — no frameworks, no libraries, just pure Java demonstrating OOP and Data Structures.

## Tech Stack
- Pure Java 21 (no frameworks!)
- SQLite via Java file serialization
- Data Structures: HashMap, Stack, ArrayList, Stream API

## Features
- Add / remove / search books
- Register students
- Borrow and return books with due dates
- Overdue fine calculation
- Statistics dashboard
- Undo last action using Stack
- Data saved to file — persists between runs

## Project Structure
```
library-app/
├── src/
│   ├── Main.java      ← Entry point + menu
│   ├── Book.java      ← Book entity
│   ├── Student.java   ← Student entity
│   └── Library.java   ← Core logic + data structures
└── README.md
```

## How to Run (2 commands!)

### Step 1 — Compile
```bash
javac src/*.java
```

### Step 2 — Run
```bash
java src.Main
```

That's it! No Maven, no Spring Boot, no setup.

## Data Structures Used (Interview Talking Points)
- **HashMap<Integer, Book>** — O(1) book lookup by ID vs O(n) linear search
- **HashMap<String, Student>** — O(1) student lookup by student ID
- **Stack<String>** — undo last borrow action (LIFO — Last In First Out)
- **ArrayList** — track borrowed book IDs per student
- **Stream API** — filter available books, sort by category, group stats
- **File Serialization** — persist data between program runs
