package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.Note;
import com.techmasters.student.Mgntsys.repositories.NoteRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class NoteService {

    private final NoteRepository repo;

    public NoteService(NoteRepository repo) {
        this.repo = repo;
    }

    public Note save(Note note) {
        return repo.save(note);
    }

    public List<Note> getAll() {
        return repo.findAll();
    }

    public Note get(Long id) {
        Optional<Note> note = repo.findById(id);
        if (note.isEmpty()) throw new RuntimeException("Note not found with ID: " + id);
        return note.get();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<Note> getByClass(Long classId) {
        return repo.findByClassId(classId);
    }

    public List<Note> getBySubject(Long subjectId) {
        return repo.findBySubjectId(subjectId);
    }
}
