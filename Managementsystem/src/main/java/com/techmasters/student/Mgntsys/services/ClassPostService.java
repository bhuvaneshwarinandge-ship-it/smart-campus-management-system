package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.ClassPost;
import com.techmasters.student.Mgntsys.repositories.ClassPostRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClassPostService {

    private final ClassPostRepository repo;

    public ClassPostService(ClassPostRepository repo) {
        this.repo = repo;
    }

    public List<ClassPost> getPosts(Long classId) {
        return repo.findByClassIdOrderByCreatedAtDesc(classId);
    }

    public ClassPost create(ClassPost post) {
        post.setCreatedAt(LocalDateTime.now());
        return repo.save(post);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
