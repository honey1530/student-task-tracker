package com.tasktracker.controller;

import com.tasktracker.model.Task;
import com.tasktracker.model.User;
import com.tasktracker.service.TaskService;
import com.tasktracker.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;
    private final UserService userService;

    public TaskController(TaskService taskService, UserService userService) {
        this.taskService = taskService;
        this.userService = userService;
    }

    private User currentUser(UserDetails userDetails) {
        return userService.findByUsername(userDetails.getUsername());
    }

    @GetMapping
    public String dashboard(@AuthenticationPrincipal UserDetails userDetails,
                            @RequestParam(value = "filter", defaultValue = "all") String filter,
                            Model model) {
        User user = currentUser(userDetails);

        List<Task> tasks = switch (filter) {
            case "pending"   -> taskService.getPendingTasksForUser(user);
            case "completed" -> taskService.getCompletedTasksForUser(user);
            default          -> taskService.getAllTasksForUser(user);
        };

        long total     = taskService.getAllTasksForUser(user).size();
        long completed = taskService.getCompletedTasksForUser(user).size();
        long pending   = total - completed;

        model.addAttribute("tasks", tasks);
        model.addAttribute("filter", filter);
        model.addAttribute("newTask", new Task());
        model.addAttribute("priorities", Task.Priority.values());
        model.addAttribute("total", total);
        model.addAttribute("completed", completed);
        model.addAttribute("pending", pending);
        model.addAttribute("username", user.getUsername());
        return "dashboard";
    }

    @PostMapping("/add")
    public String addTask(@AuthenticationPrincipal UserDetails userDetails,
                          @Valid @ModelAttribute("newTask") Task task,
                          BindingResult result,
                          RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Please fill in a valid task title.");
            return "redirect:/tasks";
        }
        taskService.createTask(task, currentUser(userDetails));
        redirectAttributes.addFlashAttribute("success", "Task added successfully!");
        return "redirect:/tasks";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@AuthenticationPrincipal UserDetails userDetails,
                           @PathVariable Long id, Model model) {
        Task task = taskService.getTaskById(id, currentUser(userDetails));
        model.addAttribute("task", task);
        model.addAttribute("priorities", Task.Priority.values());
        return "edit-task";
    }

    @PostMapping("/edit/{id}")
    public String updateTask(@AuthenticationPrincipal UserDetails userDetails,
                             @PathVariable Long id,
                             @Valid @ModelAttribute("task") Task task,
                             BindingResult result,
                             RedirectAttributes redirectAttributes,
                             Model model) {
        if (result.hasErrors()) {
            model.addAttribute("priorities", Task.Priority.values());
            return "edit-task";
        }
        taskService.updateTask(id, task, currentUser(userDetails));
        redirectAttributes.addFlashAttribute("success", "Task updated!");
        return "redirect:/tasks";
    }

    @PostMapping("/toggle/{id}")
    public String toggleComplete(@AuthenticationPrincipal UserDetails userDetails,
                                 @PathVariable Long id,
                                 RedirectAttributes redirectAttributes) {
        taskService.toggleComplete(id, currentUser(userDetails));
        redirectAttributes.addFlashAttribute("success", "Task status updated!");
        return "redirect:/tasks";
    }

    @PostMapping("/delete/{id}")
    public String deleteTask(@AuthenticationPrincipal UserDetails userDetails,
                             @PathVariable Long id,
                             RedirectAttributes redirectAttributes) {
        taskService.deleteTask(id, currentUser(userDetails));
        redirectAttributes.addFlashAttribute("success", "Task deleted.");
        return "redirect:/tasks";
    }
}
