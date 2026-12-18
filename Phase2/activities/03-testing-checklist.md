# Testing Checklist and Evidence Log

Run each test and mark it only after you have personally verified the result.

| Test | Expected result | Your result |
|---|---|---|
| Start app with no CSV file | App starts and reports zero loaded records | [ ] |
| Add a valid student | Success message appears | [ ] |
| Add same ID twice | Duplicate ID message appears | [ ] |
| Add blank name | Validation message appears | [ ] |
| Add marks below 0 | Validation message appears | [ ] |
| Add marks above 100 | Validation message appears | [ ] |
| Display students | All saved-in-memory records appear | [ ] |
| Search existing name | Matching student appears | [ ] |
| Search unknown name | No matching records message appears | [ ] |
| Update existing student | Updated values appear | [ ] |
| Update unknown ID | Not-found message appears | [ ] |
| Delete existing student | Student is removed | [ ] |
| Delete unknown ID | Not-found message appears | [ ] |
| Show statistics | Count, average, topper, sorted list appear | [ ] |
| Save and restart | Saved records load again | [ ] |

## Evidence screenshots to capture
1. Main menu.
2. Successful add operation.
3. Display and search results.
4. Update operation.
5. Delete operation.
6. Invalid input/duplicate ID handling.
7. Statistics output.
8. `students.csv` file after saving.

## Test log
- Date tested:
- Java/JDK version:
- IDE:
- Tests passed:
- Tests failed:
- What I fixed:
- Remaining issues:
