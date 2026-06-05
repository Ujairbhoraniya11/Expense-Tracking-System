# 💰 Expense Tracking System

A console-based daily expense tracking application built in Java.
Allows users to record, view, and delete personal expenses across three categories — Study, Wear, and Eating.

---

## 📋 Table of Contents

- [About the Project](#about-the-project)
- [Features](#features)
- [Project Structure](#project-structure)
- [Class Overview](#class-overview)
- [Technologies Used](#technologies-used)
- [OOP Concepts Used](#oop-concepts-used)
- [How to Run](#how-to-run)
- [How to Use](#how-to-use)
- [File Storage Format](#file-storage-format)
- [Input Validation](#input-validation)
- [What I Learned](#what-i-learned)

---

## 📖 About the Project

This is a Java console application that helps users track their daily expenses.
Users can add expenses under three categories, search by date, delete by date, and view all expenses.

Data is stored in plain text files so it persists between sessions.
During a session, all data is loaded into an `ArrayList` in memory for fast access —
files are only touched when data actually changes.

---

## ✨ Features

- ✅ Add expenses under **Study**, **Wear**, or **Eating** category
- ✅ Delete expenses by date — with feedback if no match found
- ✅ Search and view expenses by date within a category
- ✅ View all expenses across all three categories at once
- ✅ Input validation — handles wrong date format and non-numeric amount gracefully
- ✅ Data persists between program runs via text file storage
- ✅ Clean enum-based menu system with Back option at every level
- ✅ Success and error messages for every operation

---

## 🏗️ Project Structure

```
ExpenseTrackingSystem/
│
├── Main.java                  ← Entry point, menu system, enums
├── ExpenseManager.java        ← Parent class — core logic (load, add, delete, view)
├── ExpenseOperations.java     ← Interface — defines required operations
├── ExpenseFileReader.java     ← Reads all expenses for display
├── Expense.java               ← Data class — holds one expense record
├── Study.java                 ← Study category — extends ExpenseManager
├── Wear.java                  ← Wear category — extends ExpenseManager
├── Eating.java                ← Eating category — extends ExpenseManager
│
├── StudyExpenses.txt          ← Study expense data (auto-created)
├── WearExpenses.txt           ← Wear expense data (auto-created)
└── EatingExpenses.txt         ← Eating expense data (auto-created)
```

---

## 🧩 Class Overview

| Class | Role |
|---|---|
| `Main` | Entry point — menu loop, enum definitions, file initialization |
| `ExpenseManager` | Parent class — shared logic for all categories |
| `Expense` | Data class — stores one expense (name, location, date, amount) |
| `ExpenseOperations` | Interface — contract for `add()`, `del()`, `viewByDate()` |
| `ExpenseFileReader` | Reads all three files and displays all expenses |
| `Study` | Study category — overrides `add()` with study-specific prompts |
| `Wear` | Wear category — overrides `add()` with wear-specific prompts |
| `Eating` | Eating category — overrides `add()` with eating-specific prompts |

---

## 🛠️ Technologies Used

| Technology | Version | Purpose |
|---|---|---|
| Java | 17+ | Core language |
| `java.nio.file.Files` | Java 7+ | Modern file read/write |
| `java.time.LocalDate` | Java 8+ | Date parsing and validation |
| `java.util.ArrayList` | Java 2+ | In-memory expense storage during session |
| `java.util.Scanner` | Java 5+ | Console input |
| `java.util.InputMismatchException` | Java 5+ | Menu input error handling |

---

## 🧱 OOP Concepts Used

### 1. Encapsulation
All fields in `Expense` are `private` with public getter methods.
No outside class can directly modify expense data.

```java
class Expense {
    private String name;
    private String location;
    private String date;
    private int amount;

    public String getName()     { return name; }
    public String getLocation() { return location; }
    public String getDate()     { return date; }
    public int getAmount()      { return amount; }
}
```

### 2. Inheritance
`Study`, `Wear`, and `Eating` all extend the `ExpenseManager` parent class.
Shared logic — `loadFromFile()`, `addExpense()`, `deleteByDate()`, `showExpensesByDate()`,
`askDate()`, `askAmount()` — is written once in the parent and reused by all three.

```java
class Study  extends ExpenseManager implements ExpenseOperations { ... }
class Wear   extends ExpenseManager implements ExpenseOperations { ... }
class Eating extends ExpenseManager implements ExpenseOperations { ... }
```

### 3. Abstraction
`ExpenseOperations` interface defines what every expense category must be able to do,
without defining how it does it.

```java
interface ExpenseOperations {
    void add();
    void del();
    void viewByDate();
}
```

### 4. Polymorphism
All three categories respond to `add()`, `del()`, and `viewByDate()` through the same interface,
but each shows category-specific prompts in `add()`.

---

## ▶️ How to Run

### Requirements
- Java 17 or higher installed
- Any terminal or command prompt

### Steps

**1. Clone or download the project**

**2. Compile all files**
```bash
javac *.java
```

**3. Run**
```bash
java Main
```

> Text files (`StudyExpenses.txt`, `WearExpenses.txt`, `EatingExpenses.txt`) are created automatically on first run if they don't exist.

---

## 📱 How to Use

### Main Menu
```
Functionality
1. Expenses Operations   → Add or Delete expenses
2. View Expenses         → Search by date or view all
3. Logout                → Exit the program
```

### Adding an Expense — Example
```
Select: 1 (Expenses Operations)
Select: 1 (Add)
Select: 1 (Study)

Enter Expenses Name          : Notebook
Enter Expenses bought Location : CityShop
Enter Expenses bought Date   : 2024-06-01
Enter Amount                 : 80

→ Expenses Added Successfully.
```

### Viewing by Date — Example
```
Select: 2 (View Expenses)
Select: 1 (Searching)
Select: 1 (Study)
Enter Expenses bought Date : 2024-06-01

Expenses Name     : Notebook
Expenses Location : CityShop
Expenses Date     : 2024-06-01
Expenses Amount   : 80
```

### Deleting by Date — Example
```
Select: 1 (Expenses Operations)
Select: 2 (Delete)
Select: 1 (Study)
Enter Expenses bought Date : 2024-06-01

→ Expenses Deleted Successfully.
```

### If No Match Found
```
Enter Expenses bought Date : 2024-01-01

→ No Expenses Found For Date : 2024-01-01
```

---

## 📁 File Storage Format

Data is stored as comma-separated values (CSV) in plain text files.

**Example — `StudyExpenses.txt`:**
```
Notebook,CityShop,2024-06-01,80
Pen,StatMart,2024-06-01,150
Ruler,StatMart,2024-06-02,30
```

Format per line: `name,location,date,amount`

Each file is loaded into an `ArrayList<Expense>` at program start.
All session operations (add, delete, view) work from the list in memory.
The file is only rewritten when data changes.

---

## 🛡️ Input Validation

### Date Validation
```
Enter Expenses bought Date(YYYY-MM-DD) : yesterday
→ Invalid Date Format Use YYYY-MM-DD (e.g. 2024-12-01)

Enter Expenses bought Date(YYYY-MM-DD) : 2024-06-01
→ accepted ✅
```

### Amount Validation
```
Enter Amount : abc
→ Invalid Amount. Please Enter A Number

Enter Amount : -50
→ Amount Must be Greater Than 0. Try Again.

Enter Amount : 150
→ accepted ✅
```

### Menu Validation
```
Press Number : 9
→ Invalid Choice. Enter 1 or 2 or 3

Press Number : abc
→ Please Enter a Number.
```

---

## 📚 What I Learned


| Concept | What I Applied |
|---|---|
| **ArrayList** | Load file once into memory, work from list all session |
| **try-with-resources** | Auto-close files, removed boilerplate finally blocks |
| **java.nio.file.Files** | Modern file I/O — `readAllLines()`, `writeString()` |
| **Input Validation** | `try-catch` on `parseInt()` and `LocalDate.parse()` with retry loops |
| **Enum** | Replaced magic numbers with named menu constants |

---

## 👤 Author

**MohammadUjair Bhoraniya**
- GitHub: https://github.com/Ujairbhoraniya11
- LinkedIn: https://www.linkedin.com/in/mohammadujair-bhoraniya-3b0617409/

---
