package db;

import model.Book;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles SQLite database connectivity and CRUD operations.
 */
public class DatabaseHelper {
    private static final String DB_URL = "jdbc:sqlite:library.db";

    public DatabaseHelper() throws SQLException {
        initDatabase();
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    private void initDatabase() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS books (" +
                     "id INTEGER PRIMARY KEY, " +
                     "title TEXT NOT NULL, " +
                     "author TEXT NOT NULL, " +
                     "added_date TEXT NOT NULL, " +
                     "available INTEGER DEFAULT 1)";
        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    public void addBook(Book book) throws SQLException {
        String sql = "INSERT INTO books(id, title, author, added_date, available) VALUES(?, ?, ?, ?, ?)";
        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, book.getId());
            pstmt.setString(2, book.getTitle());
            pstmt.setString(3, book.getAuthor());
            pstmt.setString(4, book.getAddedDate());
            pstmt.setInt(5, book.isAvailable() ? 1 : 0);
            pstmt.executeUpdate();
        }
    }

    public List<Book> getAllBooks() throws SQLException {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books";
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                books.add(new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("added_date"),
                    rs.getInt("available") == 1
                ));
            }
        }
        return books;
    }
}
