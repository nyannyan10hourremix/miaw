
import java.io.BufferedReader;
import java.io.FileReader;
private static final String FILE_NAME = "task1.rtf";

public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int choice;

    do {
        System.out.println("--- TO-DO LIST ---");
        System.out.println("1. View tasks");
        System.out.println("2. Add task");
        System.out.println("3. Delete task");
        System.out.println("4. Exit");
        System.out.print("Choose: ");

        choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                viewTasks();
                break;
            case 2:
                System.out.print("Enter new task: ");
                String task = scanner.nextLine();
                addTask(task);
                break;
            case 3:
                viewTasks();
                System.out.print("Enter task number to delete: ");
                int index = scanner.nextInt();
                deleteTask(index);
                break;
            case 4:
                System.out.println("End!");
                break;
            default:
                System.out.println("Invalid choice!");
        }

    } while (choice != 4);

    scanner.close();
}

private static void viewTasks() {
    try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
        String line;
        int count = 1;

        System.out.println("--- TASKS ---");

        while ((line = reader.readLine()) != null) {
            System.out.println(count + ". " + line);
            count++;
        }

        if (count == 1) {
            System.out.println("No tasks found.");
        }

    } catch (Throwable e) {
        System.out.println("Error reading file.");
    }
}
private static void addTask(String task) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
        writer.write(task);
        writer.newLine();
        System.out.println("Task added!");

    } catch (IOException e) {
        System.out.println("Error writing to file.");
    }
}

private static void deleteTask(int index) {
    List<String> tasks = new ArrayList<>();


    try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
        String line;

        while ((line = reader.readLine()) != null) {
            tasks.add(line);
        }

    } catch (IOException e) {
        System.out.println("Error reading file.");
        return;
    }

    if (index < 1 || index > tasks.size()) {
        System.out.println("Invalid task number.");
        return;
    }

    tasks.remove(index - 1);

    try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
        for (String task : tasks) {
            writer.write(task);
            writer.newLine();
        }

        System.out.println("Task deleted!");

    } catch (IOException e) {
        System.out.println("Error writing file.");
    }
}
