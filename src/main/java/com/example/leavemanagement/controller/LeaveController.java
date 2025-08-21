package com.example.leavemanagement.controller;

import com.example.leavemanagement.entity.LeaveRequest;
import com.example.leavemanagement.service.LeaveService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@Validated
public class LeaveController {

    private final LeaveService service;

    public LeaveController(LeaveService service) {
        this.service = service;
    }

    // Home -> redirect to list
    @GetMapping("/")
    public String home() {
        return "redirect:/list";
    }

    // List all leave requests
    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("leaves", service.findAll());
        return "list";
    }

    // Manager view (same table, separate path if you want)
    @GetMapping("/manage")
    public String manage(Model model) {
        model.addAttribute("leaves", service.findAll());
        return "manage";
    }

    // Show apply form
    @GetMapping("/apply-leave")
    public String showApplyForm(Model model) {
        model.addAttribute("employees", service.findAllEmployees());
        model.addAttribute("leave", new LeaveRequest());
        return "apply-leave";
    }

    // Handle apply submit (no binding to nested employee to avoid FK issues)
    @PostMapping("/apply-leave")
    public String applyLeave(
            @RequestParam("employeeId") Long employeeId,
            @RequestParam("reason") @NotBlank String reason,
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) @NotNull LocalDate startDate,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) @NotNull LocalDate endDate
    ) {
        service.applyLeave(employeeId, reason, startDate, endDate);
        return "redirect:/list";
    }

    // Approve / Deny
    @PostMapping("/approve/{id}")
    public String approve(@PathVariable Long id) {
        service.approve(id);
        return "redirect:/manage";
    }

    @PostMapping("/deny/{id}")
    public String deny(@PathVariable Long id) {
        service.deny(id);
        return "redirect:/manage";
    }
}
