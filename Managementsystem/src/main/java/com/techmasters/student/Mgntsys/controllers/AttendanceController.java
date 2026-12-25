// ✅ AttendanceController.java
package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.dtos.AttendanceResponse;
import com.techmasters.student.Mgntsys.models.Attendance;
import com.techmasters.student.Mgntsys.services.AttendanceService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/attendance")
@CrossOrigin("*")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY')")
    @GetMapping("/all")
    public List<AttendanceResponse> allDetailed() {
        return attendanceService.getAllDetailed();
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY')")
    @PostMapping("/create")
    public Attendance create(@RequestBody Attendance a) {
        return attendanceService.create(a);
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY','STUDENT')")
    @GetMapping("/{id}")
    public Attendance get(@PathVariable Long id) {
        return attendanceService.get(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY','STUDENT')")
    @GetMapping("/student/{studentId}")
    public List<Attendance> getByStudent(@PathVariable Long studentId) {
        return attendanceService.getByStudent(studentId);
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY')")
    @PutMapping("/{id}")
    public Attendance update(@PathVariable Long id, @RequestBody Attendance a) {
        return attendanceService.update(id, a);
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY')")
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        attendanceService.delete(id);
        return "Deleted";
    }
}
