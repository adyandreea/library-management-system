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

        JLabel publishYearLabel = new JLabel("Publish Year:");
        publishYearLabel.setBounds(30, 70, 80, 25);
        add(publishYearLabel);

        publishYearField = new JTextField();
        publishYearField.setBounds(120, 70, 170, 25);
        add(publishYearField);

        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setBounds(30, 110, 80, 25);
        add(authorLabel);

        authorField = new JTextField();
        authorField.setBounds(120, 110, 170, 25);
        add(authorField);

        JLabel genreLabel = new JLabel("Genre:");
        genreLabel.setBounds(30, 150, 80, 25);
        add(genreLabel);

        genreField = new JTextField();
        genreField.setBounds(120, 150, 170, 25);
        add(genreField);

        addButton = new JButton("Save");
        addButton.setBounds(110, 240, 130, 30);
        add(addButton);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Book book = new Book();
                book.setTitle(titleField.getText());

                String publishYear = publishYearField.getText();
                int year = Integer.parseInt(publishYear);
                book.setPublishYear(year);

                book.setAvailable(true);

                book.setAuthor(authorField.getText());
                book.setGenre(genreField.getText());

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
}
