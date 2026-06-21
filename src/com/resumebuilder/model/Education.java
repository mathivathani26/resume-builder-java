package com.resumebuilder.model;

public class Education {
    private int id;
    private int userId;
    private String degree;
    private String college;
    private String university;
    private String cgpa;
    private String yearOfPassing;

    public Education() {}

    public Education(int userId, String degree, String college, String university,
                     String cgpa, String yearOfPassing) {
        this.userId = userId;
        this.degree = degree;
        this.college = college;
        this.university = university;
        this.cgpa = cgpa;
        this.yearOfPassing = yearOfPassing;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }

    public String getCollege() { return college; }
    public void setCollege(String college) { this.college = college; }

    public String getUniversity() { return university; }
    public void setUniversity(String university) { this.university = university; }

    public String getCgpa() { return cgpa; }
    public void setCgpa(String cgpa) { this.cgpa = cgpa; }

    public String getYearOfPassing() { return yearOfPassing; }
    public void setYearOfPassing(String yearOfPassing) { this.yearOfPassing = yearOfPassing; }
}
