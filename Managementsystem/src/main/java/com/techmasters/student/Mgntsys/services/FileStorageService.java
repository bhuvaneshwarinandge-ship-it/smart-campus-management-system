package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.exceptions.ResourceNotFoundException;
import com.techmasters.student.Mgntsys.models.FileDocument;
import com.techmasters.student.Mgntsys.repositories.FileDocumentRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
public class FileStorageService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    private final FileDocumentRepository repo;

    public FileStorageService(FileDocumentRepository repo) {
        this.repo = repo;
    }

    // UPLOAD
    public FileDocument upload(MultipartFile file, Long userId, String role) throws IOException {

        File folder = new File(uploadDir);
        if (!folder.exists()) folder.mkdirs();

        String filePath = uploadDir + "/" + System.currentTimeMillis() + "_" + file.getOriginalFilename();

        Files.copy(file.getInputStream(), Path.of(filePath), StandardCopyOption.REPLACE_EXISTING);

        FileDocument doc = new FileDocument();
        doc.setUploadedBy(userId);
        doc.setUserRole(role);
        doc.setFileName(file.getOriginalFilename());
        doc.setFileType(file.getContentType());
        doc.setFileSize(file.getSize());
        doc.setFilePath(filePath);

        return repo.save(doc);
    }

    // DOWNLOAD
    public byte[] download(Long fileId) throws IOException {

        FileDocument doc = repo.findById(fileId)
                .orElseThrow(() -> new ResourceNotFoundException("File not found"));

        File file = new File(doc.getFilePath());
        return Files.readAllBytes(file.toPath());
    }

    // LIST BY USER
    public List<FileDocument> getUserFiles(Long userId) {
        return repo.findByUploadedBy(userId);
    }

    // DELETE
    public void deleteFile(Long id) {
        FileDocument doc = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("File not found"));

        File f = new File(doc.getFilePath());
        if (f.exists()) f.delete();

        repo.deleteById(id);
    }
}
