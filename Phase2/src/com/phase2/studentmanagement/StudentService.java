package com.phase2.studentmanagement;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class StudentService {
    private final List<Student> students = new ArrayList<>();

    public void addStudent(Student student) throws DuplicateStudentException {
        if (findStudent(student.getId()).isPresent()) {
            throw new DuplicateStudentException(
                    "A student with ID " + student.getId() + " already exists.");
        }
        students.add(student);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Optional<Student> findStudent(int id) {
        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst();
    }

    public boolean updateStudent(int id, String name, String course, double marks)
            throws StudentNotFoundException {
        Student student = findStudent(id)
                .orElseThrow(() -> new StudentNotFoundException("Student ID " + id + " was not found."));
        student.setName(name);
        student.setCourse(course);
        student.setMarks(marks);
        return true;
    }

    public void deleteStudent(int id) throws StudentNotFoundException {
        Student student = findStudent(id)
                .orElseThrow(() -> new StudentNotFoundException("Student ID " + id + " was not found."));
        students.remove(student);
    }

    public List<Student> searchByName(String keyword) {
        String searchText = keyword.toLowerCase().trim();
        return students.stream()
                .filter(student -> student.getName().toLowerCase().contains(searchText))
                .collect(Collectors.toList());
    }

    public List<Student> getStudentsSortedByMarks() {
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getMarks).reversed())
                .collect(Collectors.toList());
    }

    public double calculateAverageMarks() {
        return students.stream()
                .mapToDouble(Student::getMarks)
                .average()
                .orElse(0.0);
    }

    public Optional<Student> getTopper() {
        return students.stream()
                .max(Comparator.comparingDouble(Student::getMarks));
    }

    public void saveToCsv(Path file) throws IOException {
        List<String> rows = new ArrayList<>();
        rows.add("id,name,course,marks");
        for (Student student : students) {
            rows.add(student.toCsv());
        }
        Files.write(file, rows);
    }

    public int loadFromCsv(Path file) throws IOException {
        if (!Files.exists(file)) {
            return 0;
        }

        List<String> rows = Files.readAllLines(file);
        int loaded = 0;

        for (int i = 1; i < rows.size(); i++) { // Skip the header row.
            String row = rows.get(i).trim();
            if (row.isEmpty()) {
                continue;
            }
            try {
                Student student = Student.fromCsv(row);
                if (findStudent(student.getId()).isEmpty()) {
                    students.add(student);
                    loaded++;
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Skipped invalid CSV row " + (i + 1) + ": " + ex.getMessage());
            }
        }
        return loaded;
    }
}
