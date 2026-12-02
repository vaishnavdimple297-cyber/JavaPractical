
import java.awt.*;
import java.io.*;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentResultSystem extends JFrame {

    static ArrayList<Student> students = new ArrayList<>();

    static final String FILE_NAME = "results.txt";

    static String[] subjects = {
        "Java",
        "Data Structures",
        "Operating Systems",
        "DBMS",
        "Mathematics"
    };

    JTextField nameField, rollField;
    JTextField[] marksFields = new JTextField[5];

    DefaultTableModel model;
    JTable table;

    // Student Class
    static class Student {

        String name, roll;
        int[] marks;
        int total = 0;
        int rank;
        double percentage, cgpa;
        String grade;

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

    // Grade Calculation
    static String calculateGrade(double p) {

        if (p >= 90) return "A+";
        else if (p >= 80) return "A";
        else if (p >= 70) return "B";
        else if (p >= 60) return "C";
        else if (p >= 50) return "D";
        else if (p >= 40) return "E";
        else return "F";
    }

    // GUI Constructor
    StudentResultSystem() {

        setTitle("Student Result Processing System");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(new Color(240, 244, 250));
        main.setBorder(
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        // Heading
        JLabel heading = new JLabel(
            "STUDENT RESULT PROCESSING SYSTEM",
            JLabel.CENTER
        );

        heading.setFont(
            new Font("Arial", Font.BOLD, 26)
        );

        heading.setForeground(new Color(30, 55, 100));

        main.add(heading, BorderLayout.NORTH);

        // Student Input Panel
        JPanel inputPanel = new JPanel(
            new GridLayout(7, 2, 10, 8)
        );

        inputPanel.setBackground(Color.WHITE);

        inputPanel.setBorder(
            BorderFactory.createTitledBorder("Student Details")
        );

        nameField = new JTextField();
        rollField = new JTextField();

        inputPanel.add(new JLabel("Student Name:"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Roll Number:"));
        inputPanel.add(rollField);

        for (int i = 0; i < 5; i++) {

            marksFields[i] = new JTextField();

            inputPanel.add(new JLabel(subjects[i] + ":"));
            inputPanel.add(marksFields[i]);
        }

        // Buttons
        JPanel buttonPanel = new JPanel(
            new GridLayout(2, 3, 10, 10)
        );

        buttonPanel.setBackground(
            new Color(240, 244, 250)
        );

        JButton addButton = new JButton("Add Student");
        JButton displayButton = new JButton("Display Results");
        JButton saveButton = new JButton("Save Results");
        JButton loadButton = new JButton("Load Results");
        JButton reportButton = new JButton("Report Card");
        JButton exitButton = new JButton("Exit");

        JButton[] buttons = {
            addButton,
            displayButton,
            saveButton,
            loadButton,
            reportButton,
            exitButton
        };

        for (JButton b : buttons) {

            b.setFont(new Font("Arial", Font.BOLD, 14));
            b.setBackground(new Color(40, 90, 160));
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);

            buttonPanel.add(b);
        }

        // Results Table
        String[] columns = {
            "Roll No",
            "Name",
            "Total",
            "Percentage",
            "Grade",
            "CGPA",
            "Rank"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.PLAIN, 13));

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Class Results")
        );

        // Top Panel: Input + Buttons
        JPanel topPanel = new JPanel(
            new BorderLayout(10, 10)
        );

        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Center Panel: Top Panel + Results Table
        JPanel centerPanel = new JPanel(
            new BorderLayout(10, 10)
        );

        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        main.add(centerPanel, BorderLayout.CENTER);

        add(main);

        // Button Actions
        addButton.addActionListener(e -> addStudent());

        displayButton.addActionListener(e -> displayResults());

        saveButton.addActionListener(e -> saveResults());

        loadButton.addActionListener(e -> loadResults());

        reportButton.addActionListener(e -> saveReportCard());

        exitButton.addActionListener(e -> {
            dispose();
        });
    }

    // Add Student
    void addStudent() {

        String name = nameField.getText().trim();
        String roll = rollField.getText().trim();

        if (name.isEmpty() || roll.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter student name and roll number!"
            );

            return;
        }

        for (Student s : students) {

            if (s.roll.equalsIgnoreCase(roll)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Roll number already exists!"
                );

                return;
            }
        }

        int[] marks = new int[5];

        try {

            for (int i = 0; i < 5; i++) {

                marks[i] = Integer.parseInt(
                    marksFields[i].getText().trim()
                );

                if (marks[i] < 0 || marks[i] > 100) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Enter marks between 0 and 100!"
                    );

                    return;
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter valid numeric marks!"
            );

            return;
        }

        students.add(new Student(name, roll, marks));

        updateRanks();
        displayResults();

        JOptionPane.showMessageDialog(
            this,
            "Student result added successfully!"
        );

        // Clear Input Fields
        nameField.setText("");
        rollField.setText("");

        for (JTextField f : marksFields) {
            f.setText("");
        }
    }

    // Calculate Rank
    void updateRanks() {

        students.sort(
            (a, b) -> Integer.compare(b.total, a.total)
        );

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

    // Display Results
    void displayResults() {

        updateRanks();

        model.setRowCount(0);

        for (Student s : students) {

            model.addRow(new Object[] {

                s.roll,
                s.name,
                s.total + "/500",
                String.format("%.2f%%", s.percentage),
                s.grade,
                String.format("%.2f", s.cgpa),
                s.rank
            });
        }
    }

    // Save All Results
    void saveResults() {

        updateRanks();

        try (PrintWriter out =
            new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Student s : students) {

                out.println(
                    s.roll + "|" + s.name.replace("|", " ")
                );

                for (int m : s.marks) {
                    out.print(m + " ");
                }

                out.println();
            }

            JOptionPane.showMessageDialog(
                this,
                "Results saved successfully!"
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error saving results!"
            );
        }
    }

    // Load Saved Results
    void loadResults() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {

            JOptionPane.showMessageDialog(
                this,
                "No saved file found!"
            );

            return;
        }

        students.clear();

        try (BufferedReader br =
            new BufferedReader(new FileReader(file))) {

            String details;

            while ((details = br.readLine()) != null) {

                String marksLine = br.readLine();

                if (marksLine == null) {
                    break;
                }

                String[] info = details.split("\\|", 2);

                String[] values =
                    marksLine.trim().split("\\s+");

                if (info.length != 2 || values.length != 5) {
                    continue;
                }

                int[] marks = new int[5];

                for (int i = 0; i < 5; i++) {

                    marks[i] = Integer.parseInt(values[i]);

                    if (marks[i] < 0 || marks[i] > 100) {
                        throw new NumberFormatException();
                    }
                }

                students.add(
                    new Student(info[1], info[0], marks)
                );
            }

            updateRanks();
            displayResults();

            JOptionPane.showMessageDialog(
                this,
                "Records loaded successfully!"
            );

        } catch (IOException | NumberFormatException e) {

            students.clear();
            displayResults();

            JOptionPane.showMessageDialog(
                this,
                "Error loading file!"
            );
        }
    }

    // Save Individual Report Card
    void saveReportCard() {

        if (students.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "No student records found!"
            );

            return;
        }

        String roll = JOptionPane.showInputDialog(
            this,
            "Enter Student Roll Number:"
        );

        if (roll == null || roll.trim().isEmpty()) {
            return;
        }

        updateRanks();

        for (Student s : students) {

            if (s.roll.equalsIgnoreCase(roll.trim())) {

                String safeRoll = s.roll.replaceAll(
                    "[^a-zA-Z0-9_-]", "_"
                );

                String fileName =
                    "ReportCard_" + safeRoll + ".txt";

                try (PrintWriter out =
                    new PrintWriter(new FileWriter(fileName))) {

                    out.println(
                        "======= STUDENT REPORT CARD ======="
                    );

                    out.println("Name: " + s.name);
                    out.println("Roll Number: " + s.roll);

                    for (int i = 0; i < 5; i++) {

                        out.println(
                            subjects[i] + ": " + s.marks[i]
                        );
                    }

                    out.println("Total: " + s.total + "/500");

                    out.printf(
                        "Percentage: %.2f%%%n",
                        s.percentage
                    );

                    out.println("Grade: " + s.grade);

                    out.printf(
                        "CGPA: %.2f%n",
                        s.cgpa
                    );

                    out.println("Rank: " + s.rank);

                    JOptionPane.showMessageDialog(
                        this,
                        "Report card saved as " + fileName
                    );

                } catch (IOException e) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Error saving report card!"
                    );
                }

                return;
            }
        }

        JOptionPane.showMessageDialog(
            this,
            "Student not found!"
        );
    }

    // Main Method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            StudentResultSystem gui =
                new StudentResultSystem();

            gui.setVisible(true);
        });
    }
}
