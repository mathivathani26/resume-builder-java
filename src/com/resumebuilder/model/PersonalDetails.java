package com.resumebuilder.model;

public class PersonalDetails {
    private int id;
    private int userId;
    private String fullName;
    private String phone;
    private String email;
    private String address;
    private String linkedin;
    private String github;
    private String objective;
    private byte[] profilePhoto;

    public PersonalDetails() {}

    public PersonalDetails(int userId, String fullName, String phone, String email,
                           String address, String linkedin, String github, String objective) {
        this.userId = userId;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.linkedin = linkedin;
        this.github = github;
        this.objective = objective;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getLinkedin() { return linkedin; }
    public void setLinkedin(String linkedin) { this.linkedin = linkedin; }

    public String getGithub() { return github; }
    public void setGithub(String github) { this.github = github; }

    public String getObjective() { return objective; }
    public void setObjective(String objective) { this.objective = objective; }

    public byte[] getProfilePhoto() { return profilePhoto; }
    public void setProfilePhoto(byte[] profilePhoto) { this.profilePhoto = profilePhoto; }
}
