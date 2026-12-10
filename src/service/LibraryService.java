package service;

import db.DatabaseHelper;
import model.Book;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

/**
 * Service layer for business logic, validation, and synchronization.
 */
public class LibraryService implements ILibraryService {
    private final DatabaseHelper dbHelper;
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public LibraryService() throws SQLException {
        this.dbHelper = new DatabaseHelper();
    }

    @Override
    public synchronized void addBook(String idText, String title, String author, String dateText) throws Exception {
        int id;
        try {
            id = Integer.parseInt(idText.trim());
            if (id <= 0) throw new IllegalArgumentException("Book ID must be a positive number.");
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid Book ID! Please enter a valid numeric ID.");
        }

        if (title == null || title.trim().isEmpty() || author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Title and Author cannot be empty.");
        }

        try {
            LocalDate.parse(dateText.trim(), DATE_FORMAT);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid Date! Use DD-MM-YYYY format (e.g., 10-12-2026).");
        }

        Book book = new Book(id, title.trim(), author.trim(), dateText.trim(), true);
        dbHelper.addBook(book);
    }

    @Override
    public synchronized List<Book> fetchBooks() throws SQLException {
        return dbHelper.getAllBooks();
    }
}
