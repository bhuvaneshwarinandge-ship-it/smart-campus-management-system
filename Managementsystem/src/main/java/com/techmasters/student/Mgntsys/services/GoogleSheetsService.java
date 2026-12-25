package com.techmasters.student.Mgntsys.services;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.DriveScopes;
import com.google.api.services.drive.model.File;
import com.google.api.services.drive.model.Permission;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.SheetsScopes;
import com.google.api.services.sheets.v4.model.Spreadsheet;
import com.google.api.services.sheets.v4.model.SpreadsheetProperties;
import com.google.api.services.sheets.v4.model.ValueRange;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.time.LocalDate;
import java.util.*;

@Service
public class GoogleSheetsService {

    private static final Logger logger = LoggerFactory.getLogger(GoogleSheetsService.class);

    @Value("${google.sheets.credentials.path}")
    private String credentialsPath;

    @Value("${google.sheets.application.name}")
    private String applicationName;

    @Value("${google.sheets.drive.folder.id}")
    private String folderId;

    // ✅ Load Google Service Account credentials
    public GoogleCredentials loadCredentials() throws IOException {
        logger.info("Attempting to load Google credentials from path: {}", credentialsPath);
        
        // 1. Try to load as a classpath resource (standard for Spring Boot JAR)
        try (InputStream stream = new ClassPathResource(credentialsPath).getInputStream()) {
            return GoogleCredentials.fromStream(stream)
                    .createScoped(Set.of(
                            SheetsScopes.SPREADSHEETS,
                            DriveScopes.DRIVE_FILE,
                            DriveScopes.DRIVE // Required for move and share operations
                    ));
        } catch (IOException e) {
            // 2. If classpath fails, re-throw a descriptive error
            logger.error("Failed to load credentials from classpath resource: {}. Please ensure the file exists in src/main/resources/{}", credentialsPath, credentialsPath);
            throw new IOException("Failed to load Google credentials. Check the 'google.sheets.credentials.path' property and file location.", e);
        }
    }

    // ✅ Initialize Sheets API (made private, as it's an internal utility)
    private Sheets getSheetsService(GoogleCredentials credentials)
            throws IOException, GeneralSecurityException {
        return new Sheets.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                GsonFactory.getDefaultInstance(),
                new HttpCredentialsAdapter(credentials)
        ).setApplicationName(applicationName).build();
    }

    // ✅ Initialize Drive API (made private, but public for the Test Controller)
    public Drive getDriveService(GoogleCredentials credentials)
            throws IOException, GeneralSecurityException {
        return new Drive.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                GsonFactory.getDefaultInstance(),
                new HttpCredentialsAdapter(credentials)
        ).setApplicationName(applicationName).build();
    }

    // ✅ Create and share a new Sheet in your shared folder
    public String createSheet(String facultyName, String facultyEmail)
            throws IOException, GeneralSecurityException {

        GoogleCredentials credentials = loadCredentials();
        Sheets sheetsService = getSheetsService(credentials);
        Drive driveService = getDriveService(credentials);

        // 1️⃣ Create sheet directly in service account’s Drive
        Spreadsheet spreadsheet = new Spreadsheet()
                .setProperties(new SpreadsheetProperties()
                        .setTitle("Attendance - " + facultyName));

        Spreadsheet created = sheetsService.spreadsheets().create(spreadsheet).execute();
        String spreadsheetId = created.getSpreadsheetId();
        logger.info("✅ Created Sheet ID: {}", spreadsheetId);

        // 2️⃣ Move it into shared folder
        if (folderId != null && !folderId.isBlank()) {
            try {
                // Remove it from the root 'parents' and add it to the shared folder
                File file = driveService.files().get(spreadsheetId)
                        .setFields("parents")
                        .execute();
                String rootId = file.getParents().stream().findFirst().orElse(null);

                driveService.files().update(spreadsheetId, new File())
                        .setRemoveParents(rootId)
                        .setAddParents(folderId)
                        .setFields("id, parents")
                        .execute();
                logger.info("✅ Moved sheet {} to shared folder: {}", spreadsheetId, folderId);
            } catch (Exception e) {
                logger.warn("⚠️ Could not move sheet {} to folder {}. Check folder permissions or folderId in config. Error: {}", spreadsheetId, folderId, e.getMessage());
            }
        } else {
            logger.warn("⚠️ folderId is not configured. Skipping move operation.");
        }


        // 3️⃣ Add header row
        ValueRange header = new ValueRange().setValues(List.of(
                List.of("Student ID", "Date", "Status", "Remarks")
        ));
        sheetsService.spreadsheets().values()
                .update(spreadsheetId, "Sheet1!A1:D1", header)
                .setValueInputOption("RAW")
                .execute();
        logger.info("✅ Added header row to sheet: {}", spreadsheetId);

        // 4️⃣ Share with faculty
        try {
            Permission permission = new Permission()
                    .setType("user")
                    .setRole("writer")
                    .setEmailAddress(facultyEmail);

            driveService.permissions()
                    .create(spreadsheetId, permission)
                    .setSendNotificationEmail(false)
                    .execute();

            logger.info("✅ Shared sheet {} with faculty: {}", spreadsheetId, facultyEmail);
        } catch (Exception e) {
            logger.warn("⚠️ Could not share sheet {} with faculty {}. Error: {}", spreadsheetId, facultyEmail, e.getMessage());
        }

        return spreadsheetId;
    }


    // ✅ Read attendance data from Google Sheet
    public List<Map<String, String>> readAttendanceData(String sheetId)
            throws IOException, GeneralSecurityException {

        Sheets service = getSheetsService(loadCredentials());
        ValueRange response = service.spreadsheets().values()
                .get(sheetId, "Sheet1!A2:D")
                .execute();

        List<List<Object>> rows = response.getValues();
        if (rows == null || rows.isEmpty()) {
            logger.info("No attendance data found in sheet: {}", sheetId);
            return Collections.emptyList();
        }

        List<Map<String, String>> data = new ArrayList<>();
        for (List<Object> row : rows) {
            Map<String, String> record = new HashMap<>();
            record.put("studentId", row.size() > 0 ? row.get(0).toString() : "");
            record.put("date", row.size() > 1 ? row.get(1).toString() : "");
            record.put("status", row.size() > 2 ? row.get(2).toString() : "");
            record.put("remarks", row.size() > 3 ? row.get(3).toString() : "");
            data.add(record);
        }
        logger.info("Read {} attendance records from sheet: {}", data.size(), sheetId);
        return data;
    }

    // ✅ Append attendance row to Google Sheet
    public void writeAttendanceRow(String sheetId, Long studentId, LocalDate date, String status, String remarks)
            throws IOException, GeneralSecurityException {
        Sheets service = getSheetsService(loadCredentials());
        ValueRange row = new ValueRange().setValues(List.of(
                List.of(studentId, date.toString(), status, remarks)
        ));
        service.spreadsheets().values()
                .append(sheetId, "Sheet1", row)
                .setValueInputOption("USER_ENTERED")
                .execute();
        logger.debug("Wrote attendance row for Student ID {} to sheet {}", studentId, sheetId);
    }
}