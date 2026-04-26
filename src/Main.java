import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TodoList todoList = new TodoList();

        while (true) {
            System.out.println("\n--- TODO LIST ---");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.println("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task: ");
                    String title = scanner.nextLine();
                    todoList.addTask(title);
                    break;

                case 2:
                    todoList.viewTasks();
                    break;

                case 3:
                    System.out.print("Enter task index: ");
                    if (scanner.hasNextInt()) {
                    int completeIndex = scanner.nextInt();
                    todoList.completeTask(completeIndex);
                } else {
                        System.out.println("Please enter a valid number.");
                        scanner.next();
                }
                    break;


                case 4:
                    System.out.print("Enter task index: ");
                    if (scanner.hasNextInt()) {
                        int deleteIndex = scanner.nextInt();
                        todoList.deleteTask(deleteIndex);
                    } else {
                        System.out.println("Please enter a valid number.");
                        scanner.next();
                    }
                    break;

                case 5:
                    System.out.println("Goodbye");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}