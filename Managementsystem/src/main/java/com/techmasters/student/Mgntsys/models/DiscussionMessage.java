package com.techmasters.student.Mgntsys.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "discussions")
public class DiscussionMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long classId;
    private Long senderId; 
    private String senderName;

    @Column(nullable = false)
    private String message;

    private LocalDateTime timestamp = LocalDateTime.now();

    @Column(nullable = false)
    private Boolean active = true;

    public DiscussionMessage() {}

    public DiscussionMessage(Long classId, Long senderId, String senderName, String message) {
        this.classId = classId;
        this.senderId = senderId;
        this.senderName = senderName;
        this.message = message;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public Long getClassId() { return classId; }
    public void setClassId(Long classId) { this.classId = classId; }
    public Long getSenderId() { return senderId; }
    public void setSenderId(Long senderId) { this.senderId = senderId; }
    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}
