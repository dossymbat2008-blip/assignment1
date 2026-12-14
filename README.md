# Object-Oriented Student Management System

## A. Project Overview

This project is a simple Java program that manages students and a course.
It has three classes:

- **Student** - stores information about one student.
- **Course** - stores a course and an array of students.
- **Main** - the driver program that creates objects, changes their data and prints the results.

The program shows how to use Java basics (variables, conditions, loops, arrays)
together with OOP ideas: classes, objects, constructors, encapsulation,
getters and setters, and composition (a Course has Students).

## B. Class Descriptions

### Student

Private fields: `name`, `id`, `major`, `gpa`, `credits`.

The constructor takes `name`, `id` and `major`. It sets `gpa = 0.0` and `credits = 0`.

Methods:

- Getters and setters for all fields. Setters check the data
  (for example, GPA must be from 0.0 to 4.0).
- `addCredits(int c)` - adds credits to the student.
- `updateGPA(double newGPA)` - sets a new GPA.
- `isHonors()` - returns true if GPA is 3.5 or higher.
- `toString()` - returns the student information as text.

### Course

Private fields: `courseName`, `instructor`, `students[]` (an array of Student objects).

The constructor takes `courseName`, `instructor` and the array size.

Methods:

- `addStudent(Student s, int index)` - puts a student into the array.
  It shows an error message if the index is wrong.
- `courseAverageGPA()` - calculates the average GPA of the students.
- `highestCreditStudent()` - returns the student with the most credits.
- `toString()` - returns a short summary of the course.

**Composition:** the Course class has an array of Student objects inside it.
This means a Course "has" Students.

### Main

The driver program creates five students, changes their GPA and credits,
prints them, creates a course and adds the students to it.
It also has three static methods for array processing:

- `getTopStudent(Student[] arr)` - finds the student with the highest GPA.
- `countHonors(Student[] arr)` - counts honors students.
- `totalCredits(Student[] arr)` - adds up all credits.

## C. How to Compile and Run

```
cd src
javac *.java
java Main
```

## D. Screenshots

Program output:

![Program output](docs/screenshots/output.jpeg )

## E. Reflection

In this assignment I learned how to build a program with several classes.
I practiced private fields, constructors, getters and setters, and I saw why
encapsulation is useful: other classes cannot change the data directly, so
wrong values like GPA 5.0 can be stopped inside the setter. I also learned how
to use an array of objects and how one class can contain another (composition).

The hardest part for me was working with Git and GitHub for the first time.
I had problems with installing Git and logging in to GitHub from IntelliJ,
but I solved them step by step. I also had to be careful with array indexes
and with null values in the array. OOP makes the code cleaner, easier to read
and easier to fix, because every class has its own job.
