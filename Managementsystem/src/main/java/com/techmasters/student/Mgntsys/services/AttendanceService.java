package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.dtos.AttendanceResponse;
import com.techmasters.student.Mgntsys.models.Attendance;
import com.techmasters.student.Mgntsys.models.Student;
import com.techmasters.student.Mgntsys.repositories.AttendanceRepository;
import com.techmasters.student.Mgntsys.repositories.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final StudentRepository studentRepository;

    public AttendanceService(AttendanceRepository attendanceRepository,
                             StudentRepository studentRepository) {
        this.attendanceRepository = attendanceRepository;
        this.studentRepository = studentRepository;
    }

    public Attendance create(Attendance a) {
        return attendanceRepository.save(a);
    }

    public Attendance get(Long id) {
        return attendanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attendance not found"));
    }

    public List<Attendance> getByStudent(Long studentId) {
        return attendanceRepository.findByStudentId(studentId);
    }

    public List<AttendanceResponse> getAllDetailed() {
        return attendanceRepository.findAll().stream().map(a -> {
            Student s = studentRepository.findById(a.getStudentId()).orElse(null);

            AttendanceResponse r = new AttendanceResponse();
            r.setId(a.getId());
            r.setDate(a.getDate());
            r.setStatus(a.getStatus());

            if (s != null) {
                r.setStudentName(s.getFullName());
                r.setRollNumber(s.getRollNumber());
                r.setClassName(s.getClassName());
            }
            return r;
        }).toList();
    }

    public Attendance update(Long id, Attendance newA) {
        Attendance a = get(id);

        a.setStudentId(newA.getStudentId());
        a.setDate(newA.getDate());
        a.setStatus(newA.getStatus());
        a.setRemarks(newA.getRemarks());
        a.setActive(newA.getActive());

        return attendanceRepository.save(a);
    }

    public void delete(Long id) {
        attendanceRepository.deleteById(id);
    }
}
