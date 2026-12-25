package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.FileDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FileDocumentRepository extends JpaRepository<FileDocument, Long> {

    List<FileDocument> findByUploadedBy(Long userId);

    List<FileDocument> findByUserRole(String userRole);
}