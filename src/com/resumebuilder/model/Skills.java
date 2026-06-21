package com.resumebuilder.model;

public class Skills {
    private int id;
    private int userId;
    private String technicalSkills;
    private String programmingLanguages;
    private String toolsTechnologies;

    public Skills() {}

    public Skills(int userId, String technicalSkills, String programmingLanguages, String toolsTechnologies) {
        this.userId = userId;
        this.technicalSkills = technicalSkills;
        this.programmingLanguages = programmingLanguages;
        this.toolsTechnologies = toolsTechnologies;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getTechnicalSkills() { return technicalSkills; }
    public void setTechnicalSkills(String technicalSkills) { this.technicalSkills = technicalSkills; }

    public String getProgrammingLanguages() { return programmingLanguages; }
    public void setProgrammingLanguages(String programmingLanguages) { this.programmingLanguages = programmingLanguages; }

    public String getToolsTechnologies() { return toolsTechnologies; }
    public void setToolsTechnologies(String toolsTechnologies) { this.toolsTechnologies = toolsTechnologies; }
}
