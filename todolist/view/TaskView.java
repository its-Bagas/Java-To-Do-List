package view;

import model.Task;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class TaskView {
    private JFrame frame;
    private JTextField titleField;
    private JTextField descField;
    private JButton addButton;
    private JButton deleteButton;
    private JTable taskTable;
    private DefaultTableModel tableModel;

    public TaskView() {
        // Inisialisasi Frame
        frame = new JFrame("Simple ToDo List");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLayout(new BorderLayout());

        // Panel Input
        JPanel inputPanel = new JPanel(new BorderLayout(0, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel fieldsPanel = new JPanel(new BorderLayout(5, 5));

        JPanel labelsPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        labelsPanel.add(new JLabel("Task Title:"));
        labelsPanel.add(new JLabel("Description:"));

        JPanel textPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        titleField = new JTextField();
        descField = new JTextField();
        textPanel.add(titleField);
        textPanel.add(descField);

        fieldsPanel.add(labelsPanel, BorderLayout.WEST);
        fieldsPanel.add(textPanel, BorderLayout.CENTER);

        inputPanel.add(fieldsPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        addButton = new JButton("Add Task");
        deleteButton = new JButton("Delete Selected Task");
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        
        inputPanel.add(buttonPanel, BorderLayout.SOUTH);

        frame.add(inputPanel, BorderLayout.NORTH);

        // Tabel Data
        String[] columns = { "ID", "Title", "Description", "Status" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 3) return Boolean.class;
                return super.getColumnClass(columnIndex);
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3; // Hanya kolom status yang bisa diedit
            }
        };
        taskTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(taskTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        frame.add(scrollPane, BorderLayout.CENTER);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public String getTaskTitleInput() {
        return titleField.getText();
    }

    public String getTaskDescInput() {
        return descField.getText();
    }

    public int getSelectedTaskId() {
        int selectedRow = taskTable.getSelectedRow();
        if (selectedRow >= 0) {
            return (int) tableModel.getValueAt(selectedRow, 0);
        }
        return -1;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public void updateTable(List<Task> tasks) {
        // Hapus data lama
        tableModel.setRowCount(0);

        // Masukkan data baru
        for (Task task : tasks) {
            Object[] row = {
                    task.getId(),
                    task.getTitle(),
                    task.getDescription(),
                    task.isCompleted()
            };
            tableModel.addRow(row);
        }
    }

    public void clearInputFields() {
        titleField.setText("");
        descField.setText("");
        titleField.requestFocus();
    }

    public void addAddButtonListener(ActionListener listener) {
        addButton.addActionListener(listener);
    }

    public void addDeleteButtonListener(ActionListener listener) {
        deleteButton.addActionListener(listener);
    }

    public void addTableDataListener(javax.swing.event.TableModelListener listener) {
        tableModel.addTableModelListener(listener);
    }

    public void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(frame, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
