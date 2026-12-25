package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.Note;
import com.techmasters.student.Mgntsys.services.NoteService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/notes")
@CrossOrigin(origins = "http://localhost:3000")
public class NoteController {

    private final NoteService noteService;

    @Value("${upload.dir:uploads/notes}")
    private String uploadDir;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    // 📤 Upload new note
    @PostMapping("/upload")
    public ResponseEntity<Note> uploadNote(
            @RequestParam("title") String title,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam("classId") Long classId,
            @RequestParam("subjectId") Long subjectId,
            @RequestParam("file") MultipartFile file
    ) throws IOException {

        // Ensure upload dir exists
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        // Unique filename
        String uniqueFileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path filePath = Paths.get(uploadDir, uniqueFileName);

        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // Create Note record
        Note note = new Note();
        note.setTitle(title);
        note.setDescription(description);
        note.setClassId(classId);
        note.setSubjectId(subjectId);
        note.setFileName(file.getOriginalFilename());
        note.setFileUrl("/uploads/notes/" + uniqueFileName);
        note.setUploadedBy("System"); // Later replace with logged-in user

        Note saved = noteService.save(note);
        return ResponseEntity.ok(saved);
    }

    // 📚 Get all notes
    @GetMapping("/all")
    public List<Note> all() {
        return noteService.getAll();
    }

    // 🔍 Get one
    @GetMapping("/{id}")
    public Note get(@PathVariable Long id) {
        return noteService.get(id);
    }

    // 🗑️ Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        noteService.delete(id);
        return ResponseEntity.ok("Deleted successfully");
    }

    // 🏫 Get notes by class
    @GetMapping("/class/{classId}")
    public List<Note> byClass(@PathVariable Long classId) {
        return noteService.getByClass(classId);
    }

    // 📖 Get notes by subject
    @GetMapping("/subject/{subjectId}")
    public List<Note> bySubject(@PathVariable Long subjectId) {
        return noteService.getBySubject(subjectId);
    }
}
