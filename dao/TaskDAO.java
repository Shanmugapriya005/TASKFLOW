package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Task;

public class TaskDAO {

    // Add task
    public void addTask(Task task) {

        String sql = "INSERT INTO tasks(title, description) VALUES(?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, task.getTitle());
            ps.setString(2, task.getDescription());

            ps.executeUpdate();

            System.out.println("Task added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View tasks
    public void viewTasks() {

        String sql = "SELECT * FROM tasks";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("title") + " | " +
                        rs.getString("description") + " | " +
                        rs.getString("status")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update task status
    public void updateTaskStatus(int id) {

        String sql =
                "UPDATE tasks SET status = 'COMPLETED' WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Task marked as COMPLETED!");
            } else {
                System.out.println("Task not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteTask(int id) {

    String sql = "DELETE FROM tasks WHERE id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Task deleted successfully!");
        } else {
            System.out.println("Task not found.");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}