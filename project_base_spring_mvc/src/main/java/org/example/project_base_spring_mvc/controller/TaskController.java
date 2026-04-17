package org.example.project_base_spring_mvc.controller;

import org.example.project_base_spring_mvc.model.dto.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.text.ParseException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")
public class TaskController {
    List<TaskItem> tasksList;

    public List<TaskItem> getTaskList() {
        tasksList = new ArrayList<>();

        try {
            tasksList.add(new TaskItem("L01", "sua backend", LocalDate.parse("11/4/2025"), "medium"));
            tasksList.add(new TaskItem("L02", "sua html", LocalDate.parse("13/6/2025"), "high"));
            tasksList.add(new TaskItem("L03", "hoan thien project", LocalDate.parse("23/6/2025"), "mlow"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tasksList;
    }

    @GetMapping("/tasks")
    public String getAllTasks(Model model) {
        model.addAttribute("taskList", tasksList);
        return "task-list";
    }
}