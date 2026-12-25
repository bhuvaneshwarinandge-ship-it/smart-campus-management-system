package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.Exam;
import com.techmasters.student.Mgntsys.repositories.ExamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExamService {

    private final ExamRepository repo;

    public ExamService(ExamRepository repo) {
        this.repo = repo;
    }

    public List<Exam> getAll() {
        return repo.findAll();
    }

    public Exam get(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Exam not found"));
    }

    public Exam create(Exam e) {
        return repo.save(e);
    }

    public Exam update(Long id, Exam newData) {
        Exam ex = get(id);

        ex.setClassId(newData.getClassId());
        ex.setSubject(newData.getSubject());
        ex.setExamDate(newData.getExamDate());
        ex.setExamType(newData.getExamType());
        ex.setActive(newData.getActive());

        return repo.save(ex);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
