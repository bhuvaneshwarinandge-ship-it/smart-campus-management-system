package com.techmasters.student.Mgntsys.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "exams")
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long classId;

    @Column(nullable = false)
    private String subject;

    @Column(nullable = false)
    private LocalDate examDate;

    @Column(nullable = false)
    private String examType; // MIDTERM / FINAL / UNIT TEST / ASSESSMENT

    @Column(nullable = false)
    private Boolean active = true;

    public Exam() {}

    public Exam(Long id, Long classId, String subject, LocalDate examDate,
                String examType, Boolean active) {
        this.id = id;
        this.classId = classId;
        this.subject = subject;
        this.examDate = examDate;
        this.examType = examType;
        this.active = active;
    }

    // GETTERS & SETTERS
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getClassId() { return classId; }
    public void setClassId(Long classId) { this.classId = classId; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public LocalDate getExamDate() { return examDate; }
    public void setExamDate(LocalDate examDate) { this.examDate = examDate; }

    public String getExamType() { return examType; }
    public void setExamType(String examType) { this.examType = examType; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}
