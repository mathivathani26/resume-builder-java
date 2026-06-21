package com.resumebuilder.model;

public class Project {
    private int id;
    private int userId;
    private String projectTitle;
    private String description;
    private String technologies;
    private String duration;

    public Project() {}

    public Project(int userId, String projectTitle, String description,
                   String technologies, String duration) {
        this.userId = userId;
        this.projectTitle = projectTitle;
        this.description = description;
        this.technologies = technologies;
        this.duration = duration;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getProjectTitle() { return projectTitle; }
    public void setProjectTitle(String projectTitle) { this.projectTitle = projectTitle; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTechnologies() { return technologies; }
    public void setTechnologies(String technologies) { this.technologies = technologies; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
}
