package com.example.demo.TaskManager;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

public class TasksBase {
    @Getter
    static List<Task> tasks = new ArrayList<>();
    private static long id = 1L;

    static void addTask(Task task) {
        task.setId(id++);
        task.setCompleted(false);
        tasks.add(task);
    }

    static void removeTask(long id) {
        tasks.removeIf(task -> task.getId() == id);
    }

    static void updateTask(long id, Task task) {
        for (Task task2 : tasks) {
            if (task2.getId() == id) {
                task2.setName(task.getName());
                task2.setDeadlineDate(task.getDeadlineDate());
                task2.setCompleted(task.isCompleted());
            }
        }
    }

    static void changeStatus(long id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setCompleted(!task.isCompleted());
            }
        }
    }

    public static Task getTask(long id) {
        return tasks.stream().filter(t -> t.getId() == id).findFirst().orElse(null);
    }
}
