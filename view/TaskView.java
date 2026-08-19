package view;

import controller.TaskController;
import java.util.Scanner;

public class TaskView {

    private Scanner sc = new Scanner(System.in);
    private TaskController controller = new TaskController();

    public void start() {

        while (true) {

            System.out.println("\n===== TASKFLOW MENU =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter task title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter task description: ");
                    String desc = sc.nextLine();

                    controller.addTask(title, desc);
                    break;

                case 2:

                    controller.viewTasks();
                    break;

                case 3:

                    System.out.print("Enter task ID to complete: ");
                    int completeId = sc.nextInt();

                    controller.completeTask(completeId);
                    break;

                case 4:

                    System.out.print("Enter task ID to delete: ");
                    int deleteId = sc.nextInt();

                    controller.deleteTask(deleteId);
                    break;

                case 5:

                    System.out.println("Thank you for using TaskFlow!");
                    return;

                default:

                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}