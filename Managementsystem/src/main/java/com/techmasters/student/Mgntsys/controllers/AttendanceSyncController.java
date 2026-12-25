package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.Attendance;
import com.techmasters.student.Mgntsys.repositories.AttendanceRepository;
import com.techmasters.student.Mgntsys.services.GoogleSheetsService;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/attendance/sheet")
@CrossOrigin("*")
public class AttendanceSyncController {

    private final GoogleSheetsService sheetsService;
    private final AttendanceRepository attendanceRepository;

    public AttendanceSyncController(GoogleSheetsService sheetsService, AttendanceRepository attendanceRepository) {
        this.sheetsService = sheetsService;
        this.attendanceRepository = attendanceRepository;
    }
    
    @PostMapping("/export/{sheetId}")
    public String exportToSheet(@PathVariable String sheetId) throws IOException, GeneralSecurityException {
        List<Attendance> all = attendanceRepository.findAll();
        for (Attendance a : all) {
            sheetsService.writeAttendanceRow(sheetId, a.getStudentId(), a.getDate(), a.getStatus(), a.getRemarks());
        }
        return "✅ Exported " + all.size() + " records to Google Sheet.";
    }

    // ✅ Import rows from Google Sheet into DB
    @PostMapping("/sync/{sheetId}")
    public String syncFromSheet(@PathVariable String sheetId)
            throws IOException, GeneralSecurityException {

        List<Map<String, String>> records = sheetsService.readAttendanceData(sheetId);

        int count = 0;
        for (Map<String, String> row : records) {
            try {
                Long studentId = Long.parseLong(row.get("studentId"));
                LocalDate date = LocalDate.parse(row.get("date"));
                String status = row.get("status");
                String remarks = row.get("remarks");

                Attendance attendance = new Attendance(studentId, date, status, remarks, true);
                attendanceRepository.save(attendance);
                count++;
            } catch (Exception e) {
                System.err.println("⚠️ Skipping invalid row: " + e.getMessage());
            }
        }

        return "✅ Synced " + count + " records from Google Sheet.";
    }
}
