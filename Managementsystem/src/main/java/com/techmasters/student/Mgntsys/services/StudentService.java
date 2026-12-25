package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.Student;
import com.techmasters.student.Mgntsys.repositories.StudentRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student s) {
        return studentRepository.save(s);
    }

    public Student getById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    public List<Student> getByClassId(Long classId) {
        return studentRepository.findByClassId(classId);
    }

    public Long getStudentIdByEmail(String email) {
        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Student not found for email: " + email));
        return student.getId();
    }

    public Student updateStudent(Long id, Student updatedStudent) {
        Optional<Student> existingStudentOptional = studentRepository.findById(id);

        if (existingStudentOptional.isPresent()) {
            Student existing = existingStudentOptional.get();
            existing.setFullName(updatedStudent.getFullName());
            existing.setEmail(updatedStudent.getEmail());
            existing.setPhone(updatedStudent.getPhone());
            existing.setAddress(updatedStudent.getAddress());
            existing.setClassName(updatedStudent.getClassName());
            existing.setClassId(updatedStudent.getClassId());
            existing.setRollNumber(updatedStudent.getRollNumber());
            existing.setUsn(updatedStudent.getUsn());
            existing.setGender(updatedStudent.getGender());
            existing.setParentContact(updatedStudent.getParentContact());
            existing.setDateOfBirth(updatedStudent.getDateOfBirth());
            existing.setAdmissionDate(updatedStudent.getAdmissionDate());
            existing.setActive(updatedStudent.getActive());
            return studentRepository.save(existing);
        }
        return null;
    }

    public void deleteStudent(Long id) {
        Optional<Student> optional = studentRepository.findById(id);
        if (optional.isPresent()) {
            Student student = optional.get();
            student.setActive(false);
            studentRepository.save(student);
        }
    }
}
