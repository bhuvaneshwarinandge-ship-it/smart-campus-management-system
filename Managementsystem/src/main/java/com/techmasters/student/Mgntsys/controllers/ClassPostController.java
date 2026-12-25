package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.ClassPost;
import com.techmasters.student.Mgntsys.services.ClassPostService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/class-posts")
@CrossOrigin(origins = "http://localhost:3000")
public class ClassPostController {

    private final ClassPostService service;

    public ClassPostController(ClassPostService service) {
        this.service = service;
    }

    @GetMapping("/by-class/{classId}")
    public List<ClassPost> getPosts(@PathVariable Long classId) {
        return service.getPosts(classId);
    }

    @PostMapping("/create")
    public ClassPost create(@RequestBody ClassPost post) {
        return service.create(post);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
