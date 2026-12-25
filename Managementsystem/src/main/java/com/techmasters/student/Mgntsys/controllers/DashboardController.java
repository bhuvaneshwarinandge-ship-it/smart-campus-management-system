package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.dtos.DashboardResponse;
import com.techmasters.student.Mgntsys.services.DashboardService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    @GetMapping("/stats")
    public DashboardResponse getStats() {
        return service.getStats();
    }
}
