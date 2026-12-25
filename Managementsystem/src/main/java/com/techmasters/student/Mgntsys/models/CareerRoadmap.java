package com.techmasters.student.Mgntsys.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "career_roadmap")
public class CareerRoadmap {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long studentId;

    @Column(nullable = false)
    private String suggestedRole;  // e.g., "Full Stack Developer"

    private String recommendedCourses;  // Comma-separated list or text
    private String recommendedCertifications;
    private String futureSkills;  // e.g., "Cloud, DevOps, React Native"

    private LocalDate generatedDate = LocalDate.now();

    private Boolean active = true;

    public CareerRoadmap() {}

    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public String getSuggestedRole() { return suggestedRole; }
    public void setSuggestedRole(String suggestedRole) { this.suggestedRole = suggestedRole; }

    public String getRecommendedCourses() { return recommendedCourses; }
    public void setRecommendedCourses(String recommendedCourses) { this.recommendedCourses = recommendedCourses; }

    public String getRecommendedCertifications() { return recommendedCertifications; }
    public void setRecommendedCertifications(String recommendedCertifications) { this.recommendedCertifications = recommendedCertifications; }

    public String getFutureSkills() { return futureSkills; }
    public void setFutureSkills(String futureSkills) { this.futureSkills = futureSkills; }

    public LocalDate getGeneratedDate() { return generatedDate; }
    public void setGeneratedDate(LocalDate generatedDate) { this.generatedDate = generatedDate; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}
