package com.techmasters.student.Mgntsys.dtos;

public class ReportSummary {
    private long totalStudents;
    private double averageGrade;
    private double attendancePercent;
    private double totalFeesCollected;

    // Getters & Setters
    public long getTotalStudents() { return totalStudents; }
    public void setTotalStudents(long totalStudents) { this.totalStudents = totalStudents; }

    public double getAverageGrade() { return averageGrade; }
    public void setAverageGrade(double averageGrade) { this.averageGrade = averageGrade; }

    public double getAttendancePercent() { return attendancePercent; }
    public void setAttendancePercent(double attendancePercent) { this.attendancePercent = attendancePercent; }

    public double getTotalFeesCollected() { return totalFeesCollected; }
    public void setTotalFeesCollected(double totalFeesCollected) { this.totalFeesCollected = totalFeesCollected; }
}
