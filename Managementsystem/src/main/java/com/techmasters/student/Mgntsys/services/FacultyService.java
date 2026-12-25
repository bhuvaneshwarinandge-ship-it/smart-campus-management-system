package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.Faculty;
import com.techmasters.student.Mgntsys.repositories.FacultyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FacultyService {

    private final FacultyRepository facultyRepository;

    public FacultyService(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    // CREATE
    public Faculty createFaculty(Faculty faculty) {
        if (facultyRepository.existsByEmail(faculty.getEmail())) {
            throw new RuntimeException("Email already exists: " + faculty.getEmail());
        }
        return facultyRepository.save(faculty);
    }

    // GET BY ID
    public Faculty getFacultyById(Long id) {
        Optional<Faculty> faculty = facultyRepository.findById(id);
        if (faculty.isEmpty()) {
            throw new RuntimeException("Faculty not found with ID: " + id);
        }
        return faculty.get();
    }

    // GET ALL
    public List<Faculty> getAllFaculty() {
        return facultyRepository.findAll();
    }

    // GET BY DEPARTMENT
    public List<Faculty> getByDepartment(String department) {
        return facultyRepository.findByDepartment(department);
    }

    // UPDATE
    public Faculty updateFaculty(Long id, Faculty updated) {
        Faculty existing = getFacultyById(id);

        existing.setFullName(updated.getFullName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setGender(updated.getGender());
        existing.setDepartment(updated.getDepartment());
        existing.setDesignation(updated.getDesignation());
        existing.setHireDate(updated.getHireDate());
        existing.setAddress(updated.getAddress());
        existing.setActive(updated.getActive());

        return facultyRepository.save(existing);
    }

    // SOFT DELETE
    public void deleteFaculty(Long id) {
        Faculty f = getFacultyById(id);
        f.setActive(false);
        facultyRepository.save(f);
    }
}
