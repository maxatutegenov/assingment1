# Assignment 1 — Java Classes, Objects and Encapsulation

## Project domain
Library Management System.

## Package and files
All Java classes are in the `library` package, with one class per file:
- `Book.java` — book details, availability, and static object counter.
- `Member.java` — library member details and borrowing limit.
- `Loan.java` — loan details, late-fine calculation, extension, and return status.
- `Main.java` — client code and demonstrations.

## Requirements checklist
- Three domain classes, excluding `Main`: `Book`, `Member`, and `Loan`.
- At least three private instance attributes in every class.
- Public getters and setters for every instance attribute.
- Validation in setters (for example, non-negative prices, IDs, counts, and day values).
- No-argument and parameterized constructors in every domain class.
- `this` used in constructors and setters.
- At least two meaningful non-static methods in every domain class.
- Methods both calculate/return information and change object state.
- Static field and static method in `Book`.
- Scanner input, object creation, getters/setters, before/after state, method demonstrations,
  an array of three `Book` objects, and a loop in `Main`.
- No inheritance, abstract classes, interfaces, or method overriding.

## How to compile and run
From the project folder, run:

```bash
javac -d out src/library/*.java
java -cp out library.Main
```

The program asks for a member name and a non-negative member ID.

## Business rules used in this example
- A member can borrow a book if their account is active and they currently have fewer than
  three borrowed books.
- A loan period is 14 days. A late fine is calculated only for days beyond 14.
- A returned loan has no outstanding fine in this simplified example.

These are example rules for the chosen library domain, not rules stated by the assignment.
