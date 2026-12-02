# 🎓 Student Result Processing System

A Java-based Student Result Processing System developed using **Java Swing GUI**. This application helps manage student academic records, calculate results, generate grades, and maintain student rankings.

## 📌 Project Overview

The Student Result Processing System is a desktop-based application designed to simplify student result management.

It allows users to enter student details and subject marks, automatically calculates total marks, percentage, grade, CGPA, and rank, and displays the results in a graphical table.

The application also provides file handling functionality to save and load student records and generate individual report cards.

## ✨ Features

- **Add Student Records:** Enter student name, roll number, and subject-wise marks.
- **Automatic Calculation:** Calculate total marks and percentage.
- **Grade Calculation:** Automatically assign grades based on percentage.
- **CGPA Calculation:** Calculate CGPA based on percentage.
- **Student Ranking:** Automatically calculate student ranks.
- **Display Results:** Display student records in a JTable.
- **Save Results:** Store all student records in a text file.
- **Load Results:** Retrieve previously saved student records.
- **Individual Report Card:** Generate and save individual student report cards.
- **Input Validation:** Prevent invalid marks and duplicate roll numbers.
- **GUI Interface:** User-friendly graphical interface using Java Swing.

## 🛠️ Technologies Used

- **Java** – Core programming language
- **Java Swing** – Graphical User Interface
- **AWT** – GUI components and layouts
- **JTable** – Displaying student results
- **File Handling** – Reading and writing student records
- **Exception Handling** – Handling invalid inputs and file errors

## 📚 Subjects

The system manages marks for the following five subjects:

1. Java
2. Data Structures
3. Operating Systems
4. DBMS
5. Mathematics

Each subject carries 100 marks.

## 🧮 Result Calculation

- **Total Marks:** Sum of marks obtained in all five subjects.
- **Percentage:** Total Marks / 5
- **CGPA:** Percentage / 9.5 (maximum 10)
- **Grade:** Calculated according to the percentage.
- **Rank:** Assigned according to total marks obtained.

### Grade Criteria

| Percentage | Grade |
|---|---|
| 90–100 | A+ |
| 80–89 | A |
| 70–79 | B |
| 60–69 | C |
| 50–59 | D |
| 40–49 | E |
| Below 40 | F |

## 💻 How to Run the Project

### Prerequisites

- Java JDK installed
- Visual Studio Code or any Java IDE

### Steps

1. Clone this repository:

   ```bash
   git clone https://github.com/your-username/Student-Result-Processing-System.git
   ```

2. Open the project folder in VS Code.

3. Open the Java source file:

   `StudentResultSystem.java`

4. Compile the program:

   ```bash
   javac StudentResultSystem.java
   ```

5. Run the application:

   ```bash
   java StudentResultSystem
   ```

6. The Student Result Processing System GUI window will open.

## 📂 Project Structure

```text
Student-Result-Processing-System/
│
├── StudentResultSystem.java
├── results.txt
├── ReportCard_CO2554.txt
└── README.md
```

*Note: The text files are generated automatically when records are saved.*

## 📊 Sample Result

| Subject | Marks |
|---|---:|
| Java | 98 |
| Data Structures | 76 |
| Operating Systems | 56 |
| DBMS | 56 |
| Mathematics | 87 |
| **Total** | **373/500** |
| **Percentage** | **74.60%** |
| **Grade** | **B
