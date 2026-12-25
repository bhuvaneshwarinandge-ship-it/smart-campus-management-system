package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.Faculty;
import com.techmasters.student.Mgntsys.services.FacultyService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/faculty")
@CrossOrigin("*")
public class FacultyController {

    private final FacultyService facultyService;

    public FacultyController(FacultyService facultyService) {
        this.facultyService = facultyService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY')")
    @PostMapping("/create")
    public Faculty createFaculty(@RequestBody Faculty faculty) {
        return facultyService.createFaculty(faculty);
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY')")
    @GetMapping("/{id}")
    public Faculty getFaculty(@PathVariable Long id) {
        return facultyService.getFacultyById(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY','STUDENT')")
    @GetMapping("/all") //faculty/all
    public List<Faculty> getAllFaculty() {
        return facultyService.getAllFaculty();
    }

    // ✅ NEW ENDPOINT: Publicly accessible faculty list for dropdowns
    @GetMapping("/public/all")
    public List<Faculty> getFacultyForDropdown() {
        return facultyService.getAllFaculty();
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY')")
    @PutMapping("/{id}")//faculty/1
    public Faculty updateFaculty(@PathVariable Long id, @RequestBody Faculty faculty) {
        return facultyService.updateFaculty(id, faculty);
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY')")
    @DeleteMapping("/{id}")
    public String deleteFaculty(@PathVariable Long id) {
        facultyService.deleteFaculty(id);
        return "Faculty with ID " + id + " deactivated.";
    }
}
