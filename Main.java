
import java.util.*;
import java.io.*;

public class Main {

    static ArrayList<Task> tasks = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static final String FILE_NAME = "tasks.txt";

    // Load saved tasks
    public static void loadTasks() {
        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return;
            }

            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] data = line.split("\\|", 3);

                int id = Integer.parseInt(data[0]);
                String description = data[1];
                boolean completed = Boolean.parseBoolean(data[2]);

                tasks.add(new Task(id, description, completed));
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Error loading tasks.");
        }
    }

    // Save tasks
    public static void saveTasks() {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);

            for (Task task : tasks) {
                writer.write(
                    task.getId() + "|" +
                    task.getDescription() + "|" +
                    task.isCompleted() + "\n"
                );
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving tasks.");
        }
    }

    // Add a task
    public static void addTask() {
        System.out.print("Enter task description: ");
        String description = sc.nextLine().trim();

        if (description.isEmpty() || description.contains("|")) {
            System.out.println("Please enter a valid task.");
            return;
        }

        int id = 1;

        for (Task task : tasks) {
            if (task.getId() >= id) {
                id = task.getId() + 1;
            }
        }

        tasks.add(new Task(id, description, false));

        saveTasks();

        System.out.println("Task added successfully!");
    }

    // View all tasks
    public static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        System.out.println("\n------ YOUR TASKS ------");

        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    // Complete a task
    public static void completeTask() {
        viewTasks();

        if (tasks.isEmpty()) {
            return;
        }

        System.out.print("Enter task ID: ");
        int id = readNumber();

        for (Task task : tasks) {
            if (task.getId() == id) {

                if (task.isCompleted()) {
                    System.out.println("Task is already completed.");
                } else {
                    task.markCompleted();
                    saveTasks();
                    System.out.println("Task completed successfully!");
                }

                return;
            }
        }

        System.out.println("Task not found.");
    }

    // Delete a task
    public static void deleteTask() {
        viewTasks();

        if (tasks.isEmpty()) {
            return;
        }

        System.out.print("Enter task ID to delete: ");
        int id = readNumber();

        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == id) {

                tasks.remove(i);
                saveTasks();

                System.out.println("Task deleted successfully!");
                return;
            }
        }

        System.out.println("Task not found.");
    }

    // Read valid number
    public static int readNumber() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            sc.nextLine();
        }

        int number = sc.nextInt();
        sc.nextLine();

        return number;
    }

    // Main method
    public static void main(String[] args) {

        loadTasks();

        int choice;

        do {
            System.out.println("\n==========================");
            System.out.println("     TO-DO LIST MANAGER");
            System.out.println("==========================");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            choice = readNumber();

            switch (choice) {

                case 1:
                    addTask();
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    completeTask();
                    break;

                case 4:
                    deleteTask();
                    break;

                case 5:
                    saveTasks();
                    System.out.println("Thank you for using To-Do List!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
