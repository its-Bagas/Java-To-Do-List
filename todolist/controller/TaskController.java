package controller;

import model.TaskModel;
import view.TaskView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TaskController {
    private TaskModel model;
    private TaskView view;

    public TaskController(TaskModel model, TaskView view) {
        this.model = model;
        this.view = view;
    }

    public void initController() {
        // Inisialisasi tabel pertama kali
        view.updateTable(model.getTasks());

        // Menambahkan listener untuk tombol Add
        view.addAddButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addTask();
            }
        });

        // Menambahkan listener untuk checkbox di tabel
        view.addTableDataListener(new javax.swing.event.TableModelListener() {
            @Override
            public void tableChanged(javax.swing.event.TableModelEvent e) {
                if (e.getType() == javax.swing.event.TableModelEvent.UPDATE && e.getColumn() == 3) {
                    int row = e.getFirstRow();
                    if (row >= 0 && row < view.getTableModel().getRowCount()) {
                        int id = (int) view.getTableModel().getValueAt(row, 0);
                        boolean isCompleted = (Boolean) view.getTableModel().getValueAt(row, 3);
                        model.updateTaskStatus(id, isCompleted);
                    }
                }
            }
        });

        // Menambahkan listener untuk tombol Delete
        view.addDeleteButtonListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteTask();
            }
        });
    }

    private void addTask() {
        String title = view.getTaskTitleInput();
        String description = view.getTaskDescInput();

        if (title == null || title.trim().isEmpty()) {
            view.showErrorMessage("Title cannot be empty!");
            return;
        }

        // Tambah ke Model
        model.addTask(title, description);
        
        // Perbarui View
        view.updateTable(model.getTasks());
        view.clearInputFields();
    }

    private void deleteTask() {
        int selectedId = view.getSelectedTaskId();

        if (selectedId == -1) {
            view.showErrorMessage("Please select a task from the table to delete!");
            return;
        }

        boolean success = model.deleteTask(selectedId);

        if (success) {
            view.updateTable(model.getTasks());
        } else {
            view.showErrorMessage("Task not found or failed to delete.");
        }
    }
}
