package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.Skill;
import com.techmasters.student.Mgntsys.models.Student;
import com.techmasters.student.Mgntsys.repositories.SkillRepository;
import com.techmasters.student.Mgntsys.repositories.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SkillService {

    private final SkillRepository skillRepository;
    private final StudentRepository studentRepository;

    public SkillService(SkillRepository skillRepository, StudentRepository studentRepository) {
        this.skillRepository = skillRepository;
        this.studentRepository = studentRepository;
    }

    // ✅ Add Skill for a Student
    public Skill addSkill(Skill skill, Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + studentId));

        skill.setStudent(student);
        skill.setActive(true);
        return skillRepository.save(skill);
    }

    // ✅ Get All Skills (Admin / Faculty)
    public List<Skill> getAll() {
        return skillRepository.findAll();
    }

    // ✅ Get by Skill ID
    public Skill getById(Long id) {
        return skillRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Skill not found: " + id));
    }

    // ✅ Get Skills by Student
    public List<Skill> getByStudent(Long studentId) {
        return skillRepository.findByStudentId(studentId);
    }

    // ✅ Update Skill
    public Skill updateSkill(Long id, Skill updatedSkill, Long studentId) {
        Skill existing = getById(id);

        if (!existing.getStudent().getId().equals(studentId)) {
            throw new RuntimeException("Unauthorized: You can only update your own skills");
        }

        existing.setSkillName(updatedSkill.getSkillName());
        existing.setProficiencyLevel(updatedSkill.getProficiencyLevel());
        existing.setCategory(updatedSkill.getCategory());
        existing.setCertification(updatedSkill.getCertification());
        existing.setAcquiredDate(updatedSkill.getAcquiredDate());

        return skillRepository.save(existing);
    }

    // ✅ Delete (Soft Delete)
    public void deleteSkill(Long id) {
        Skill skill = getById(id);
        skill.setActive(false);
        skillRepository.save(skill);
    }
}
