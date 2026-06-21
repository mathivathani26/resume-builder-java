package com.resumebuilder.model;

public class Certification {
    private int id;
    private int userId;
    private String certificationName;
    private String organization;
    private String year;

    public Certification() {}

    public Certification(int userId, String certificationName, String organization, String year) {
        this.userId = userId;
        this.certificationName = certificationName;
        this.organization = organization;
        this.year = year;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getCertificationName() { return certificationName; }
    public void setCertificationName(String certificationName) { this.certificationName = certificationName; }

    public String getOrganization() { return organization; }
    public void setOrganization(String organization) { this.organization = organization; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }
}
