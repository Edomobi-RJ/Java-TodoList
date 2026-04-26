import java.util.ArrayList;

public class TodoList {
    private ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(String title) {
        tasks.add(new Task(title));
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet. ");
            return;
        }

        int index = 0;
        for (Task task : tasks) {
            System.out.println(index++ + ": " + task);
        }
    }

    public void completeTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).markCompleted();
        } else {
            System.out.println("Invalid task index.");
        }
    }

    public void deleteTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
        } else {
            System.out.println("Invalid task index. ");
        }
    }
}
