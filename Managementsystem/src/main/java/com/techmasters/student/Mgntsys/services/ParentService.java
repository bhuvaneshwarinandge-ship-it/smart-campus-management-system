package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.Parent;
import com.techmasters.student.Mgntsys.repositories.ParentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParentService {

    private final ParentRepository parentRepository;

    public ParentService(ParentRepository parentRepository) {
        this.parentRepository = parentRepository;
    }

    // CREATE
    public Parent createParent(Parent parent) {
        if (parentRepository.existsByEmail(parent.getEmail())) {
            throw new RuntimeException("Email already exists: " + parent.getEmail());
        }
        return parentRepository.save(parent);
    }

    // GET BY ID
    public Parent getParentById(Long id) {
        Optional<Parent> p = parentRepository.findById(id);
        if (p.isEmpty()) {
            throw new RuntimeException("Parent not found with ID: " + id);
        }
        return p.get();
    }

    // GET ALL
    public List<Parent> getAllParents() {
        return parentRepository.findAll();
    }

    // GET BY STUDENT
    public List<Parent> getParentsByStudentId(Long studentId) {
        return parentRepository.findByStudentId(studentId);
    }

    // UPDATE
    public Parent updateParent(Long id, Parent data) {
        Parent existing = getParentById(id);

        existing.setFullName(data.getFullName());
        existing.setEmail(data.getEmail());
        existing.setPhone(data.getPhone());
        existing.setAddress(data.getAddress());
        existing.setRelationship(data.getRelationship());
        existing.setStudentId(data.getStudentId());
        existing.setActive(data.getActive());

        return parentRepository.save(existing);
    }

    // SOFT DELETE
    public void deleteParent(Long id) {
        Parent p = getParentById(id);
        p.setActive(false);
        parentRepository.save(p);
    }
}
