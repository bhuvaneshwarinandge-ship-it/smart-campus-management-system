package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.dtos.TimetableRequest;
import com.techmasters.student.Mgntsys.exceptions.ResourceNotFoundException;
import com.techmasters.student.Mgntsys.models.Timetable;
import com.techmasters.student.Mgntsys.repositories.TimetableRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TimetableService {

    private final TimetableRepository timetableRepository;

    public TimetableService(TimetableRepository timetableRepository) {
        this.timetableRepository = timetableRepository;
    }

    // CREATE
    public Timetable createTimetable(TimetableRequest req) {

        // Check conflict
        List<Timetable> conflicts =
                timetableRepository.findByFacultyIdAndDateAndStartTimeLessThanAndEndTimeGreaterThan(
                        req.getFacultyId(),
                        req.getDate(),
                        req.getEndTime(),
                        req.getStartTime()
                );

        if (!conflicts.isEmpty()) {
            throw new RuntimeException("Schedule conflict detected for faculty ID: " + req.getFacultyId());
        }

        Timetable tt = new Timetable();
        tt.setClassId(req.getClassId());
        tt.setFacultyId(req.getFacultyId());
        tt.setSubject(req.getSubject());
        tt.setDate(req.getDate());
        tt.setStartTime(req.getStartTime());
        tt.setEndTime(req.getEndTime());
        tt.setActive(true);

        return timetableRepository.save(tt);
    }

    // GET BY ID
    public Timetable getTimetable(Long id) {
        return timetableRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Timetable not found with ID: " + id));
    }

    // GET all
    public List<Timetable> getAll() {
        return timetableRepository.findAll();
    }

    // GET by class
    public List<Timetable> getByClass(Long classId) {
        return timetableRepository.findByClassId(classId);
    }

    // GET by faculty
    public List<Timetable> getByFaculty(Long facultyId) {
        return timetableRepository.findByFacultyId(facultyId);
    }

    // UPDATE
    public Timetable updateTimetable(Long id, TimetableRequest req) {
        Timetable existing = getTimetable(id);

        existing.setClassId(req.getClassId());
        existing.setFacultyId(req.getFacultyId());
        existing.setSubject(req.getSubject());
        existing.setDate(req.getDate());
        existing.setStartTime(req.getStartTime());
        existing.setEndTime(req.getEndTime());

        return timetableRepository.save(existing);
    }

    // DELETE (soft)
    public void deleteTimetable(Long id) {
        Timetable tt = getTimetable(id);
        tt.setActive(false);
        timetableRepository.save(tt);
    }
}
