package com.techmasters.student.Mgntsys.dtos;

public class DashboardResponse {

    private long totalStudents;
    private long totalFaculty;
    private long totalParents;
    private long totalAdmins;

    private long activeStudents;
    private long activeFaculty;

    private long totalClasses;
    private long totalExams;

    public DashboardResponse() {}

    public DashboardResponse(long totalStudents, long totalFaculty, long totalParents,
                             long totalAdmins, long activeStudents, long activeFaculty,
                             long totalClasses, long totalExams) {

        this.totalStudents = totalStudents;
        this.totalFaculty = totalFaculty;
        this.totalParents = totalParents;
        this.totalAdmins = totalAdmins;
        this.activeStudents = activeStudents;
        this.activeFaculty = activeFaculty;
        this.totalClasses = totalClasses;
        this.totalExams = totalExams;
    }

    public long getTotalStudents() { return totalStudents; }
    public void setTotalStudents(long totalStudents) { this.totalStudents = totalStudents; }

    public long getTotalFaculty() { return totalFaculty; }
    public void setTotalFaculty(long totalFaculty) { this.totalFaculty = totalFaculty; }

    public long getTotalParents() { return totalParents; }
    public void setTotalParents(long totalParents) { this.totalParents = totalParents; }

    public long getTotalAdmins() { return totalAdmins; }
    public void setTotalAdmins(long totalAdmins) { this.totalAdmins = totalAdmins; }

    public long getActiveStudents() { return activeStudents; }
    public void setActiveStudents(long activeStudents) { this.activeStudents = activeStudents; }

    public long getActiveFaculty() { return activeFaculty; }
    public void setActiveFaculty(long activeFaculty) { this.activeFaculty = activeFaculty; }

    public long getTotalClasses() { return totalClasses; }
    public void setTotalClasses(long totalClasses) { this.totalClasses = totalClasses; }

    public long getTotalExams() { return totalExams; }
    public void setTotalExams(long totalExams) { this.totalExams = totalExams; }
}
