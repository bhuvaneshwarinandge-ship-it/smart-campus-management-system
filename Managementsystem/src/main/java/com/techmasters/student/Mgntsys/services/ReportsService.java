package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.Grades;
import com.techmasters.student.Mgntsys.models.Attendance;
import com.techmasters.student.Mgntsys.models.Fees;
import com.techmasters.student.Mgntsys.repositories.StudentRepository;
import com.techmasters.student.Mgntsys.repositories.GradesRepository;
import com.techmasters.student.Mgntsys.repositories.AttendanceRepository;
import com.techmasters.student.Mgntsys.repositories.FeesRepository;
import com.techmasters.student.Mgntsys.dtos.ReportSummary;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportsService {

    private final StudentRepository studentRepo;
    private final GradesRepository gradesRepo;
    private final AttendanceRepository attendanceRepo;
    private final FeesRepository feesRepo;

    public ReportsService(StudentRepository studentRepo, GradesRepository gradesRepo,
                          AttendanceRepository attendanceRepo, FeesRepository feesRepo) {
        this.studentRepo = studentRepo;
        this.gradesRepo = gradesRepo;
        this.attendanceRepo = attendanceRepo;
        this.feesRepo = feesRepo;
    }

    public ReportSummary getSystemSummary() {
        long totalStudents = studentRepo.count();

        // --- Average Grade ---
        List<Grades> allGrades = gradesRepo.findAll();
        double avgGradePercent = allGrades.stream()
                .mapToDouble(g -> (g.getMarksObtained() / g.getMaxMarks()) * 100)
                .average().orElse(0.0);

        // --- Attendance Percentage ---
        List<Attendance> allAttendance = attendanceRepo.findAll();
        double avgAttendance = allAttendance.isEmpty()
                ? 0
                : allAttendance.stream()
                .mapToInt(a -> a.getPresent() ? 1 : 0)
                .average().orElse(0.0) * 100;

        // --- Fees Collected ---
        List<Fees> allFees = feesRepo.findAll();
        double totalFeesCollected = allFees.stream()
                .mapToDouble(f -> f.getAmountPaid() != null ? f.getAmountPaid() : 0.0)
                .sum();

        // --- Build Report Summary ---
        ReportSummary summary = new ReportSummary();
        summary.setTotalStudents(totalStudents);
        summary.setAverageGrade(avgGradePercent);
        summary.setAttendancePercent(avgAttendance);
        summary.setTotalFeesCollected(totalFeesCollected);

        return summary;
    }
}
