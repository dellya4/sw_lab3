package com.example.demo.TaskManager;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TasksControler {

    @GetMapping(value = "/")
    public String toTasksList() {
        return "redirect:/tasks";
    }

    @GetMapping("/tasks")
    public String toTasksPage(Model model) {
        model.addAttribute("tasks", TasksBase.getTasks());
        return "TM/tasks";
    }

    @GetMapping("/addtask")
    public String addTaskForm() {
        return "TM/addtaskTM";
    }

    @PostMapping("/addtask")
    public String addTask(@RequestParam String name,
                          @RequestParam String deadline) {
        Task t = new Task();
        t.setName(name);
        t.setDeadlineDate(deadline);
        TasksBase.addTask(t);
        return "redirect:/tasks";
    }

    @PostMapping("/deletetask")
    public String deleteTask(@RequestParam Long id) {
        TasksBase.removeTask(id);
        return "redirect:/tasks";
    }

    @GetMapping("/changetaskForm/{id}")
    public String changetaskForm(@PathVariable Long id, Model model) {
        Task task = TasksBase.getTask(id);
        model.addAttribute("task", task);
        return "TM/changetaskTM";
    }

    @PostMapping("/changetask")
    public String changetask(@RequestParam Long id,
                             @RequestParam String name,
                             @RequestParam String deadline) {
        Task t = new Task();
        t.setName(name);
        t.setDeadlineDate(deadline);
        TasksBase.updateTask(id, t);
        return "redirect:/tasks";
    }

    @PostMapping("/changestatus")
    public String changeStatus(@RequestParam Long id) {
        TasksBase.changeStatus(id);
        return "redirect:/tasks";
    }
}
