package com.techmasters.student.Mgntsys.dtos;

public class MessageRequest {

    private Long senderId;
    private Long receiverId;
    private String senderRole;
    private String receiverRole;
    private String content;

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
}
