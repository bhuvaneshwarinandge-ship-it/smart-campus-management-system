package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.FileDocument;
import com.techmasters.student.Mgntsys.services.FileStorageService;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/files")
public class FileController {

    private final FileStorageService service;

    public FileController(FileStorageService service) {
        this.service = service;
    }

    @PostMapping("/upload")
    public FileDocument upload(@RequestParam("file") MultipartFile file,
                               @RequestParam Long userId,
                               @RequestParam String role) throws IOException {

        return service.upload(file, userId, role);
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> download(@PathVariable Long id) throws IOException {

        byte[] data = service.download(id);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=file")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(data);
    }

    @GetMapping("/user/{userId}")
    public List<FileDocument> getUserFiles(@PathVariable Long userId) {
        return service.getUserFiles(userId);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteFile(id);
        return "File deleted: " + id;
    }
}
