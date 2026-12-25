package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.ClassEntity;
import com.techmasters.student.Mgntsys.repositories.ClassEntityRepository;
import com.techmasters.student.Mgntsys.repositories.FacultyRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClassEntityService {

    private final ClassEntityRepository classRepo;
    private final FacultyRepository facultyRepo;

    public ClassEntityService(ClassEntityRepository classRepo, FacultyRepository facultyRepo) {
        this.classRepo = classRepo;
        this.facultyRepo = facultyRepo;
    }

    public ClassEntity create(ClassEntity c) {
        if (classRepo.existsByClassName(c.getClassName())) {
            throw new RuntimeException("Class name already exists: " + c.getClassName());
        }
        return classRepo.save(c);
    }

    public ClassEntity get(Long id) {
        return classRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Class not found with ID: " + id));
    }

    public List<ClassEntity> all() {
        List<ClassEntity> classes = classRepo.findAll();
        classes.forEach(c -> {
            if (c.getFacultyId() != null) {
                facultyRepo.findById(c.getFacultyId()).ifPresent(f ->
                        c.setFacultyName(f.getFullName())
                );
            }
        });
        return classes;
    }

    public List<ClassEntity> getByFaculty(Long facultyId) {
        return classRepo.findByFacultyId(facultyId);
    }

    public ClassEntity update(Long id, ClassEntity data) {
        ClassEntity existing = get(id);
        existing.setClassName(data.getClassName());
        existing.setFacultyId(data.getFacultyId());
        existing.setCapacity(data.getCapacity());
        existing.setRoomNumber(data.getRoomNumber());
        existing.setActive(data.getActive());
        return classRepo.save(existing);
    }

    public void delete(Long id) {
        ClassEntity c = get(id);
        c.setActive(false);
        classRepo.save(c);
    }
}
