# Tutorial 3 – Best Practices and Common Pitfalls

## Best practices
1. **Use meaningful names:** `calculateAverageMarks` is clearer than `calc`.
2. **Keep fields private:** protect object data and validate changes.
3. **Keep methods focused:** one method should perform one clear task.
4. **Separate responsibilities:** model, service, and user interface should not all be mixed together.
5. **Validate at boundaries:** check user input before using it.
6. **Handle expected errors:** catch specific exceptions and show useful messages.
7. **Avoid duplicated logic:** create a method when the same operation is repeated.
8. **Use constants for fixed values:** avoid unexplained “magic numbers”.
9. **Use version control:** commit small, meaningful changes to Git.
10. **Test normal and invalid cases:** successful input is only half the story.

## Common pitfalls and how to avoid them

| Pitfall | Why it is a problem | Better approach |
|---|---|---|
| Comparing strings with `==` | Compares object references, not text content | Use `.equals()` or `.equalsIgnoreCase()` |
| Forgetting `break` in traditional switch | Execution may continue into the next case | Use modern arrow switch or add `break` |
| Not validating marks | Invalid values can enter the system | Validate in the `Student` constructor/setter |
| Catching every error with `Exception` | Hides the real problem | Catch the specific exception expected |
| Repeating code | Fixes must be made in multiple places | Extract a reusable method |
| Using unclear variable names | Makes code hard to understand | Choose descriptive names |
| Forgetting to save data | Changes disappear after exit | Save explicitly and on exit |
| Assuming a file always exists | First run may fail | Check with `Files.exists()` |
| Modifying a collection while iterating carelessly | Can cause unexpected behaviour | Use safe collection operations |
| Putting all code in `main()` | Makes testing and maintenance difficult | Split code into classes and methods |

## Notes about this learning project
- The CSV format is intentionally simple for learning. It replaces commas in names/course values with spaces; it is not a full CSV parser.
- Records are loaded into memory when the program starts and saved to `students.csv`.
- This is a console learning project, not a production student information system. A production system would need a database, authentication, stronger validation, logging, automated tests, and privacy/security controls.
