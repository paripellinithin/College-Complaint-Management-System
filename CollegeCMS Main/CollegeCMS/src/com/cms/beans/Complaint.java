package com.cms.beans;

import java.sql.Timestamp;

public class Complaint {
    private int id;
    private int userId;
    private String userName; // To display the student's name
    private String category;
    private String title;
    private String description;
    private String status;
    private String remarks;
    private Timestamp complaintDate;

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    public Timestamp getComplaintDate() { return complaintDate; }
    public void setComplaintDate(Timestamp complaintDate) { this.complaintDate = complaintDate; }
}