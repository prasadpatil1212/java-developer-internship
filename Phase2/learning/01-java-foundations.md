# Tutorial 1 – Java Foundations for This Project

## 1. Variables and data types
A variable stores a value. Java is statically typed: the type is declared before the variable is used.

```java
int studentId = 101;
String studentName = "Asha";
double marks = 88.5;
boolean active = true;
```

Use `int` for whole-number IDs, `double` for decimal marks, `String` for text, and `boolean` for true/false values.

## 2. Conditions
Conditions allow a program to make decisions.

```java
if (marks >= 40) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}
```

The project uses conditions in `Student.getGrade()` to assign a grade.

## 3. Loops
A loop repeats instructions. A `while` loop is useful when the number of repetitions is not known in advance.

```java
int count = 1;
while (count <= 3) {
    System.out.println(count);
    count++;
}
```

The application uses a loop to keep showing its menu until the user exits.

## 4. Methods
A method is a named block of code that performs a task. Methods help avoid repeated code.

```java
public double calculatePercentage(double obtained, double total) {
    return (obtained / total) * 100;
}
```

## 5. Classes and objects
A class is a blueprint; an object is an instance of that blueprint.

```java
Student student = new Student(101, "Asha", "Java", 88.5);
```

The `Student` class describes the data and behaviour of one student.

## 6. Encapsulation
Encapsulation keeps fields private and exposes controlled methods. This protects an object's state.

In `Student.java`, fields are `private`. The setters validate values before changing them.

## 7. Collections
An `ArrayList` stores a resizable collection of objects.

```java
List<String> names = new ArrayList<>();
names.add("Asha");
names.add("Rahul");
```

The service stores student objects in a `List<Student>`.

## 8. Exceptions
Exceptions represent errors that interrupt normal program flow. Use `try-catch` when an operation may fail and give a useful message.

```java
try {
    int value = Integer.parseInt("123");
} catch (NumberFormatException ex) {
    System.out.println("Enter a valid whole number.");
}
```

## 9. File handling
File handling lets a program keep data after it closes. This project uses `Files.write` and `Files.readAllLines` to save and load a simple CSV file.

## 10. Streams and lambdas
Streams make collection processing readable. A lambda is a short function expression.

```java
students.stream()
        .filter(student -> student.getMarks() >= 75)
        .forEach(System.out::println);
```

This filters students with marks of at least 75 and prints each match.
