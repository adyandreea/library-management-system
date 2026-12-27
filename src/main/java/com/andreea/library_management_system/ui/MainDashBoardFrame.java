package com.andreea.library_management_system.ui;

import com.andreea.library_management_system.entity.Book;
import com.andreea.library_management_system.service.BookService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainDashBoardFrame extends JFrame {
    private BookService bookService;
    private JTable itemTable;
    private DefaultTableModel tableModel;
    private JButton borrowButton;
    private JButton addButton;
    private JButton returnButton;
    private JButton deleteButton;

    public MainDashBoardFrame() {
        bookService = new BookService();

        setTitle("Library Dashboard");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        String[] columns = {"ID", "TITLE", "PUBLISH_YEAR", "AVAILABLE", "AUTHOR", "GENRE", "RETURN_DATE"};
        tableModel = new DefaultTableModel(columns, 0);
        itemTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(itemTable);
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        borrowButton = new JButton("Borrow");
        addButton = new JButton("Add");
        returnButton = new JButton("Return");
        deleteButton = new JButton("Delete");
        bottomPanel.add(borrowButton);
        bottomPanel.add(addButton);
        bottomPanel.add(returnButton);
        bottomPanel.add(deleteButton);
        add(bottomPanel, BorderLayout.SOUTH);

        refreshTable();

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                BookDialog dialog = new BookDialog(MainDashBoardFrame.this);
                dialog.setVisible(true);

                if (dialog.isSaved()) {
                    refreshTable();
                }
            }
        });

        borrowButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = itemTable.getSelectedRow();

                if (selectedRow != -1) {
                    int bookId = (int) tableModel.getValueAt(selectedRow, 0);
                    bookService.borrowBook(bookId);
                    JOptionPane.showMessageDialog(null, "The book was borrowed");

                    refreshTable();
                } else {
                    JOptionPane.showMessageDialog(null, "Please select a row");
                }
            }
        });

        returnButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = itemTable.getSelectedRow();

                if (selectedRow != -1) {
                    int bookId = (int) tableModel.getValueAt(selectedRow, 0);
                    bookService.returnBook(bookId);
                    JOptionPane.showMessageDialog(null, "Book was returned");

                    refreshTable();
                } else {
                    JOptionPane.showMessageDialog(null, "Please select a row");
                }
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = itemTable.getSelectedRow();

                if (selectedRow != -1) {
                    int bookId = (int) tableModel.getValueAt(selectedRow, 0);
                    bookService.deleteBook(bookId);
                    JOptionPane.showMessageDialog(null, "Book was deleted");

                    refreshTable();
                } else {
                    JOptionPane.showMessageDialog(null, "Please select a row");
                }
            }
        });
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Book book : bookService.getAllBooks()) {
            tableModel.addRow(new Object[]{
                    book.getId(),
                    book.getTitle(),
                    book.getPublishYear(),
                    book.getAvailable(),
                    book.getAuthor(),
                    book.getGenre(),
                    book.getReturnDate()
            });
        }
    }
}
