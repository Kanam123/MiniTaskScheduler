# 🗓️ Mini Task Scheduler (Console Version)

A **Java console-based application** that helps users add, view, delete, and manage daily tasks in an organized way.  
This project focuses on core Java concepts such as **conditional logic, ArrayList management, modular programming, and file handling**.

---

## 🚀 Features

### Core Features
- 🆕 Add a new task  
- 📋 View all existing tasks (in numbered list)  
- ❌ Delete a specific task by its number  
- 🔁 Loop continuously until the user exits  

### Optional / Enhanced Features
- ✅ Mark a task as completed  
- 💾 Save and load tasks using **File I/O** (`tasks.txt`)  
- ⏰ Optionally include **task deadline/time**  
- 🧾 Add confirmation before deleting a task  
- 💡 Simple, menu-driven console interface  

---

## 🧰 Tools & Technologies Used

| Component | Description |
|------------|--------------|
| **Language** | Java (SE 8 or higher) |
| **IDE** | IntelliJ IDEA, Eclipse, BlueJ, VS Code, or Replit |
| **Java Classes** | `Scanner`, `ArrayList`, `FileReader`, `BufferedReader`, `FileWriter`, `BufferedWriter` |

---

## 🧩 Concepts Used

- Java syntax & structure  
- Input handling with **Scanner**  
- Dynamic data storage with **ArrayList**  
- Loops (`while`, `for`) for repeated interaction  
- Conditional logic (`if`, `switch`)  
- Modular programming (methods for add, delete, view)  
- String formatting and console output  
- File I/O for data persistence  

---

## 💻 How to Run the Program

1. Open the code in any Java IDE or online compiler (like Replit).
2. Compile the file:
   ```bash
   javac MiniTaskScheduler.java


=====================================
   🗓️  Welcome to Mini Task Scheduler  
=====================================

Choose an option:
1. Add a new task
2. View all tasks
3. Delete a task
4. Mark task as completed
5. Exit
Enter your choice: 1

Enter task title: Complete Java Project
Enter description (optional): Finish the console app
Enter deadline/time (optional): 5th Oct
✅ Task added successfully!

Choose an option:
1. Add a new task
2. View all tasks
3. Delete a task
4. Mark task as completed
5. Exit
Enter your choice: 2

📋 Your Tasks:
Task #1
Title: Complete Java Project
Description: Finish the console app
Deadline: 5th Oct
Status: ❌ Pending
