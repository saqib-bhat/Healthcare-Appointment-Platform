package com.healthcare.controller;

import com.healthcare.dto.DashboardDTO;
import com.healthcare.service.AdminService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(
            AdminService adminService) {

        this.adminService = adminService;
    }

    @GetMapping("/dashboard")
    public DashboardDTO getDashboard() {

        return adminService
                .getDashboardStatistics();
    }
}