package com.techmasters.student.Mgntsys.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "skills")
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;  // ✅ Linked to Student entity

    @Column(nullable = false)
    private String skillName;

    private String proficiencyLevel; // Beginner, Intermediate, Advanced
    private String category;         // Technical, Soft Skill, etc.
    private String certification;
    private LocalDate acquiredDate;

    @Column(nullable = false)
    private Boolean active = true;

    public Skill() {}

    public Skill(Student student, String skillName, String proficiencyLevel,
                 String category, String certification, LocalDate acquiredDate) {
        this.student = student;
        this.skillName = skillName;
        this.proficiencyLevel = proficiencyLevel;
        this.category = category;
        this.certification = certification;
        this.acquiredDate = acquiredDate;
        this.active = true;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public String getSkillName() { return skillName; }
    public void setSkillName(String skillName) { this.skillName = skillName; }

    public String getProficiencyLevel() { return proficiencyLevel; }
    public void setProficiencyLevel(String proficiencyLevel) { this.proficiencyLevel = proficiencyLevel; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getCertification() { return certification; }
    public void setCertification(String certification) { this.certification = certification; }

    public LocalDate getAcquiredDate() { return acquiredDate; }
    public void setAcquiredDate(LocalDate acquiredDate) { this.acquiredDate = acquiredDate; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}
