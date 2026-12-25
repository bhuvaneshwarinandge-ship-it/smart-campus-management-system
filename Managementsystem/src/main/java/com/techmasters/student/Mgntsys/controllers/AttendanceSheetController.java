package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.Faculty;
import com.techmasters.student.Mgntsys.repositories.FacultyRepository;
import com.techmasters.student.Mgntsys.services.GoogleSheetsService;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.GeneralSecurityException;

@RestController
@RequestMapping("/attendance/sheet")
@CrossOrigin("*")
public class AttendanceSheetController {

    private final GoogleSheetsService googleSheetsService;
    private final FacultyRepository facultyRepository;

    public AttendanceSheetController(GoogleSheetsService googleSheetsService,
                                     FacultyRepository facultyRepository) {
        this.googleSheetsService = googleSheetsService;
        this.facultyRepository = facultyRepository;
    }

    // ✅ Create and share a sheet dynamically with faculty’s email
    @PostMapping("/create/{facultyId}")
    public String createSheet(@PathVariable Long facultyId)
            throws IOException, GeneralSecurityException {

        Faculty faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));

        return googleSheetsService.createSheet(faculty.getFullName(), faculty.getEmail());
    }
}
