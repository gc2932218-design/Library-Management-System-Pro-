# Online Library Management System

A modular Java Swing and SQLite desktop application for managing library books, featuring background database operations (`SwingWorker`) and strict input validation.

## Project Structure
- `src/model/Book.java` - Book entity model
- `src/db/DatabaseHelper.java` - SQLite JDBC connection & CRUD queries
- `src/service/ILibraryService.java` - Service interface (Abstraction)
- `src/service/LibraryService.java` - Thread-safe business logic & validation
- `src/ui/LibraryApp.java` - Responsive Swing GUI using `SwingWorker`

## Requirements
- Java JDK 11 or higher
- SQLite JDBC Driver (`sqlite-jdbc-3.53.4.0.jar`)

## How to Run
1. Compile:
   ```bash
   javac -cp ".;sqlite-jdbc-3.53.4.0.jar" src/model/*.java src/db/*.java src/service/*.java src/ui/*.java -d bin
