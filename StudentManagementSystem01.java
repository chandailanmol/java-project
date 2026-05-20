import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentManagementSystem01 extends JFrame implements ActionListener {

    JLabel titleLabel, idLabel, nameLabel, courseLabel, emailLabel;

    JTextField idField, nameField, courseField, emailField;

    JButton addButton, updateButton, deleteButton, clearButton;

    JTable studentTable;
    DefaultTableModel tableModel;

    public StudentManagementSystem01() {

        setTitle("Student Management System");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ================= TOP PANEL =================

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Student Details"));

        idLabel = new JLabel("Student ID:");
        nameLabel = new JLabel("Student Name:");
        courseLabel = new JLabel("Course:");
        emailLabel = new JLabel("Email:");

        idField = new JTextField();
        nameField = new JTextField();
        courseField = new JTextField();
        emailField = new JTextField();

        inputPanel.add(idLabel);
        inputPanel.add(idField);

        inputPanel.add(nameLabel);
        inputPanel.add(nameField);

        inputPanel.add(courseLabel);
        inputPanel.add(courseField);

        inputPanel.add(emailLabel);
        inputPanel.add(emailField);

        // ================= BUTTON PANEL =================

        JPanel buttonPanel = new JPanel();

        addButton = new JButton("Add");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        clearButton = new JButton("Clear");

        addButton.addActionListener(this);
        updateButton.addActionListener(this);
        deleteButton.addActionListener(this);
        clearButton.addActionListener(this);

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        // ================= TABLE PANEL =================

        String[] columns = {"Student ID", "Name", "Course", "Email"};

        tableModel = new DefaultTableModel(columns, 0);

        studentTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(studentTable);

        // ================= TABLE CLICK EVENT =================

        studentTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {

                int selectedRow = studentTable.getSelectedRow();

                idField.setText(tableModel.getValueAt(selectedRow, 0).toString());
                nameField.setText(tableModel.getValueAt(selectedRow, 1).toString());
                courseField.setText(tableModel.getValueAt(selectedRow, 2).toString());
                emailField.setText(tableModel.getValueAt(selectedRow, 3).toString());
            }
        });

        // ================= ADD PANELS TO FRAME =================

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    // ================= ACTION EVENTS =================

    @Override
    public void actionPerformed(ActionEvent e) {

        String id = idField.getText();
        String name = nameField.getText();
        String course = courseField.getText();
        String email = emailField.getText();

        // ================= VALIDATION =================

        if (e.getSource() != clearButton) {
            if (id.isEmpty() || name.isEmpty() || course.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }
        }

        // ================= ADD =================

        if (e.getSource() == addButton) {

            String[] rowData = {id, name, course, email};
            tableModel.addRow(rowData);

            JOptionPane.showMessageDialog(this, "Student Added Successfully!");

            clearFields();
        }

        // ================= UPDATE =================

        if (e.getSource() == updateButton) {

            int selectedRow = studentTable.getSelectedRow();

            if (selectedRow >= 0) {

                tableModel.setValueAt(id, selectedRow, 0);
                tableModel.setValueAt(name, selectedRow, 1);
                tableModel.setValueAt(course, selectedRow, 2);
                tableModel.setValueAt(email, selectedRow, 3);

                JOptionPane.showMessageDialog(this, "Student Updated Successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row to update.");
            }

            clearFields();
        }

        // ================= DELETE =================

        if (e.getSource() == deleteButton) {

            int selectedRow = studentTable.getSelectedRow();

            if (selectedRow >= 0) {

                tableModel.removeRow(selectedRow);

                JOptionPane.showMessageDialog(this, "Student Deleted Successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row to delete.");
            }

            clearFields();
        }

        // ================= CLEAR =================

        if (e.getSource() == clearButton) {
            clearFields();
        }
    }

    // ================= CLEAR METHOD =================

    public void clearFields() {

        idField.setText("");
        nameField.setText("");
        courseField.setText("");
        emailField.setText("");
    }

    // ================= MAIN METHOD =================

    public static void main(String[] args) {

        new StudentManagementSystem01();
    }
}