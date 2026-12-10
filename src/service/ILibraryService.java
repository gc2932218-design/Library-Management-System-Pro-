package service;

import model.Book;
import java.sql.SQLException;
import java.util.List;

public interface ILibraryService {
    void addBook(String idText, String title, String author, String dateText) throws Exception;
    List<Book> fetchBooks() throws SQLException;
}
