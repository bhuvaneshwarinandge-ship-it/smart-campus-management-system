package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.dtos.DashboardResponse;
import com.techmasters.student.Mgntsys.repositories.*;

import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final StudentRepository studentRepo;
    private final FacultyRepository facultyRepo;
    private final ParentRepository parentRepo;
    private final AdminRepository adminRepo;
    private final ClassRepository classRepo;
    private final ExamRepository examRepo;

    public DashboardService(StudentRepository studentRepo,
                            FacultyRepository facultyRepo,
                            ParentRepository parentRepo,
                            AdminRepository adminRepo,
                            ClassRepository classRepo,
                            ExamRepository examRepo) {

        this.studentRepo = studentRepo;
        this.facultyRepo = facultyRepo;
        this.parentRepo = parentRepo;
        this.adminRepo = adminRepo;
        this.classRepo = classRepo;
        this.examRepo = examRepo;
    }

    public DashboardResponse getStats() {

        long totalStudents = studentRepo.count();
        long totalFaculty = facultyRepo.count();
        long totalParents = parentRepo.count();
        long totalAdmins = adminRepo.count();

        long activeStudents = studentRepo.countByActive(true);
        long activeFaculty = facultyRepo.countByActive(true);

        long totalClasses = classRepo.count();
        long totalExams = examRepo.count();

        return new DashboardResponse(
                totalStudents,
                totalFaculty,
                totalParents,
                totalAdmins,
                activeStudents,
                activeFaculty,
                totalClasses,
                totalExams
        );
    }
}
