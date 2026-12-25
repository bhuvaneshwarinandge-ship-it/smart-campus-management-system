package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.Skill;
import com.techmasters.student.Mgntsys.services.SkillService;
import com.techmasters.student.Mgntsys.services.StudentService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/skills")
@CrossOrigin("*")
public class SkillController {

    private final SkillService skillService;
    private final StudentService studentService;

    public SkillController(SkillService skillService, StudentService studentService) {
        this.skillService = skillService;
        this.studentService = studentService;
    }

    /**
     * Helper to get the authenticated user's email from the security context.
     * @return The username (email) of the logged-in user.
     */
    private String getAuthenticatedUserEmail() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            return ((UserDetails) principal).getUsername();
        }
        return principal.toString();
    }
    
    // ✅ STUDENT: Create skill (Student ID retrieved securely from token)
    @PreAuthorize("hasAuthority('ROLE_STUDENT')")
    @PostMapping("/create")
    public Skill create(@RequestBody Map<String, Object> payload) {
        
        String studentEmail = getAuthenticatedUserEmail();
        // Retrieve the student's ID securely based on the logged-in user's email
        Long studentId = studentService.getStudentIdByEmail(studentEmail); 

        Skill skill = new Skill();
        skill.setSkillName((String) payload.get("skillName"));
        skill.setProficiencyLevel((String) payload.get("proficiencyLevel"));
        skill.setCategory((String) payload.get("category"));
        skill.setCertification((String) payload.get("certification"));

        if (payload.get("acquiredDate") != null && !payload.get("acquiredDate").toString().isEmpty()) {
            skill.setAcquiredDate(java.time.LocalDate.parse(payload.get("acquiredDate").toString()));
        }

        // Pass the securely retrieved studentId to the service layer
        return skillService.addSkill(skill, studentId); 
    }
    
    // ✅ ADMIN / FACULTY: View all skills
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_FACULTY')")
    @GetMapping("/all")
    public List<Skill> all() {
        return skillService.getAll();
    }

    // ✅ ADMIN / FACULTY / STUDENT: View by ID
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_FACULTY','ROLE_STUDENT')")
    @GetMapping("/{id}")
    public Skill get(@PathVariable Long id) {
        return skillService.getById(id);
    }

    // ✅ ALL ROLES: View skills for a specific student
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_FACULTY','ROLE_STUDENT')")
    @GetMapping("/student/{studentId}")
    public List<Skill> getByStudent(@PathVariable Long studentId) {
        return skillService.getByStudent(studentId);
    }

    // ✅ STUDENT: Update skill
    @PreAuthorize("hasAuthority('ROLE_STUDENT')")
    @PutMapping("/{id}")
    public Skill update(@PathVariable Long id, @RequestBody Map<String, Object> payload) {
        
        // When updating, you should ideally get the ID securely, 
        // but since your existing method signature requires it, we'll use a placeholder.
        // For a full solution, you would retrieve the student's ID securely here too.
        String studentEmail = getAuthenticatedUserEmail();
        Long studentId = studentService.getStudentIdByEmail(studentEmail);

        Skill skill = new Skill();
        skill.setSkillName((String) payload.get("skillName"));
        skill.setProficiencyLevel((String) payload.get("proficiencyLevel"));
        skill.setCategory((String) payload.get("category"));
        skill.setCertification((String) payload.get("certification"));

        if (payload.get("acquiredDate") != null && !payload.get("acquiredDate").toString().isEmpty()) {
            skill.setAcquiredDate(java.time.LocalDate.parse(payload.get("acquiredDate").toString()));
        }

        return skillService.updateSkill(id, skill, studentId);
    }

    // ✅ STUDENT: Soft delete
    @PreAuthorize("hasAuthority('ROLE_STUDENT')")
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        skillService.deleteSkill(id);
        return "Skill " + id + " marked inactive.";
    }
}