package com.resumebuilder.model;

public class Achievement {
    private int id;
    private int userId;
    private String awards;
    private String competitions;
    private String extraCurricular;

    public Achievement() {}

    public Achievement(int userId, String awards, String competitions, String extraCurricular) {
        this.userId = userId;
        this.awards = awards;
        this.competitions = competitions;
        this.extraCurricular = extraCurricular;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getAwards() { return awards; }
    public void setAwards(String awards) { this.awards = awards; }

    public String getCompetitions() { return competitions; }
    public void setCompetitions(String competitions) { this.competitions = competitions; }

    public String getExtraCurricular() { return extraCurricular; }
    public void setExtraCurricular(String extraCurricular) { this.extraCurricular = extraCurricular; }
}
