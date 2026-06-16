import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class LibraryGUI extends JFrame implements ActionListener {

    private Library library = new Library();

    private JTextField idField;
    private JTextField titleField;
    private JTextField authorField;

    private JButton addBtn;
    private JButton searchBtn;
    private JButton deleteBtn;
    private JButton issueBtn;
    private JButton returnBtn;

    private JTable table;
    private DefaultTableModel model;

    public LibraryGUI() {

        setTitle("Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ===== Form Panel =====
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Book ID:"), gbc);

        gbc.gridx = 1;
        idField = new JTextField(20);
        formPanel.add(idField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Title:"), gbc);

        gbc.gridx = 1;
        titleField = new JTextField(20);
        formPanel.add(titleField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Author:"), gbc);

        gbc.gridx = 1;
        authorField = new JTextField(20);
        formPanel.add(authorField, gbc);

        add(formPanel, BorderLayout.NORTH);

        // ===== Buttons =====
        JPanel buttonPanel = new JPanel(new FlowLayout(
                FlowLayout.CENTER, 8, 5));

        addBtn = new JButton("Add");
        searchBtn = new JButton("Search");
        deleteBtn = new JButton("Delete");
        issueBtn = new JButton("Issue");
        returnBtn = new JButton("Return");

        Dimension btnSize = new Dimension(85, 30);

        addBtn.setPreferredSize(btnSize);
        searchBtn.setPreferredSize(btnSize);
        deleteBtn.setPreferredSize(btnSize);
        issueBtn.setPreferredSize(btnSize);
        returnBtn.setPreferredSize(btnSize);

        buttonPanel.add(addBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(issueBtn);
        buttonPanel.add(returnBtn);

        add(buttonPanel, BorderLayout.CENTER);

        // ===== Table =====
        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Title");
        model.addColumn("Author");
        model.addColumn("Status");

        table = new JTable(model);
        table.setRowHeight(25);
        table.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.SOUTH);

        refreshTable();

        // ===== Events =====
        addBtn.addActionListener(this);
        searchBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        issueBtn.addActionListener(this);
        returnBtn.addActionListener(this);

        setSize(800, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void refreshTable() {

        model.setRowCount(0);

        for (Book b : library.getBooks()) {

            model.addRow(new Object[]{
                    b.getId(),
                    b.getTitle(),
                    b.getAuthor(),
                    b.isIssued() ? "Issued" : "Available"
            });
        }
    }

    private void clearFields() {

        idField.setText("");
        titleField.setText("");
        authorField.setText("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            String id = idField.getText().trim();
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();

            if (e.getSource() == addBtn) {

                if (id.isEmpty() || title.isEmpty() || author.isEmpty()) {
                    throw new Exception("All fields are required.");
                }

                library.addBook(new Book(id, title, author));

                JOptionPane.showMessageDialog(
                        this,
                        "Book Added Successfully");

                refreshTable();
                clearFields();
            }

            else if (e.getSource() == searchBtn) {

                if (id.isEmpty()) {
                    throw new Exception("Enter Book ID.");
                }

                Book b = library.searchBook(id);

                if (b == null) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Book Not Found");

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "ID: " + b.getId()
                                    + "\nTitle: " + b.getTitle()
                                    + "\nAuthor: " + b.getAuthor()
                                    + "\nStatus: "
                                    + (b.isIssued()
                                    ? "Issued"
                                    : "Available"));
                }
            }

            else if (e.getSource() == deleteBtn) {

                if (library.deleteBook(id)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Book Deleted Successfully");

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Book Not Found");
                }

                refreshTable();
            }

            else if (e.getSource() == issueBtn) {

                if (library.issueBook(id)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Book Issued Successfully");

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Cannot Issue Book");
                }

                refreshTable();
            }

            else if (e.getSource() == returnBtn) {

                if (library.returnBook(id)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Book Returned Successfully");

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Cannot Return Book");
                }

                refreshTable();
            }

        }

        catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> new LibraryGUI());
    }
}