package com.techmasters.student.Mgntsys.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long senderId;

    @Column(nullable = false)
    private Long receiverId;

    @Column(nullable = false)
    private String senderRole; // STUDENT / FACULTY / PARENT / ADMIN

    @Column(nullable = false)
    private String receiverRole;

    @Column(nullable = false, length = 1000)
    private String content;

    private Boolean seen = false;

    private LocalDateTime sentAt = LocalDateTime.now();

    public Message() {}

    public Message(Long id, Long senderId, Long receiverId, String senderRole, String receiverRole,
                   String content, Boolean seen, LocalDateTime sentAt) {

        this.id = id;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.senderRole = senderRole;
        this.receiverRole = receiverRole;
        this.content = content;
        this.seen = seen;
        this.sentAt = sentAt;
    }

    // GETTERS & SETTERS
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getSenderId() { return senderId; }
    public void setSenderId(Long senderId) { this.senderId = senderId; }

    public Long getReceiverId() { return receiverId; }
    public void setReceiverId(Long receiverId) { this.receiverId = receiverId; }

    public String getSenderRole() { return senderRole; }
    public void setSenderRole(String senderRole) { this.senderRole = senderRole; }

    public String getReceiverRole() { return receiverRole; }
    public void setReceiverRole(String receiverRole) { this.receiverRole = receiverRole; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Boolean getSeen() { return seen; }
    public void setSeen(Boolean seen) { this.seen = seen; }

    public LocalDateTime getSentAt() { return sentAt; }
    public void setSentAt(LocalDateTime sentAt) { this.sentAt = sentAt; }
}
