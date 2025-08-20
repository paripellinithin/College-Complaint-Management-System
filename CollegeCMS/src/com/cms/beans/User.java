package com.cms.beans;

public class User {
    private int id;
    private String name;
    private String rollno;
    private String branchSection;
    private String email;
    private String role;

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRollno() { return rollno; }
    public void setRollno(String rollno) { this.rollno = rollno; }
    public String getBranchSection() { return branchSection; }
    public void setBranchSection(String branchSection) { this.branchSection = branchSection; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}