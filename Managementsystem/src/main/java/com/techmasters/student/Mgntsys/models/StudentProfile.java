package com.techmasters.student.Mgntsys.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "student_profile")
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    @Column(length = 2000)
    private String about;

    private String githubUrl;
    private String linkedinUrl;
    private String portfolioUrl;

    private String profilePicUrl;
    private String resumeUrl;

    // Use JPA-managed lists
    @ElementCollection
    @CollectionTable(name = "student_profile_skills", joinColumns = @JoinColumn(name = "profile_id"))
    @Column(name = "skill")
    private List<String> skills;

    @ElementCollection
    @CollectionTable(name = "student_profile_projects", joinColumns = @JoinColumn(name = "profile_id"))
    @Column(name = "project")
    private List<String> projects;

    @ElementCollection
    @CollectionTable(name = "student_profile_internships", joinColumns = @JoinColumn(name = "profile_id"))
    @Column(name = "internship")
    private List<String> internHistory;

    @ElementCollection
    @CollectionTable(name = "student_profile_certifications", joinColumns = @JoinColumn(name = "profile_id"))
    @Column(name = "certification")
    private List<String> certifications;

    @ElementCollection
    @CollectionTable(name = "student_profile_hobbies", joinColumns = @JoinColumn(name = "profile_id"))
    @Column(name = "hobby")
    private List<String> hobbies;

    @ElementCollection
    @CollectionTable(name = "student_profile_interests", joinColumns = @JoinColumn(name = "profile_id"))
    @Column(name = "interest")
    private List<String> interests;

    @ElementCollection
    @CollectionTable(name = "student_profile_achievements", joinColumns = @JoinColumn(name = "profile_id"))
    @Column(name = "achievement")
    private List<String> achievements;

    private String profilePicName;
    private String profilePicType;
    @Lob
    private byte[] profilePicData;

    private String resumeName;
    private String resumeType;
    @Lob
    private byte[] resumeData;

    // ===== CONSTRUCTORS =====
    public StudentProfile() {}

    // ===== GETTERS & SETTERS =====
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getAbout() { return about; }
    public void setAbout(String about) { this.about = about; }

    public String getGithubUrl() { return githubUrl; }
    public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; }

    public String getLinkedinUrl() { return linkedinUrl; }
    public void setLinkedinUrl(String linkedinUrl) { this.linkedinUrl = linkedinUrl; }

    public String getPortfolioUrl() { return portfolioUrl; }
    public void setPortfolioUrl(String portfolioUrl) { this.portfolioUrl = portfolioUrl; }

    public String getProfilePicUrl() { return profilePicUrl; }
    public void setProfilePicUrl(String profilePicUrl) { this.profilePicUrl = profilePicUrl; }

    public String getResumeUrl() { return resumeUrl; }
    public void setResumeUrl(String resumeUrl) { this.resumeUrl = resumeUrl; }

    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }

    public List<String> getProjects() { return projects; }
    public void setProjects(List<String> projects) { this.projects = projects; }

    public List<String> getInternHistory() { return internHistory; }
    public void setInternHistory(List<String> internHistory) { this.internHistory = internHistory; }

    public List<String> getCertifications() { return certifications; }
    public void setCertifications(List<String> certifications) { this.certifications = certifications; }

    public List<String> getHobbies() { return hobbies; }
    public void setHobbies(List<String> hobbies) { this.hobbies = hobbies; }

    public List<String> getInterests() { return interests; }
    public void setInterests(List<String> interests) { this.interests = interests; }

    public List<String> getAchievements() { return achievements; }
    public void setAchievements(List<String> achievements) { this.achievements = achievements; }

    public String getProfilePicName() { return profilePicName; }
    public void setProfilePicName(String profilePicName) { this.profilePicName = profilePicName; }

    public String getProfilePicType() { return profilePicType; }
    public void setProfilePicType(String profilePicType) { this.profilePicType = profilePicType; }

    public byte[] getProfilePicData() { return profilePicData; }
    public void setProfilePicData(byte[] profilePicData) { this.profilePicData = profilePicData; }

    public String getResumeName() { return resumeName; }
    public void setResumeName(String resumeName) { this.resumeName = resumeName; }

    public String getResumeType() { return resumeType; }
    public void setResumeType(String resumeType) { this.resumeType = resumeType; }

    public byte[] getResumeData() { return resumeData; }
    public void setResumeData(byte[] resumeData) { this.resumeData = resumeData; }
}
