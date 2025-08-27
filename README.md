# Student Management System Refactoring

## Overview

This project is a refactoring of a student management system that originally used parallel lists to manage student data. The refactored version implements Object-Oriented Programming principles and follows best practices like DRY, KISS, and YAGNI.

## Class Diagram

```
┌─────────────────────────┐       ┌────────────────────────────┐
│   Student               │       │ StudentManagementSystem    │
├─────────────────────────┤       ├────────────────────────────┤
│ - name: String          │       │ - students: List<Student>  │
│ - scores: List<Double>  │       │ - subjects: List<String>   │
│ - subjects: List<String>│       │ - scanner: Scanner         │
├─────────────────────────┤       ├────────────────────────────┤
│ + Student()             │       │ + StudentManagementSystem()│
│ + getName()             │       │ + run()                    │
│ + updateScore()         │       │ - initializeDefaultData()  │
│ + getScore()            │       │ - displayMenu()            │
│ + getSubjects()         │       │ - addNewStudent()          │
│ + calculateAverage()    │       │ - listStudents()           │
│ + addSubject()          │       │ - addSubject()             │
│ + toString()            │       │ - editScores()             │
└─────────────────────────┘       │ - viewStudent()            │
                                  │ - getStudentIndex()        │
                                  │ - getIntInput()            │
                                  │ - getDoubleInput()         │
                                  └────────────────────────────┘
```

## Key Changes and Improvements

### 1. Object-Oriented Design
- **Student Class**: Created a dedicated class to encapsulate student data and behavior
- **Separation of Concerns**: Separated data storage (Student class) from application logic (StudentManagementSystem class)

### 2. Elimination of Parallel Lists
- Replaced the parallel lists structure (`students`, `scores`, `subjects`) with a single list of `Student` objects
- Each Student object maintains its own scores and subjects

### 3. DRY (Don't Repeat Yourself) Principle
- Centralized input validation in reusable methods (`getIntInput`, `getDoubleInput`)
- Eliminated code duplication in score management and student display

### 4. KISS (Keep It Simple, Stupid) Principle
- Simplified complex nested loops from the original implementation
- Used clear, descriptive method names that explain their purpose
- Reduced cognitive load by breaking down complex operations into smaller methods

### 5. YAGNI (You Aren't Gonna Need It) Principle
- Only implemented functionality that was explicitly needed
- Avoided over-engineering with unnecessary abstractions

### 6. Error Handling and Validation
- Added proper input validation for all user inputs
- Implemented bounds checking for student index selection
- Added graceful handling of edge cases (empty lists, invalid inputs)

### 7. Maintainability Improvements
- Clear separation between initialization, business logic, and UI
- Easy to extend with new functionality
- Self-documenting code with meaningful method and variable names

## Functional Changes

The refactored system maintains all original functionality while improving the architecture:

1. **New Student**: Add a new student with default scores
2. **List Students**: Display all students with their scores
3. **Add Subject**: Add a new subject to all students
4. **Edit Scores**: Modify scores for a specific student
5. **View Student**: Display details and average for a specific student
6. **Exit**: Terminate the application

## How to Run

1. Compile the Java code:
   ```
   javac -d out src/StudentManagementSystem.java
   ```

2. Run the application:
   ```
   java -cp out StudentManagementSystem
   ```

3. Follow the menu prompts to interact with the system.

## Benefits of the Refactoring

1. **Improved Maintainability**: Changes to student representation only affect the Student class
2. **Enhanced Readability**: Clear structure and meaningful method names
3. **Reduced Bug Potential**: Elimination of parallel list indexing errors
4. **Easier Extensibility**: New features can be added with minimal changes to existing code
5. **Better Data Integrity**: Encapsulation prevents invalid state changes

The refactored code provides a solid foundation for future enhancements while maintaining backward compatibility with all existing functionality.