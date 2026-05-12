package sms.ui;

import sms.model.Student;
import sms.service.StudentManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentManagementUI extends JFrame {
    private final StudentManager manager = new StudentManager();

    private JTextField nameField;
    private JTextField ageField;
    private JTextField courseField;
    private JTextField searchIdField;

    private DefaultTableModel tableModel;

    public StudentManagementUI() {
        setTitle("Student Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        initTopPanel();
        initTable();
        initBottomPanel();
    }

    private void initTopPanel() {
        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Student"));

        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Age:"));
        ageField = new JTextField();
        inputPanel.add(ageField);

        inputPanel.add(new JLabel("Course:"));
        courseField = new JTextField();
        inputPanel.add(courseField);

        JButton addButton = new JButton("Add Student");
        addButton.addActionListener(e -> addStudent());
        inputPanel.add(addButton);

        add(inputPanel, BorderLayout.NORTH);
    }

    private void initTable() {
        String[] columns = {"Student ID", "Name", "Age", "Course"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void initBottomPanel() {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        bottomPanel.setBorder(BorderFactory.createTitledBorder("Search / Delete"));

        bottomPanel.add(new JLabel("Student ID:"));
        searchIdField = new JTextField(10);
        bottomPanel.add(searchIdField);

        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(e -> searchStudent());
        bottomPanel.add(searchButton);

        JButton deleteButton = new JButton("Delete");
        deleteButton.addActionListener(e -> deleteStudent());
        bottomPanel.add(deleteButton);

        JButton clearButton = new JButton("Clear Fields");
        clearButton.addActionListener(e -> clearFields());
        bottomPanel.add(clearButton);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void addStudent() {
        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String course = courseField.getText().trim();

        if (name.isEmpty() || ageText.isEmpty() || course.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageText);
            if (age <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a positive number.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Student student = manager.addStudent(name, age, course);
        tableModel.addRow(new Object[]{student.getStudentId(), student.getName(), student.getAge(), student.getCourse()});

        JOptionPane.showMessageDialog(this, "Student added with ID: " + student.getStudentId());
        clearFields();
    }

    private void searchStudent() {
        String id = searchIdField.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Student ID to search.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Student student = manager.findById(id);
        if (student == null) {
            JOptionPane.showMessageDialog(this, "Student not found.", "Search Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "ID: " + student.getStudentId() + "\nName: " + student.getName() + "\nAge: " + student.getAge() + "\nCourse: " + student.getCourse(),
                    "Student Found",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void deleteStudent() {
        String id = searchIdField.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Student ID to delete.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean removed = manager.removeById(id);
        if (!removed) {
            JOptionPane.showMessageDialog(this, "Student not found.", "Delete", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            if (tableModel.getValueAt(i, 0).toString().equalsIgnoreCase(id)) {
                tableModel.removeRow(i);
                break;
            }
        }

        JOptionPane.showMessageDialog(this, "Student deleted successfully.");
    }

    private void clearFields() {
        nameField.setText("");
        ageField.setText("");
        courseField.setText("");
        searchIdField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentManagementUI().setVisible(true));
    }
}
