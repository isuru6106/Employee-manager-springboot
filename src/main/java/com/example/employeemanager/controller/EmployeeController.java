package com.example.employeemanager.controller;

import com.example.employeemanager.model.Employee;
import com.example.employeemanager.repository.EmployeeRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.Objects;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeRepository repository;

    public EmployeeController(EmployeeRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("employees", repository.findAll());
        return "employees";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute Employee employee,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirect) {

        if (repository.findAll().stream().anyMatch(e ->
            e.getEmail().equalsIgnoreCase(employee.getEmail()))) {
            result.rejectValue("email", "duplicate", "Email already exists");
        }

        if (result.hasErrors()) {
            model.addAttribute("employees", repository.findAll());
            return "employees";
        }

        employee.setId(null);
        repository.save(employee);
        redirect.addFlashAttribute("message", "Employee added successfully.");
        return "redirect:/employees";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("employee", repository.findById(id).orElseThrow());
        return "edit-employee";
    }

    @PostMapping("/{id}/update")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute Employee employee,
                         BindingResult result,
                         RedirectAttributes redirect) {

        employee.setId(id);

        if (repository.findAll().stream().anyMatch(e ->
            !Objects.equals(e.getId(), id) &&
            e.getEmail().equalsIgnoreCase(employee.getEmail()))) {
            result.rejectValue("email", "duplicate", "Email already exists");
        }

        if (result.hasErrors()) {
            return "edit-employee";
        }

        repository.findById(id).orElseThrow();
        repository.save(employee);
        redirect.addFlashAttribute("message", "Employee updated successfully.");
        return "redirect:/employees";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id,
                         RedirectAttributes redirect) {
        repository.deleteById(id);
        redirect.addFlashAttribute("message", "Employee deleted successfully.");
        return "redirect:/employees";
    }
}
