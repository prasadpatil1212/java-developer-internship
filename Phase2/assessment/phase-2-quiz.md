# Phase 2 – Knowledge Quiz

Attempt these questions without opening the answer key. Write your answers in your own words.

1. What is the difference between a class and an object?
2. What is encapsulation, and how does this project demonstrate it?
3. Why should fields normally be private?
4. What is the purpose of a constructor?
5. What is the difference between an `ArrayList` and an array?
6. What does `try-catch` do?
7. What is the difference between a checked and an unchecked exception?
8. Why might a developer create a custom exception?
9. What is the purpose of `Optional`?
10. What does a stream's `filter()` operation do?
11. What is a lambda expression?
12. Why is it useful to separate a service class from a user interface class?
13. What is file persistence?
14. Why does the application check whether a CSV file exists?
15. Why should a developer test invalid input as well as valid input?

## Answer key

1. A class is a blueprint; an object is an instance created from it.
2. Encapsulation bundles data and behaviour and controls access. `Student` uses private fields and validated setters.
3. To prevent uncontrolled changes and protect valid object state.
4. To initialize a new object.
5. An array has a fixed size; an `ArrayList` can grow or shrink.
6. It handles exceptions so the program can respond to errors.
7. Checked exceptions must be caught or declared; unchecked exceptions are subclasses of `RuntimeException` and are not required to be declared.
8. To represent an application-specific error clearly.
9. To represent a value that may or may not be present without returning `null`.
10. It keeps only elements that satisfy a condition.
11. A concise way to represent a function or implementation of a functional interface.
12. It separates responsibilities and makes code easier to maintain and test.
13. Saving data so it remains available after the program closes.
14. The file may not exist on the first run.
15. To ensure the program behaves safely when users make mistakes or provide unexpected data.
