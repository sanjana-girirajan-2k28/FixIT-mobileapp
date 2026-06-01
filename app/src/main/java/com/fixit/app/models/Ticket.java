package com.fixit.app.models;

public class Ticket {
    public String id;
    public String userId;
    public String category;
    public String issue;
    public String description;
    public String deviceType;
    public String status; // pending, in-progress, resolved
    public long createdAt;

    public Ticket() {}

    public Ticket(String userId, String category, String issue, String description, String deviceType) {
        this.userId = userId;
        this.category = category;
        this.issue = issue;
        this.description = description;
        this.deviceType = deviceType;
        this.status = "pending";
        this.createdAt = System.currentTimeMillis();
    }
}
