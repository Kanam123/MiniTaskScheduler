import java.util.*;
import java.io.*;

class Task {
    String title;
    String description;
    String deadline;
    boolean isCompleted;

    Task(String title, String description, String deadline) {
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.isCompleted = false;
    }

    @Override
    public String toString() {
        String status = isCompleted ? "✅ Done" : "❌ Pending";
        return String.format("Title: %s\nDescription: %s\nDeadline: %s\nStatus: %s\n",
                title, description.isEmpty() ? "N/A" : description,
                deadline.isEmpty() ? "N/A" : deadline, status);
    }
}

public class MiniTaskScheduler {
    private static final Scanner sc = new Scanner(System.in);
    private static final ArrayList<Task> tasks = new ArrayList<>();
    private static final String FILE_NAME = "tasks.txt";

    public static void main(String[] args) {
        loadTasksFromFile();
        System.out.println("=====================================");
        System.out.println("   🗓  Welcome to Mini Task Scheduler  ");
        System.out.println("=====================================");

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add a new task");
            System.out.println("2. View all tasks");
            System.out.println("3. Delete a task");
            System.out.println("4. Mark task as completed");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = getIntInput();

            switch (choice) {
                case 1 -> addTask();
                case 2 -> viewTasks();
                case 3 -> deleteTask();
                case 4 -> markTaskAsDone();
                case 5 -> {
                    saveTasksToFile();
                    System.out.println("\n📁 Tasks saved successfully.");
                    System.out.println("👋 Exiting the Task Scheduler. Goodbye!");
                    return;
                }
                default -> System.out.println("❌ Invalid choice. Please try again!");
            }
        }
    }

    private static void addTask() {
        System.out.print("Enter task title: ");
        String title = sc.nextLine();
        System.out.print("Enter description (optional): ");
        String description = sc.nextLine();
        System.out.print("Enter deadline/time (optional): ");
        String deadline = sc.nextLine();

        tasks.add(new Task(title, description, deadline));
        System.out.println("✅ Task added successfully!");
    }

    private static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("📭 No tasks available.");
            return;
        }

        System.out.println("\n📋 Your Tasks:");
        int index = 1;
        for (Task t : tasks) {
            System.out.println("Task #" + index++);
            System.out.println(t);
        }
    }

    private static void deleteTask() {
        viewTasks();
        if (tasks.isEmpty()) return;

        System.out.print("Enter the task number to delete: ");
        int taskNo = getIntInput();
        if (taskNo < 1 || taskNo > tasks.size()) {
            System.out.println("❌ Invalid task number!");
            return;
        }

        System.out.print("Are you sure you want to delete this task? (y/n): ");
        String confirm = sc.nextLine();
        if (confirm.equalsIgnoreCase("y")) {
            tasks.remove(taskNo - 1);
            System.out.println("🗑 Task deleted successfully!");
        } else {
            System.out.println("❎ Deletion cancelled.");
        }
    }

    private static void markTaskAsDone() {
        viewTasks();
        if (tasks.isEmpty()) return;

        System.out.print("Enter the task number to mark as done: ");
        int taskNo = getIntInput();
        if (taskNo < 1 || taskNo > tasks.size()) {
            System.out.println("❌ Invalid task number!");
            return;
        }

        tasks.get(taskNo - 1).isCompleted = true;
        System.out.println("✅ Task marked as completed!");
    }

    private static void saveTasksToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task t : tasks) {
                writer.write(t.title + "|" + t.description + "|" + t.deadline + "|" + t.isCompleted);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("⚠ Error saving tasks: " + e.getMessage());
        }
    }

    private static void loadTasksFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 4) {
                    Task t = new Task(parts[0], parts[1], parts[2]);
                    t.isCompleted = Boolean.parseBoolean(parts[3]);
                    tasks.add(t);
                }
            }
        } catch (IOException e) {
            System.out.println("⚠ Error loading tasks: " + e.getMessage());
        }
    }

    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}
