package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.dtos.TimetableRequest;
import com.techmasters.student.Mgntsys.models.Timetable;
import com.techmasters.student.Mgntsys.services.TimetableService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/timetable")
public class TimetableController {

    private final TimetableService timetableService;

    public TimetableController(TimetableService timetableService) {
        this.timetableService = timetableService;
    }

    @PostMapping("/create")
    public Timetable create(@RequestBody TimetableRequest req) {
        return timetableService.createTimetable(req);
    }

    @GetMapping("/{id}")
    public Timetable get(@PathVariable Long id) {
        return timetableService.getTimetable(id);
    }

    @GetMapping("/all")
    public List<Timetable> all() {
        return timetableService.getAll();
    }

    @GetMapping("/faculty/{id}")
    public List<Timetable> byFaculty(@PathVariable Long id) {
        return timetableService.getByFaculty(id);
    }

    @GetMapping("/class/{id}")
    public List<Timetable> byClass(@PathVariable Long id) {
        return timetableService.getByClass(id);
    }

    @PutMapping("/{id}")
    public Timetable update(@PathVariable Long id, @RequestBody TimetableRequest req) {
        return timetableService.updateTimetable(id, req);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        timetableService.deleteTimetable(id);
        return "Timetable entry " + id + " deactivated.";
    }
}
