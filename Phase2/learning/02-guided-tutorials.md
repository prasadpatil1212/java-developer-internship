# Tutorial 2 – Guided Tutorials: Simple to More Complex

Work through the tutorials in order. Type the examples yourself, run them, and change the values.

## Tutorial A – Create an object
1. Open Eclipse and create a Java project.
2. Create a class named `Book`.
3. Add `private String title;` and `private String author;`.
4. Add a constructor to set both values.
5. Add getters and a `toString()` method.
6. Create a `Book` object in `main` and print it.

**Why?** A class groups related data and behaviour. A constructor ensures an object starts with useful values.

## Tutorial B – Validate input with encapsulation
1. Add a private `double price` field.
2. Create `setPrice(double price)`.
3. Reject a negative price using `IllegalArgumentException`.
4. Test with both `100.0` and `-5.0`.

**Why?** Public fields allow any code to place invalid values into an object. A setter centralizes validation.

## Tutorial C – Store many objects
1. Create `ArrayList<Book> books`.
2. Add three books.
3. Use an enhanced `for` loop to print them.
4. Search by title using a loop.

**Why?** Collections are designed to manage groups of objects. An `ArrayList` grows as items are added.

## Tutorial D – Separate responsibilities
1. Keep the `Book` class focused on one book.
2. Create `BookService` to add and search books.
3. Keep menu input/output in `BookApp`.
4. Make the service responsible for checking duplicate IDs.

**Why?** Separating the model, service, and user interface makes code easier to test and maintain.

## Tutorial E – Handle errors clearly
1. Try parsing `"abc"` as an integer.
2. Catch `NumberFormatException`.
3. Print a helpful message.
4. Create a custom checked exception called `BookNotFoundException`.
5. Throw it when a requested book does not exist.

**Why?** Error handling prevents expected user mistakes from crashing the whole application.

## Tutorial F – Save and load records
1. Create a text file named `books.csv`.
2. Write a header row.
3. Write each book as one comma-separated row.
4. Read the rows when the application starts.
5. Skip the header and validate each row before creating an object.

**Why?** In-memory collections are lost when a program closes. File persistence lets the data survive a restart.

## Tutorial G – Process collections with streams
Given a list of students, try:

```java
students.stream()
        .filter(s -> s.getMarks() >= 75)
        .sorted((a, b) -> Double.compare(b.getMarks(), a.getMarks()))
        .forEach(System.out::println);
```

**Why?** Streams express a data-processing pipeline: filter, sort, then act on each result.

## Apply the tutorials
The Student Management System combines these ideas. Trace one operation at a time:
- Add: `StudentManagementApp.addStudent()` → `Student` constructor → `StudentService.addStudent()`.
- Search: `StudentManagementApp.searchStudent()` → `StudentService.searchByName()`.
- Save: `StudentManagementApp.saveRecords()` → `StudentService.saveToCsv()`.
