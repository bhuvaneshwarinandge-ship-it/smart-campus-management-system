package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.Subject;
import com.techmasters.student.Mgntsys.repositories.SubjectRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SubjectService {

    private final SubjectRepository repo;

    public SubjectService(SubjectRepository repo) {
        this.repo = repo;
    }

    // Create
    public Subject create(Subject s) {
        if (repo.existsByName(s.getName())) {
            throw new RuntimeException("Subject already exists: " + s.getName());
        }
        return repo.save(s);
    }

    // Get All
    public List<Subject> all() {
        return repo.findAll();
    }

    // Get by ID
    public Subject get(Long id) {
        Optional<Subject> sub = repo.findById(id);
        if (sub.isEmpty()) throw new RuntimeException("Subject not found with ID: " + id);
        return sub.get();
    }

    // Update
    public Subject update(Long id, Subject s) {
        Subject existing = get(id);
        existing.setName(s.getName());
        existing.setCode(s.getCode());
        return repo.save(existing);
    }

    // Delete
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
