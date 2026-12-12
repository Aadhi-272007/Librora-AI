# Library Management System

## Objective
A menu-driven Java console application for managing books and basic library
operations, built with clean class design, a collection-based catalogue and
robust input validation.
Built for Java Development Internship, Week 1, Task 1.

## Features
- **Add Book:** ID, title and author (duplicate IDs are rejected)
- **View Books:** all books, available books only, or sorted alphabetically by title
- **Search Book:** by ID or by title (case-insensitive, partial match)
- **Issue Book:** records which member holds the book (tracks issued books by user)
- **Return Book**
- **Remove Book:** a book that is still issued cannot be removed
- **Exit**
- Validation for IDs, empty text, member names and menu choices; friendly messages instead of crashes

## Technologies Used
- Java 17+ (uses switch expressions; tested on Java 21)
- `TreeMap` collection for fast lookup by ID with books kept in ID order
- No external libraries

## File Structure
```
library_management_system/
├── src/
│   ├── Main.java              # Menu and user flow
│   ├── Library.java           # Business logic: add, search, issue, return, remove
│   ├── Book.java              # Book details and availability
│   ├── InputHandler.java      # Safe, validated console input
│   └── LibraryException.java  # Custom exception for failed library operations
├── screenshots/               # Add your terminal screenshots here
└── README.md
```

## How to Compile and Run
1. Open a terminal inside the `library_management_system` folder.
2. Compile:
   ```
   javac -d out src/*.java
   ```
   (On Windows Command Prompt use `src\*.java`.)
3. Run:
   ```
   java -cp out Main
   ```

## Sample Input and Output
```
===== Library Management System =====
1. Add Book
2. View Books
3. Search Book
4. Issue Book
5. Return Book
6. Remove Book
7. Exit
Enter your choice: 1
Enter book ID (positive number): 201
Enter book title: Clean Code in Java
Enter author name: Robert C. Martin
Book added successfully.
Enter your choice: 1
Enter book ID (positive number): 201
A book with ID 201 already exists.
Enter your choice: 4
Enter book ID (positive number): 201
Enter member name: Riya R
Book Issued Successfully.
Book ID: 201
Title: Clean Code in Java
Status: Issued
Issued To: Riya R
Enter your choice: 4
Enter book ID (positive number): 201
Enter member name: Aadhi
Issue failed. This book is already issued to Riya R.
Enter your choice: 6
Enter book ID (positive number): 201
Remove failed. This book is currently issued to Riya R. Return it before removing it.
Enter your choice: 5
Enter book ID (positive number): 201
Book Returned Successfully.
Book ID: 201
Title: Clean Code in Java
Status: Available
Enter your choice: 9
Invalid choice. Please enter a number from 1 to 7.
Enter your choice: 7
Thank you for using the Library Management System. Goodbye!
```

## Author
- Name: AADHI
- Program: AI/ML, Rajalakshmi Engineering College
- GitHub: https://github.com/Aadhi-272007/Librora-AI
