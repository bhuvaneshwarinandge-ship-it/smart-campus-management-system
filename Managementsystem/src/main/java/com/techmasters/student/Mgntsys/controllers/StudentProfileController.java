package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.StudentProfile;
import com.techmasters.student.Mgntsys.services.StudentProfileService;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/profile")
@CrossOrigin("*")
public class StudentProfileController {

    private final StudentProfileService service;

    public StudentProfileController(StudentProfileService service) {
        this.service = service;
    }

    // ===== Get Profile =====
    @GetMapping("/{userId}")
    public ResponseEntity<StudentProfile> getProfile(@PathVariable Long userId) {
        StudentProfile profile = service.getProfile(userId);
        if (profile == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(profile);
    }

    // ===== Create / Update Profile =====
    @PostMapping("/{userId}")
    public ResponseEntity<StudentProfile> saveProfile(
            @PathVariable Long userId,
            @RequestBody StudentProfile profile) {
        StudentProfile saved = service.saveProfile(userId, profile);
        return ResponseEntity.ok(saved);
    }

    // ===== Upload Profile Picture =====
    @PostMapping("/upload/photo/{userId}")
    public ResponseEntity<String> uploadProfilePic(
            @PathVariable Long userId,
            @RequestParam("file") MultipartFile file) {
        service.saveProfilePic(userId, file);
        return ResponseEntity.ok("Profile picture uploaded successfully");
    }

    // ===== Upload Resume =====
    @PostMapping("/upload/resume/{userId}")
    public ResponseEntity<String> uploadResume(
            @PathVariable Long userId,
            @RequestParam("file") MultipartFile file) {
        service.saveResume(userId, file);
        return ResponseEntity.ok("Resume uploaded successfully");
    }

    // ===== Get Profile Picture =====
    @GetMapping("/photo/{userId}")
    public ResponseEntity<Resource> getProfilePic(@PathVariable Long userId) {
        StudentProfile profile = service.getProfile(userId);
        if (profile == null || profile.getProfilePicData() == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(profile.getProfilePicType()))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\"" + profile.getProfilePicName() + "\"")
                .body(new ByteArrayResource(profile.getProfilePicData()));
    }

    // ===== Get Resume =====
    @GetMapping("/resume/{userId}")
    public ResponseEntity<Resource> getResume(@PathVariable Long userId) {
        StudentProfile profile = service.getProfile(userId);
        if (profile == null || profile.getResumeData() == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(profile.getResumeType()))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + profile.getResumeName() + "\"")
                .body(new ByteArrayResource(profile.getResumeData()));
    }
}
