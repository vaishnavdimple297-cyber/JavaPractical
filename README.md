Student Result Processing System

1. Project Introduction

The Student Result Processing System is a console-based Java application developed to manage student academic results. It accepts student details and marks in five subjects and automatically calculates total marks, percentage, grade, CGPA and class rank.

The system also provides file-handling facilities to save all student records and generate individual report cards.

2. Objectives

- To accept student details and subject marks.
- To calculate total marks and percentage.
- To calculate grades and CGPA automatically.
- To display class rankings based on total marks.
- To save student records using file handling.
- To generate individual student report cards.
- To reduce manual work and calculation errors.

3. Features

1. Add Student Result
2. Display Class Results
3. Calculate Total and Percentage
4. Calculate Grade and CGPA
5. Generate Class Rank
6. Save All Results
7. Load Saved Results
8. Generate Individual Report Card

4. Subjects

The system considers five subjects, each carrying 100 marks:

- Java
- Data Structures
- Operating Systems
- DBMS
- Mathematics

Maximum Marks: 500

5. Technologies Used

- Programming Language: Java
- IDE: Visual Studio Code
- JDK: Java Development Kit
- Input: Scanner Class
- Data Storage: Array and ArrayList
- File Storage: Text Files

6. Java Concepts Used

- Classes and Objects
- Constructors
- Arrays
- ArrayList
- Scanner Class
- Methods
- Conditional Statements
- Loops
- Sorting
- Exception Handling
- File Handling

7. Calculation Logic

Total Marks: Sum of marks obtained in all five subjects.

Percentage: Total Marks / 5.

CGPA: Percentage / 9.5 (maximum 10).

Grade Calculation:

Percentage| Grade
90–100| A+
80–89.99| A
70–79.99| B
60–69.99| C
50–59.99| D
40–49.99| E
Below 40| F

Note: These are demonstration grading rules. The official college grading scheme should be used if prescribed.

8. Project Structure

Student_Result_Processing_System/

- src/
  - StudentResultSystem.java
- README.md
- .gitignore
- results.txt (generated after saving results)
- ReportCard_<roll>.txt (generated report card)

9. How to Run the Project in VS Code

1. Install JDK on your computer.
2. Install Visual Studio Code.
3. Install the Extension Pack for Java.
4. Open the project folder in VS Code.
5. Open StudentResultSystem.java.
6. Open Terminal → New Terminal.
7. Compile the program using:

"javac -d out src/StudentResultSystem.java"

8. Run the program using:

"java -cp out StudentResultSystem"

10. Application Menu

The program displays the following menu:

1. Add Student Result
2. Display Class Results
3. Save All Results
4. Load Saved Results
5. Save Individual Report Card
6. Exit

The user can select an option by entering its corresponding number.

11. File Handling

The project uses Java file-handling classes:

- FileWriter
- PrintWriter
- FileReader
- BufferedReader

The "results.txt" file stores all student records, while individual report cards are stored in separate text files.

12. GitHub Upload Instructions

To upload the project to GitHub:

1. Create a new repository on GitHub.
2. Open the project folder in VS Code.
3. Open the terminal.
4. Execute the following commands:

"git init"

"git add ."

"git commit -m "Add Student Result Processing System""

"git branch -M main"

"git remote add origin https://github.com/YOUR-USERNAME/student-result-processing-system.git"

"git push -u origin main"

Replace YOUR-USERNAME with your GitHub username.

13. Expected Outcome

The application successfully accepts student information, calculates academic results, displays class rankings and saves student records and individual report cards using file handling.

14. Future Enhancements

- Database connectivity using MySQL.
- Semester-wise result management.
- PDF report card generation.
- Student login system.
- Search, update and delete student records.

15. Conclusion

The Student Result Processing System demonstrates the practical implementation of Java programming concepts such as object-oriented programming, arrays, ArrayList, methods, sorting, exception handling and file handling.

It provides an efficient way to calculate and manage student academic results through a simple console-based application.

Project Name: Student Result Processing System
Programming Language: Java
Application Type: Console-Based Java Mini Project
