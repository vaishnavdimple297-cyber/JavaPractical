import java.io.*;
import java.util.*;

public class StudentResultSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    static final String FILE_NAME = "results.txt";

    static String[] subjects = {
        "Java",
        "Data Structures",
        "Operating Systems",
        "DBMS",
        "Mathematics"
    };

    // Student class
    static class Student {
        String name, roll;
        int[] marks = new int[5];
        int total = 0;
        double percentage, cgpa;
        String grade;
        int rank;

        Student(String name, String roll, int[] marks) {
            this.name = name;
            this.roll = roll;
            this.marks = marks.clone();

            for (int m : marks) {
                total += m;
            }

            percentage = total / 5.0;
            cgpa = Math.min(10, percentage / 9.5);
            grade = calculateGrade(percentage);
        }
    }

    // Grade calculation
    static String calculateGrade(double p) {
        if (p >= 90) return "A+";
        else if (p >= 80) return "A";
        else if (p >= 70) return "B";
        else if (p >= 60) return "C";
        else if (p >= 50) return "D";
        else if (p >= 40) return "E";
        else return "F";
    }

    // Add student
    static void addStudent() {
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Roll Number: ");
        String roll = sc.nextLine().trim();

        if (name.isEmpty() || roll.isEmpty()) {
            System.out.println("Name and roll number cannot be empty!");
            return;
        }

        for (Student s : students) {
            if (s.roll.equalsIgnoreCase(roll)) {
                System.out.println("Roll number already exists!");
                return;
            }
        }

        int[] marks = new int[5];

        for (int i = 0; i < 5; i++) {
            while (true) {
                System.out.print("Enter marks in " + subjects[i] + ": ");

                try {
                    int m = Integer.parseInt(sc.nextLine());

                    if (m >= 0 && m <= 100) {
                        marks[i] = m;
                        break;
                    } else {
                        System.out.println("Enter marks between 0 and 100!");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Enter valid numeric marks!");
                }
            }
        }

        students.add(new Student(name, roll, marks));
        updateRanks();

        System.out.println("Student result added successfully!");
    }

    // Calculate rank
    static void updateRanks() {
        students.sort((a, b) ->
            Integer.compare(b.total, a.total));

        int rank = 0;
        int previousTotal = -1;

        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);

            if (s.total != previousTotal) {
                rank = i + 1;
            }

            s.rank = rank;
            previousTotal = s.total;
        }
    }

    // Display results
    static void displayResults() {
        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        updateRanks();

        System.out.println("\n========== CLASS RESULTS ==========");

        System.out.printf(
            "%-10s %-18s %-8s %-12s %-7s %-7s %-5s%n",
            "Roll No", "Name", "Total",
            "Percentage", "Grade", "CGPA", "Rank"
        );

        for (Student s : students) {
            System.out.printf(
                "%-10s %-18s %-8d %-11.2f%% %-7s %-7.2f %-5d%n",
                s.roll, s.name, s.total,
                s.percentage, s.grade, s.cgpa, s.rank
            );
        }
    }

    // Save all results
    static void saveResults() {
        updateRanks();

        try (PrintWriter out =
            new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Student s : students) {
                out.println(s.roll + "|" +
                    s.name.replace("|", " "));

                for (int m : s.marks) {
                    out.print(m + " ");
                }

                out.println();
            }

            System.out.println("Results saved successfully!");

        } catch (IOException e) {
            System.out.println("File saving error: " + e.getMessage());
        }
    }

    // Load results
    static void loadResults() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No saved file found!");
            return;
        }

        students.clear();

        try (BufferedReader br =
            new BufferedReader(new FileReader(file))) {

            String details;

            while ((details = br.readLine()) != null) {
                String marksLine = br.readLine();

                if (marksLine == null) break;

                String[] info = details.split("\\|", 2);
                String[] values = marksLine.trim().split("\\s+");

                if (info.length != 2 || values.length != 5) {
                    continue;
                }

                int[] marks = new int[5];

                for (int i = 0; i < 5; i++) {
                    marks[i] = Integer.parseInt(values[i]);
                }

                students.add(
                    new Student(info[1], info[0], marks)
                );
            }

            updateRanks();
            System.out.println("Records loaded successfully!");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    // Save individual report card
    static void saveReportCard() {
        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        System.out.print("Enter Roll Number: ");
        String roll = sc.nextLine().trim();

        updateRanks();

        for (Student s : students) {
            if (s.roll.equalsIgnoreCase(roll)) {

                String safeRoll = s.roll.replaceAll(
                    "[^a-zA-Z0-9_-]", "_"
                );

                String fileName = "ReportCard_" + safeRoll + ".txt";

                try (PrintWriter out =
                    new PrintWriter(new FileWriter(fileName))) {

                    out.println("======= STUDENT REPORT CARD =======");
                    out.println("Name: " + s.name);
                    out.println("Roll Number: " + s.roll);

                    for (int i = 0; i < 5; i++) {
                        out.println(subjects[i] + ": " + s.marks[i]);
                    }

                    out.println("Total: " + s.total + "/500");
                    out.printf("Percentage: %.2f%%%n", s.percentage);
                    out.println("Grade: " + s.grade);
                    out.printf("CGPA: %.2f%n", s.cgpa);
                    out.println("Rank: " + s.rank);

                    System.out.println(
                        "Report card saved as " + fileName
                    );

                } catch (IOException e) {
                    System.out.println("Error saving report!");
                }

                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Main menu
    static void showMenu() {
        System.out.println("\n==================================");
        System.out.println(" STUDENT RESULT PROCESSING SYSTEM");
        System.out.println("==================================");
        System.out.println("1. Add Student Result");
        System.out.println("2. Display Class Results");
        System.out.println("3. Save All Results");
        System.out.println("4. Load Saved Results");
        System.out.println("5. Save Individual Report Card");
        System.out.println("6. Exit");
        System.out.print("Enter Your Choice: ");
    }

    public static void main(String[] args) {

        while (true) {
            showMenu();

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    addStudent();
                    break;

                case "2":
                    displayResults();
                    break;

                case "3":
                    saveResults();
                    break;

                case "4":
                    loadResults();
                    break;

                case "5":
                    saveReportCard();
                    break;

                case "6":
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}