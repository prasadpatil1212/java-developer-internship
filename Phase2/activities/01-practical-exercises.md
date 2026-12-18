# Practical Exercises

Complete these yourself before checking the solutions.

## Exercise 1 – Grade calculation
Create a method that accepts marks and returns:
- `A` for 80–100
- `B` for 60–79
- `C` for 40–59
- `F` below 40

Test boundary values: 39, 40, 59, 60, 79, 80, 100.

## Exercise 2 – Find a student by ID
Create a method that searches a list and returns the matching student. If no student exists, return an empty `Optional`.

## Exercise 3 – Count passing students
Count students whose marks are 40 or above. Try both a loop and a stream.

## Exercise 4 – Sort students
Sort a list by marks from highest to lowest. Then sort by name alphabetically.

## Exercise 5 – Validation
Try creating students with:
- ID `0`
- blank name
- blank course
- marks `-1`
- marks `101`

Write down the exception/message for each invalid value.

## Exercise 6 – Duplicate IDs
Try adding two students with the same ID. Confirm that the service rejects the second one.

## Exercise 7 – Persistence
1. Add two students.
2. Save records.
3. Close the application.
4. Run it again.
5. Confirm that the records load.

## Exercise 8 – Extend the application
Add a menu option to display only students who passed (marks >= 40).

## Exercise 9 – Small project: Employee Directory
Build a console app with an `Employee` class (ID, name, department, salary) and an `EmployeeService` class. Support add, list, search, and delete.

## Exercise 10 – Small project: Expense Tracker
Build an `Expense` class (ID, description, category, amount) and an `ExpenseTracker` service. Calculate total expenses and show expenses by category.

## Exercise 11 – Reflection
For each class in this project, write:
- What responsibility does it have?
- Which Java concepts does it demonstrate?
- What would you improve if this project became larger?
