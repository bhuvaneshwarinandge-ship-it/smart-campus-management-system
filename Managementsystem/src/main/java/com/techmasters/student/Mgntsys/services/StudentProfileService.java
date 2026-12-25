package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.StudentProfile;
import com.techmasters.student.Mgntsys.repositories.StudentProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@Service
public class StudentProfileService {

    private final StudentProfileRepository repo;

    public StudentProfileService(StudentProfileRepository repo) {
        this.repo = repo;
    }

    // ===== Get Profile by userId =====
    public StudentProfile getProfile(Long userId) {
        Optional<StudentProfile> profileOpt = repo.findByUserId(userId);
        return profileOpt.orElse(null);
    }

    // ===== Create or Update Profile =====
    public StudentProfile saveProfile(Long userId, StudentProfile profileData) {
        Optional<StudentProfile> existingOpt = repo.findByUserId(userId);
        StudentProfile profile = existingOpt.orElse(new StudentProfile());
        profile.setUserId(userId);

        profile.setAbout(profileData.getAbout());
        profile.setGithubUrl(profileData.getGithubUrl());
        profile.setLinkedinUrl(profileData.getLinkedinUrl());
        profile.setPortfolioUrl(profileData.getPortfolioUrl());

        // Handle lists
        profile.setSkills(profileData.getSkills());
        profile.setProjects(profileData.getProjects());
        profile.setInternHistory(profileData.getInternHistory());
        profile.setCertifications(profileData.getCertifications());
        profile.setHobbies(profileData.getHobbies());
        profile.setInterests(profileData.getInterests());
        profile.setAchievements(profileData.getAchievements());

        return repo.save(profile);
    }

    // ===== Upload Profile Picture =====
    public void saveProfilePic(Long userId, MultipartFile file) {
        try {
            StudentProfile profile = repo.findByUserId(userId).orElse(new StudentProfile());
            profile.setUserId(userId);

            profile.setProfilePicName(file.getOriginalFilename());
            profile.setProfilePicType(file.getContentType());
            profile.setProfilePicData(file.getBytes());

            repo.save(profile);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload profile picture: " + e.getMessage(), e);
        }
    }

    // ===== Upload Resume =====
    public void saveResume(Long userId, MultipartFile file) {
        try {
            StudentProfile profile = repo.findByUserId(userId).orElse(new StudentProfile());
            profile.setUserId(userId);

            profile.setResumeName(file.getOriginalFilename());
            profile.setResumeType(file.getContentType());
            profile.setResumeData(file.getBytes());

            repo.save(profile);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload resume: " + e.getMessage(), e);
        }
    }

    // ===== Get Profile Picture File =====
    public byte[] getProfilePicFile(Long userId) {
        Optional<StudentProfile> profileOpt = repo.findByUserId(userId);
        if (profileOpt.isPresent()) {
            return profileOpt.get().getProfilePicData();
        }
        return null;
    }

    // ===== Get Resume File =====
    public byte[] getResumeFile(Long userId) {
        Optional<StudentProfile> profileOpt = repo.findByUserId(userId);
        if (profileOpt.isPresent()) {
            return profileOpt.get().getResumeData();
        }
        return null;
    }
}
