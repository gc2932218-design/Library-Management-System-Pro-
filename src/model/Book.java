package model;

/**
 * Model class representing a Book entity in the Library.
 */
public class Book {
    private int id;
    private String title;
    private String author;
    private String addedDate; // Format: DD-MM-YYYY
    private boolean isAvailable;

    public Book(int id, String title, String author, String addedDate, boolean isAvailable) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.addedDate = addedDate;
        this.isAvailable = isAvailable;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getAddedDate() { return addedDate; }
    public boolean isAvailable() { return isAvailable; }
}
