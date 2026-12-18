package com.phase2.studentmanagement;

public class Student {
    private final int id;
    private String name;
    private String course;
    private double marks;

    public Student(int id, String name, String course, double marks) {
        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be greater than zero.");
        }
        this.id = id;
        setName(name);
        setCourse(course);
        setMarks(marks);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        if (course == null || course.trim().isEmpty()) {
            throw new IllegalArgumentException("Course cannot be empty.");
        }
        this.course = course.trim();
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
        this.marks = marks;
    }

    public String getGrade() {
        if (marks >= 90) return "A+";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 40) return "D";
        return "F";
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Course: %s | Marks: %.2f | Grade: %s",
                id, name, course, marks, getGrade());
    }

    /** CSV format used by this learning project. */
    public String toCsv() {
        return id + "," + clean(name) + "," + clean(course) + "," + marks;
    }

    private String clean(String value) {
        return value.replace(",", " ").trim();
    }

    public static Student fromCsv(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length != 4) {
            throw new IllegalArgumentException("Invalid student CSV row: " + line);
        }
        return new Student(
                Integer.parseInt(parts[0].trim()),
                parts[1].trim(),
                parts[2].trim(),
                Double.parseDouble(parts[3].trim())
        );
    }
}
