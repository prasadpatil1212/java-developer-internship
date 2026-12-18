# Self-Assessment – Phase 2: Core Concepts and Skills

**Student name:** Prasad Patil  
**Project:** Student Management System – Java Console Application  
**Level:** Beginner-to-intermediate Java learner

> Review these ratings before submitting. They are a suggested self-assessment based on the concepts and project included in this Phase 2 work. Change any rating or example that does not match what you can currently do independently.

## Skill ratings

Rating scale: 1 = I cannot do this yet; 2 = I need significant help; 3 = I can do it with some help; 4 = I can do it independently; 5 = I can explain and apply it confidently.

| Skill | Rating (1–5) | Evidence / example |
|---|---:|---|
| Variables and data types | 4 | I can use `int`, `double`, `String`, and `boolean` to store and work with student information. |
| Conditions and loops | 4 | I can use `if-else`, `switch`, and loops to control the application menu and validate or process input. |
| Methods and parameters | 3 | I can create methods with parameters and return values, such as methods for adding, searching, and updating student records. I still need practice designing methods for larger tasks. |
| Classes, objects, constructors | 3 | I can create classes such as `Student` and `StudentService`, create objects, and use constructors to initialize student details. |
| Encapsulation and validation | 3 | I understand why fields should be private and how getters and setters control access. I use validation to prevent blank names and marks outside the 0–100 range. |
| ArrayList and collections | 3 | I can use a `List`/`ArrayList` to store student objects and add, search, update, and remove records. |
| Exception handling | 3 | I can use `try-catch` to handle invalid input and file errors and display helpful messages instead of allowing common errors to stop the application. |
| Custom exceptions | 2 | I have used custom exceptions such as `DuplicateStudentException` and `StudentNotFoundException`. I need more practice deciding when and how to design custom exceptions. |
| File handling | 3 | I can save student records to a CSV file and load them when the application starts. I want more practice with file formats and handling corrupted data. |
| Streams and lambdas | 2 | I have used streams, filters, method references, and sorting in the project. I need additional practice writing and understanding stream operations without assistance. |
| Debugging and testing | 3 | I can run the application, test normal and invalid inputs, read error messages, and fix straightforward problems. I need more practice with systematic debugging and automated tests. |
| Explaining project architecture | 3 | I can explain that `Student` represents student data, `StudentService` handles student operations, and `StudentManagementApp` manages the menu and user interaction. I am still improving my ability to explain design decisions. |

## Knowledge gaps

- **Topics I understand well:** Java variables and data types, conditions, loops, methods, basic OOP, constructors, and the purpose of encapsulation.
- **Topics I need to revise:** Custom exception design, streams and lambdas, file-handling edge cases, automated testing, and writing cleaner code for larger applications.
- **Errors I encountered:** Invalid number input, duplicate student IDs, invalid marks, missing student IDs, and possible file-loading or file-saving errors.
- **How I solved them:** I used input validation, `try-catch`, custom exceptions, checks before adding or updating records, and file-existence checks. I also tested the application again after making changes.
- **My next learning goal:** Practise Java collections, streams, exception handling, and unit testing. After that, I plan to strengthen my knowledge of JDBC, SQL, and Spring Boot to build database-connected Java applications.

## Short project explanation

I developed a Java console-based Student Management System to manage student records. The application allows the user to add, display, search, update, and delete student details. The `Student` class stores student information and uses encapsulation and validation to protect the data. The `StudentService` class performs operations on the student collection, including searching, sorting, and calculating class statistics. The `StudentManagementApp` class displays the menu and accepts input from the user. I used Java concepts such as classes, objects, constructors, methods, `ArrayList`, loops, conditions, exception handling, streams, and lambdas. I also implemented CSV file handling so student records can be saved and loaded when the application is restarted.

## Personal completion check

Before submitting, I will:
- [ ] Run the application and test its main features.
- [ ] Test invalid input and duplicate student IDs.
- [ ] Save records, close the application, and verify that records load after restarting.
- [ ] Review the quiz and practical exercises.
- [ ] Make sure I can explain each class and the main Java concepts used.
- [ ] Adjust the ratings above if they do not accurately reflect my current skills.
