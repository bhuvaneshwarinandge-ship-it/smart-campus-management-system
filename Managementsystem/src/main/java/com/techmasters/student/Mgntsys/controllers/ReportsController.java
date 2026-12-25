package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.dtos.ReportSummary;
import com.techmasters.student.Mgntsys.services.ReportsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reports")
public class ReportsController {

    private final ReportsService reportsService;

    public ReportsController(ReportsService reportsService) {
        this.reportsService = reportsService;
    }

    @GetMapping("/summary")
    public ReportSummary getSummary() {
        return reportsService.getSystemSummary();
    }
}
