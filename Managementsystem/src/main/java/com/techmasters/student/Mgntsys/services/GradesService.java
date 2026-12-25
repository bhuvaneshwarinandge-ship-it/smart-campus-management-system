package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.Grades;
import com.techmasters.student.Mgntsys.repositories.GradesRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GradesService {

    private final GradesRepository gradesRepository;

    public GradesService(GradesRepository gradesRepository) {
        this.gradesRepository = gradesRepository;
    }

    // Grade calculation logic
    private String calculateGrade(Double marks, Double max) {
        double percent = (marks / max) * 100;

        if (percent >= 90) return "A";
        if (percent >= 75) return "B";
        if (percent >= 60) return "C";
        if (percent >= 45) return "D";
        return "F";
    }

    // CREATE
    public Grades createGrade(Grades g) {
        g.setGrade(calculateGrade(g.getMarksObtained(), g.getMaxMarks()));
        return gradesRepository.save(g);
    }

    // GET BY ID
    public Grades get(Long id) {
        Optional<Grades> g = gradesRepository.findById(id);
        if (g.isEmpty()) {
            throw new RuntimeException("Grade record not found: " + id);
        }
        return g.get();
    }

    // GET ALL
    public List<Grades> all() {
        return gradesRepository.findAll();
    }

    // GET BY STUDENT
    public List<Grades> getByStudent(Long studentId) {
        return gradesRepository.findByStudentId(studentId);
    }

    // GET BY STUDENT + SUBJECT
    public List<Grades> getByStudentAndSubject(Long studentId, String subject) {
        return gradesRepository.findByStudentIdAndSubject(studentId, subject);
    }

    // UPDATE
    public Grades update(Long id, Grades newData) {
        Grades existing = get(id);

        existing.setStudentId(newData.getStudentId());
        existing.setSubject(newData.getSubject());
        existing.setMarksObtained(newData.getMarksObtained());
        existing.setMaxMarks(newData.getMaxMarks());
        existing.setRemarks(newData.getRemarks());
        existing.setActive(newData.getActive());

        existing.setGrade(calculateGrade(existing.getMarksObtained(), existing.getMaxMarks()));

        return gradesRepository.save(existing);
    }

    // SOFT DELETE
    public void delete(Long id) {
        Grades g = get(id);
        g.setActive(false);
        gradesRepository.save(g);
    }
}
