# Practical Exercise – Sample Solutions

Try the exercises first. These are reference solutions; understand and retype them rather than submitting code you cannot explain.

## Exercise 1 – Grade calculation

```java
public static String grade(double marks) {
    if (marks < 0 || marks > 100) {
        throw new IllegalArgumentException("Marks must be 0 to 100.");
    }
    if (marks >= 80) return "A";
    if (marks >= 60) return "B";
    if (marks >= 40) return "C";
    return "F";
}
```

## Exercise 2 – Search by ID with Optional

```java
public static Optional<Student> findById(List<Student> students, int id) {
    return students.stream()
            .filter(student -> student.getId() == id)
            .findFirst();
}
```

## Exercise 3 – Count passing students

Loop:

```java
int count = 0;
for (Student student : students) {
    if (student.getMarks() >= 40) {
        count++;
    }
}
```

Stream:

```java
long count = students.stream()
        .filter(student -> student.getMarks() >= 40)
        .count();
```

## Exercise 4 – Sort by marks

```java
students.sort(Comparator.comparingDouble(Student::getMarks).reversed());
```

Sort by name:

```java
students.sort(Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER));
```

## Exercise 5 – Validation
The `Student` constructor and setters in this project reject invalid IDs, blank text, and marks outside 0–100 by throwing `IllegalArgumentException`.

## Exercise 6 – Duplicate IDs
The `StudentService.addStudent()` method checks whether the ID already exists and throws `DuplicateStudentException` if it does.

## Exercises 7–11
Use the project methods and tutorials as a guide. These exercises are intentionally open-ended: the goal is to build and explain your own solution, not copy a single fixed answer.
