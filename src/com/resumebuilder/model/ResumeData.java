package com.resumebuilder.model;

import java.util.List;

/**
 * Aggregate model holding all resume data for a user.
 * Used for PDF generation and preview.
 */
public class ResumeData {
    private PersonalDetails personalDetails;
    private Education education;
    private Skills skills;
    private List<Project> projects;
    private List<Experience> experiences;
    private List<Certification> certifications;
    private Achievement achievement;
    private String templateName;

    public ResumeData() {}

    public PersonalDetails getPersonalDetails() { return personalDetails; }
    public void setPersonalDetails(PersonalDetails personalDetails) { this.personalDetails = personalDetails; }

    public Education getEducation() { return education; }
    public void setEducation(Education education) { this.education = education; }

    public Skills getSkills() { return skills; }
    public void setSkills(Skills skills) { this.skills = skills; }

    public List<Project> getProjects() { return projects; }
    public void setProjects(List<Project> projects) { this.projects = projects; }

    public List<Experience> getExperiences() { return experiences; }
    public void setExperiences(List<Experience> experiences) { this.experiences = experiences; }

    public List<Certification> getCertifications() { return certifications; }
    public void setCertifications(List<Certification> certifications) { this.certifications = certifications; }

    public Achievement getAchievement() { return achievement; }
    public void setAchievement(Achievement achievement) { this.achievement = achievement; }

    public String getTemplateName() { return templateName; }
    public void setTemplateName(String templateName) { this.templateName = templateName; }
}
