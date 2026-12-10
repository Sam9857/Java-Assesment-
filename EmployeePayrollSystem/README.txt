EMPLOYEE PAYROLL SYSTEM - JAVA MINI PROJECT
============================================

Project: Project 3 - Employee Payroll System
Level: Beginner-friendly Java console application

FILES AND GROUP RESPONSIBILITIES
--------------------------------
Student 1:
  Payable.java
  Employee.java
  Creates the Payable interface and common abstract Employee class.

Student 2:
  FullTimeEmployee.java
  PartTimeEmployee.java
  Contractor.java
  Manager.java
  Creates employee types and their salary formulas.

Student 3:
  PayrollSystem.java
  Stores employees, sorts them by net pay, and calculates department totals.

Student 4:
  Main.java
  Starts the program, adds sample employees, displays the menu, and handles input.

HOW TO RUN
----------
1. Install a JDK (Java Development Kit).
2. Open this folder in VS Code or a terminal.
3. Open a terminal in this folder.
4. Compile all Java files:

      javac *.java

5. Run the program:

      java Main

IMPORTANT
---------
- Run Main.java. Do not run the other files individually.
- All eight .java files must be in the same folder.
- This version uses sample employee records for a simple demonstration.
- Gross pay formulas:
    Full-time  = monthly salary
    Part-time  = hourly rate x hours worked
    Contractor = project fee
    Manager    = basic salary + bonus
- Net pay in this educational example is gross pay minus a flat 10% deduction.
  This is only a simple demonstration, not an actual statutory payroll tax rule.
- Employee IDs must be unique.
- Negative salary values and invalid employee details are rejected.

OOP CONCEPTS USED
-----------------
1. Class and Object
2. Encapsulation (private fields and getters)
3. Inheritance (employee subclasses extend Employee)
4. Abstraction (abstract Employee class)
5. Interface (Payable)
6. Polymorphism and method overriding (calculatePay)
7. ArrayList and HashMap
8. Exception handling
9. Sorting using Comparator

SAMPLE MENU
-----------
===== EMPLOYEE PAYROLL SYSTEM =====
1. Display Payroll Report
2. Exit

UML RELATIONSHIPS
-----------------
Payable <|.. Employee
Employee <|-- FullTimeEmployee
Employee <|-- PartTimeEmployee
Employee <|-- Contractor
Employee <|-- Manager
PayrollSystem contains a list of Employee objects
Main uses PayrollSystem
