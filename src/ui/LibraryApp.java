package ui;

import model.Book;
import service.ILibraryService;
import service.LibraryService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Swing GUI for Online Library Management System with SwingWorker multithreading.
 */
public class LibraryApp extends JFrame {
    private ILibraryService service;
    private JTextField idField, titleField, authorField, dateField;
    private DefaultTableModel tableModel;
    private JLabel statusLabel;

    public LibraryApp() {
        setTitle("Online Library Management System");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        try {
            service = new LibraryService();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Fatal Error", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createTitledBorder("Add New Book"));

        idField = new JTextField();
        titleField = new JTextField();
        authorField = new JTextField();
        dateField = new JTextField("10-12-2026");

        formPanel.add(new JLabel("Book ID (Numeric):")); formPanel.add(idField);
        formPanel.add(new JLabel("Book Title:")); formPanel.add(titleField);
        formPanel.add(new JLabel("Author Name:")); formPanel.add(authorField);
        formPanel.add(new JLabel("Date (DD-MM-YYYY):")); formPanel.add(dateField);

        JButton addButton = new JButton("Add Book");
        JButton refreshButton = new JButton("Refresh Catalog");
        formPanel.add(addButton);
        formPanel.add(refreshButton);

        add(formPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{"ID", "Title", "Author", "Added Date", "Status"}, 0);
        JTable table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        statusLabel = new JLabel("Ready");
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        add(statusLabel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addBookInBackground());
        refreshButton.addActionListener(e -> loadBooksInBackground());

        loadBooksInBackground();
    }

    private void addBookInBackground() {
        statusLabel.setText("Saving book to database...");
        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                service.addBook(idField.getText(), titleField.getText(), authorField.getText(), dateField.getText());
                return null;
            }

            @Override
            protected void done() {
                try {
                    get();
                    JOptionPane.showMessageDialog(LibraryApp.this, "Book added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    idField.setText(""); titleField.setText(""); authorField.setText("");
                    loadBooksInBackground();
                } catch (Exception ex) {
                    Throwable cause = ex.getCause() != null ? ex.getCause() : ex;
                    JOptionPane.showMessageDialog(LibraryApp.this, "Error: " + cause.getMessage(), "Input / DB Error", JOptionPane.ERROR_MESSAGE);
                    statusLabel.setText("Error occurred.");
                }
            }
        }.execute();
    }

    private void loadBooksInBackground() {
        statusLabel.setText("Loading catalog...");
        new SwingWorker<List<Book>, Void>() {
            @Override
            protected List<Book> doInBackground() throws Exception {
                return service.fetchBooks();
            }

            @Override
            protected void done() {
                try {
                    List<Book> books = get();
                    tableModel.setRowCount(0);
                    for (Book b : books) {
                        tableModel.addRow(new Object[]{
                            b.getId(), b.getTitle(), b.getAuthor(), b.getAddedDate(),
                            b.isAvailable() ? "Available" : "Issued"
                        });
                    }
                    statusLabel.setText("Loaded " + books.size() + " books.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(LibraryApp.this, "Failed to load books: " + ex.getMessage(), "DB Error", JOptionPane.ERROR_MESSAGE);
                    statusLabel.setText("Load failed.");
                }
            }
        }.execute();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LibraryApp().setVisible(true));
    }
}
