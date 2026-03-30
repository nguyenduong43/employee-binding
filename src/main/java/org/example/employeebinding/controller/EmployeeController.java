package org.example.employeebinding.controller;

import org.example.employeebinding.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/employee")
public class EmployeeController {
    @GetMapping("/show-form")
    public String showForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "/create";
    }
    @PostMapping("/add-employee")
    public String submit(Employee employee, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("employee", employee);
        return "redirect:/employee/show-add";
    }
    @GetMapping("/show-add")
    public String showAdd() {
        return "/info";
    }

}
