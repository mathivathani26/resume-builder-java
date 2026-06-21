package com.resumebuilder.model;

public class Experience {
    private int id;
    private int userId;
    private String internshipName;
    private String companyName;
    private String duration;
    private String responsibilities;

    public Experience() {}

    public Experience(int userId, String internshipName, String companyName,
                      String duration, String responsibilities) {
        this.userId = userId;
        this.internshipName = internshipName;
        this.companyName = companyName;
        this.duration = duration;
        this.responsibilities = responsibilities;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getInternshipName() { return internshipName; }
    public void setInternshipName(String internshipName) { this.internshipName = internshipName; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public String getResponsibilities() { return responsibilities; }
    public void setResponsibilities(String responsibilities) { this.responsibilities = responsibilities; }
}
