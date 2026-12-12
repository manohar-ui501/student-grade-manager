# Student Grade Manager (Console)

A Java console app to practise classes, methods, lists and input validation.

## Features
- `Student` class: name, roll number, marks for 5 subjects
- Input via `Scanner`; marks outside 0-100 are rejected
- Non-numeric input does not crash the program (it re-asks)
- Duplicate roll numbers are rejected
- Total, percentage and grade calculated in separate methods
- Formatted report table, class topper, search by roll number

## Grading
| Percentage | Grade |
|-----------|-------|
| >= 90 | A |
| >= 75 | B |
| >= 60 | C |
| >= 50 | D |
| < 50  | F |

## Compile and run
Requires JDK 8 or newer.

```
javac Student.java StudentGradeManager.java
java StudentGradeManager
```

## Sample output
```
=== Student Grade Manager ===
1. Add student
2. Print report table
3. Show class topper
4. Search by roll number
5. Exit
Choose an option: 1
Name: manu
Roll number: 1
Marks for subject 1 (0-100): 90
Marks for subject 2 (0-100): 85
Marks for subject 3 (0-100): 70
Marks for subject 4 (0-100): 95
Marks for subject 5 (0-100): 65
Student added.

=== Student Grade Manager ===
1. Add student
2. Print report table
3. Show class topper
4. Search by roll number
5. Exit
Choose an option: 1
Name: madhu
Roll number: 2
Marks for subject 1 (0-100): 78
Marks for subject 2 (0-100): 89
Marks for subject 3 (0-100): 90
Marks for subject 4 (0-100): 69
Marks for subject 5 (0-100): 76
Student added.

=== Student Grade Manager ===
1. Add student
2. Print report table
3. Show class topper
4. Search by roll number
5. Exit
Choose an option: 2
+------+----------------------+-------+------------+-------+
| Roll | Name                 | Total | Percentage | Grade |
+------+----------------------+-------+------------+-------+
| 1    | manu                 |   405 |     81.00% | B     |
| 2    | madhu                |   402 |     80.40% | B     |
+------+----------------------+-------+------------+-------+

=== Student Grade Manager ===
1. Add student
2. Print report table
3. Show class topper
4. Search by roll number
5. Exit
Choose an option: 3
Class topper: manu (Roll 1) - 405 marks, 81.00%, Grade B

=== Student Grade Manager ===
1. Add student
2. Print report table
3. Show class topper
4. Search by roll number
5. Exit
Choose an option: 1
Name: bob
Roll number: 1
Roll number 1 already exists. Try another.
Roll number: abc
Invalid input. Please enter a whole number.
Roll number: 3
Marks for subject 1 (0-100): 101
Please enter a number between 0 and 100.
Marks for subject 1 (0-100): 80
Marks for subject 2 (0-100): 70
Marks for subject 3 (0-100): 60
Marks for subject 4 (0-100): 50
Marks for subject 5 (0-100): 40
Student added.

=== Student Grade Manager ===
1. Add student
2. Print report table
3. Show class topper
4. Search by roll number
5. Exit
Choose an option: 2
+------+----------------------+-------+------------+-------+
| Roll | Name                 | Total | Percentage | Grade |
+------+----------------------+-------+------------+-------+
| 1    | manu                 |   405 |     81.00% | B     |
| 2    | madhu                |   402 |     80.40% | B     |
| 3    | bob                  |   300 |     60.00% | C     |
+------+----------------------+-------+------------+-------+

=== Student Grade Manager ===
1. Add student
2. Print report table
3. Show class topper
4. Search by roll number
5. Exit
Choose an option: 4
Enter roll number to search: 1
Found: manu | Total 405 | 81.00% | Grade B

=== Student Grade Manager ===
1. Add student
2. Print report table
3. Show class topper
4. Search by roll number
5. Exit
Choose an option: 5
Goodbye!