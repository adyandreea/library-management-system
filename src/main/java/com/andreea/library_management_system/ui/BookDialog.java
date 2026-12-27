package com.andreea.library_management_system.ui;

import com.andreea.library_management_system.entity.Book;
import com.andreea.library_management_system.service.BookService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BookDialog extends JDialog {
    private BookService bookService;
    private JTextField titleField;
    private JTextField publishYearField;
    private JTextField authorField;
    private JTextField genreField;
    private JButton addButton;
    private JLabel titleErrorLabel;
    private JLabel publishYearErrorLabel;
    private JLabel authorErrorLabel;
    private JLabel genreErrorLabel;
    private boolean saved = false;

    public BookDialog(JFrame dashboard) {
        super(dashboard, "Add book", true);
        bookService = new BookService();

        setTitle("Add book");
        setSize(350, 370);
        setDefaultCloseOperation(HIDE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setBounds(30, 30, 80, 25);
        add(titleLabel);

        titleField = new JTextField();
        titleField.setBounds(120, 30, 170, 25);
        add(titleField);

        titleErrorLabel = createErrorLabel(120, 53, 200);
        add(titleErrorLabel);

        JLabel publishYearLabel = new JLabel("Publish Year:");
        publishYearLabel.setBounds(30, 70, 80, 25);
        add(publishYearLabel);

        publishYearField = new JTextField();
        publishYearField.setBounds(120, 70, 170, 25);
        add(publishYearField);

        publishYearErrorLabel = createErrorLabel(120, 93, 200);
        add(publishYearErrorLabel);

        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setBounds(30, 110, 80, 25);
        add(authorLabel);

        authorField = new JTextField();
        authorField.setBounds(120, 110, 170, 25);
        add(authorField);

        authorErrorLabel = createErrorLabel(120, 133, 200);
        add(authorErrorLabel);

        JLabel genreLabel = new JLabel("Genre:");
        genreLabel.setBounds(30, 150, 80, 25);
        add(genreLabel);

        genreField = new JTextField();
        genreField.setBounds(120, 150, 170, 25);
        add(genreField);

        genreErrorLabel = createErrorLabel(120, 173, 200);
        add(genreErrorLabel);

        addButton = new JButton("Save");
        addButton.setBounds(110, 240, 130, 30);
        add(addButton);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearErrors();
                boolean hasError = false;

                String title = titleField.getText().trim();
                String publishYear = publishYearField.getText().trim();
                String author = authorField.getText().trim();
                String genre = genreField.getText().trim();

                if (title.isEmpty()) {
                    titleErrorLabel.setText("Required");
                    hasError = true;
                }

                int year = 0;
                if (publishYear.isEmpty()) {
                    publishYearErrorLabel.setText("Required");
                    hasError = true;
                } else {
                    try {
                        year = Integer.parseInt(publishYear);
                        int currentYear = java.time.Year.now().getValue();
                        if (year <= 0 || year > currentYear) {
                            publishYearErrorLabel.setText("Must be a valid year");
                            hasError = true;
                        }
                    } catch (NumberFormatException ex) {
                        publishYearErrorLabel.setText("Must be a number");
                        hasError = true;
                    }
                }

                if (author.isEmpty()) {
                    authorErrorLabel.setText("Required");
                    hasError = true;
                }

                if (genre.isEmpty()) {
                    genreErrorLabel.setText("Required");
                    hasError = true;
                }

                if (hasError) {
                    return;
                }

                Book book = new Book();
                book.setTitle(title);
                book.setPublishYear(year);
                book.setAvailable(true);
                book.setAuthor(author);
                book.setGenre(genre);

                bookService.saveBook(book);
                saved = true;

                JOptionPane.showMessageDialog(null, "The Book was added");
                dispose();
            }
        });
    }

    public boolean isSaved() {
        return saved;
    }

    private JLabel createErrorLabel(int x, int y, int width) {
        JLabel label = new JLabel("");
        label.setBounds(x, y, width, 16);
        label.setFont(label.getFont().deriveFont(11f));
        label.setForeground(new Color(180, 30, 30));
        return label;
    }

    private void clearErrors() {
        titleErrorLabel.setText("");
        publishYearErrorLabel.setText("");
        authorErrorLabel.setText("");
        genreErrorLabel.setText("");
    }
}
