package model;

import java.util.ArrayList;
import java.util.List;

public class TaskModel {
    private List<Task> tasks;
    private int nextId;

    public TaskModel() {
        this.tasks = new ArrayList<>();
        this.nextId = 1; // start IDs from 1
    }

    public void addTask(String title, String description) {
        Task newTask = new Task(nextId++, title, description);
        tasks.add(newTask);
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public boolean markTaskAsCompleted(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setCompleted(true);
                return true;
            }
        }
        return false;
    }

    public boolean updateTaskStatus(int id, boolean status) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setCompleted(status);
                return true;
            }
        }
        return false;
    }

    public boolean deleteTask(int id) {
        return tasks.removeIf(task -> task.getId() == id);
    }
}
