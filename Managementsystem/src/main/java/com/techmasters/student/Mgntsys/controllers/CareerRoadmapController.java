package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.CareerRoadmap;
import com.techmasters.student.Mgntsys.services.CareerRoadmapService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/career-roadmap")
@CrossOrigin("*")
public class CareerRoadmapController {

    private final CareerRoadmapService careerService;

    public CareerRoadmapController(CareerRoadmapService careerService) {
        this.careerService = careerService;
    }

    // Generate career roadmap based on student skills
    @PostMapping("/generate/{studentId}")
    public CareerRoadmap generateRoadmap(@PathVariable Long studentId) {
        return careerService.generateCareerPlan(studentId);
    }

    @GetMapping("/student/{studentId}")
    public List<CareerRoadmap> getByStudent(@PathVariable Long studentId) {
        return careerService.getByStudent(studentId);
    }

    @GetMapping("/all")
    public List<CareerRoadmap> getAll() {
        return careerService.getAll();
    }
}
