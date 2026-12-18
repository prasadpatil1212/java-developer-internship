package com.phase2.studentmanagement;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;


public class StudentManagementApp {
    private static final Path DATA_FILE = Path.of("students.csv");
    private final Scanner scanner = new Scanner(System.in);
    private final StudentService service = new StudentService();

    public static void main(String[] args) {
        new StudentManagementApp().run();
    }

    private void run() {
        try {
            int loaded = service.loadFromCsv(DATA_FILE);
            System.out.println("Welcome! Loaded " + loaded + " student record(s).");
        } catch (IOException ex) {
            System.out.println("Could not load saved records: " + ex.getMessage());
        }

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> displayStudents(service.getAllStudents());
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> showStatistics();
                case 7 -> saveRecords();
                case 0 -> {
                    saveRecords();
                    running = false;
                    System.out.println("Thank you. Goodbye!");
                }
                default -> System.out.println("Invalid choice. Please select a menu option.");
            }
        }
        scanner.close();
    }

    private void showMenu() {
        System.out.println("\n========== STUDENT MANAGEMENT SYSTEM ==========");
        System.out.println("1. Add student");
        System.out.println("2. Display all students");
        System.out.println("3. Search student by name");
        System.out.println("4. Update student");
        System.out.println("5. Delete student");
        System.out.println("6. Show class statistics");
        System.out.println("7. Save records");
        System.out.println("0. Save and exit");
    }

    private void addStudent() {
        try {
            int id = readInt("Student ID: ");
            System.out.print("Student name: ");
            String name = scanner.nextLine();
            System.out.print("Course: ");
            String course = scanner.nextLine();
            double marks = readDouble("Marks (0-100): ");

            service.addStudent(new Student(id, name, course, marks));
            System.out.println("Student added successfully.");
        } catch (DuplicateStudentException | IllegalArgumentException ex) {
            System.out.println("Unable to add student: " + ex.getMessage());
        }
    }

    private void searchStudent() {
        System.out.print("Enter name or part of name: ");
        String keyword = scanner.nextLine();
        displayStudents(service.searchByName(keyword));
    }

    private void updateStudent() {
        try {
            int id = readInt("Enter student ID to update: ");
            System.out.print("New name: ");
            String name = scanner.nextLine();
            System.out.print("New course: ");
            String course = scanner.nextLine();
            double marks = readDouble("New marks (0-100): ");

            service.updateStudent(id, name, course, marks);
            System.out.println("Student updated successfully.");
        } catch (StudentNotFoundException | IllegalArgumentException ex) {
            System.out.println("Unable to update student: " + ex.getMessage());
        }
    }

    private void deleteStudent() {
        try {
            int id = readInt("Enter student ID to delete: ");
            service.deleteStudent(id);
            System.out.println("Student deleted successfully.");
        } catch (StudentNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void showStatistics() {
        List<Student> students = service.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No records available for statistics.");
            return;
        }

        System.out.printf("Number of students: %d%n", students.size());
        System.out.printf("Average marks: %.2f%n", service.calculateAverageMarks());
        Optional<Student> topper = service.getTopper();
        topper.ifPresent(student -> System.out.println("Topper: " + student));
        System.out.println("Students sorted by marks:");
        displayStudents(service.getStudentsSortedByMarks());
    }

    private void displayStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No matching student records found.");
            return;
        }
        System.out.println("\n---------------- STUDENT RECORDS ----------------");
        students.forEach(System.out::println);
    }

    private void saveRecords() {
        try {
            service.saveToCsv(DATA_FILE);
            System.out.println("Records saved to " + DATA_FILE.toAbsolutePath());
        } catch (IOException ex) {
            System.out.println("Could not save records: " + ex.getMessage());
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Double.parseDouble(input.trim());
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
