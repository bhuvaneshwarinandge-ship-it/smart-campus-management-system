package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByClassId(Long classId);
    List<Note> findBySubjectId(Long subjectId);
}
