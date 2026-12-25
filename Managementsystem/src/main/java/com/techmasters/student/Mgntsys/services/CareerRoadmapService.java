package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.CareerRoadmap;
import com.techmasters.student.Mgntsys.models.Skill;
import com.techmasters.student.Mgntsys.repositories.CareerRoadmapRepository;
import com.techmasters.student.Mgntsys.repositories.SkillRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CareerRoadmapService {

    private final CareerRoadmapRepository roadmapRepo;
    private final SkillRepository skillRepo;

    public CareerRoadmapService(CareerRoadmapRepository roadmapRepo, SkillRepository skillRepo) {
        this.roadmapRepo = roadmapRepo;
        this.skillRepo = skillRepo;
    }

    // Generate AI-like career suggestions
    public CareerRoadmap generateCareerPlan(Long studentId) {
        List<Skill> skills = skillRepo.findByStudentId(studentId);

        if (skills.isEmpty()) {
            throw new RuntimeException("No skills found for student ID: " + studentId);
        }

        StringBuilder suggestedRole = new StringBuilder();
        StringBuilder courses = new StringBuilder();
        StringBuilder certs = new StringBuilder();
        StringBuilder futureSkills = new StringBuilder();

        // --- Rule-based logic ---
        boolean hasJava = skills.stream().anyMatch(s -> s.getSkillName().equalsIgnoreCase("Java"));
        boolean hasPython = skills.stream().anyMatch(s -> s.getSkillName().equalsIgnoreCase("Python"));
        boolean hasReact = skills.stream().anyMatch(s -> s.getSkillName().equalsIgnoreCase("React"));
        boolean hasSQL = skills.stream().anyMatch(s -> s.getSkillName().equalsIgnoreCase("SQL"));

        if (hasJava && hasReact) {
            suggestedRole.append("Full Stack Developer");
            courses.append("Advanced React, Spring Boot Microservices");
            certs.append("Oracle Java Certification, AWS Cloud Practitioner");
            futureSkills.append("Docker, Kubernetes, Cloud Deployment");
        } else if (hasPython && hasSQL) {
            suggestedRole.append("Data Analyst");
            courses.append("Pandas, Power BI, SQL Advanced, Data Visualization");
            certs.append("Google Data Analytics, Tableau Certification");
            futureSkills.append("Machine Learning, AI Automation");
        } else if (hasPython) {
            suggestedRole.append("Machine Learning Engineer");
            courses.append("TensorFlow, Scikit-learn, Deep Learning");
            certs.append("IBM ML Certification");
            futureSkills.append("MLOps, NLP, AI Engineering");
        } else {
            suggestedRole.append("General Software Developer");
            courses.append("OOP, System Design, Git, Agile Development");
            certs.append("Basic Programming Certification");
            futureSkills.append("Cloud, DevOps");
        }

        CareerRoadmap roadmap = new CareerRoadmap();
        roadmap.setStudentId(studentId);
        roadmap.setSuggestedRole(suggestedRole.toString());
        roadmap.setRecommendedCourses(courses.toString());
        roadmap.setRecommendedCertifications(certs.toString());
        roadmap.setFutureSkills(futureSkills.toString());
        roadmap.setGeneratedDate(LocalDate.now());

        return roadmapRepo.save(roadmap);
    }

    public List<CareerRoadmap> getByStudent(Long studentId) {
        return roadmapRepo.findByStudentId(studentId);
    }

    public List<CareerRoadmap> getAll() {
        return roadmapRepo.findAll();
    }
}
