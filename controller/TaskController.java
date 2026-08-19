package controller;

import dao.TaskDAO;
import model.Task;

public class TaskController {

    private TaskDAO dao = new TaskDAO();

    public void addTask(String title, String description) {

        Task task = new Task(title, description);

        dao.addTask(task);
    }

    public void viewTasks() {

        dao.viewTasks();
    }

    public void completeTask(int id) {

        dao.updateTaskStatus(id);
    }

    public void deleteTask(int id) {

        dao.deleteTask(id);
    }
}