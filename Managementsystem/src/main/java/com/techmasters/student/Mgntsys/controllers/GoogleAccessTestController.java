package com.techmasters.student.Mgntsys.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techmasters.student.Mgntsys.services.GoogleSheetsService;

@RestController
@RequestMapping("/google/test")
public class GoogleAccessTestController {

    private final GoogleSheetsService sheetsService;

    public GoogleAccessTestController(GoogleSheetsService sheetsService) {
        this.sheetsService = sheetsService;
    }

    @GetMapping("/permissions")
    public String checkPermissions() throws Exception {
        var creds = sheetsService.getDriveService(sheetsService.loadCredentials());
        var files = creds.files().list().setPageSize(5).setFields("files(id,name)").execute();
        StringBuilder sb = new StringBuilder("Accessible Files:\n");
        files.getFiles().forEach(f -> sb.append(f.getName()).append(" - ").append(f.getId()).append("\n"));
        return sb.toString();
    }
}

