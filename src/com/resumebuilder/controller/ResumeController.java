package com.resumebuilder.controller;

import com.resumebuilder.database.ResumeDAO;
import com.resumebuilder.model.*;
import com.resumebuilder.util.PDFGenerator;
import com.resumebuilder.util.SessionManager;
import com.resumebuilder.util.ValidationUtil;

import java.io.File;
import java.util.List;

/**
 * Controller handling all resume-section CRUD operations and PDF generation.
 * Mediates between View layer and ResumeDAO (Model/Database layer).
 */
public class ResumeController {

    private final ResumeDAO resumeDAO;

    public ResumeController() {
        this.resumeDAO = new ResumeDAO();
    }

    public static class Result {
        public final boolean success;
        public final String message;
        public Result(boolean success, String message) {
            this.success = success;
            this.message = message;
        }
    }

    private int uid() {
        return SessionManager.getInstance().getUserId();
    }

    // ── Personal Details ──────────────────────────

    public Result savePersonalDetails(String name, String phone, String email, String address,
                                       String linkedin, String github, String objective, byte[] photo) {
        if (!ValidationUtil.isNotEmpty(name)) return new Result(false, "Full name is required.");
        if (!ValidationUtil.isValidEmail(email)) return new Result(false, "Please enter a valid email.");
        if (!ValidationUtil.isValidPhone(phone)) return new Result(false, "Please enter a valid 10-digit phone number.");
        if (!ValidationUtil.isValidUrl(linkedin)) return new Result(false, "Please enter a valid LinkedIn URL.");
        if (!ValidationUtil.isValidUrl(github)) return new Result(false, "Please enter a valid GitHub URL.");

        PersonalDetails pd = new PersonalDetails(uid(), name.trim(), phone.trim(), email.trim(),
                address.trim(), linkedin.trim(), github.trim(), objective.trim());
        pd.setProfilePhoto(photo);

        boolean ok = resumeDAO.savePersonalDetails(pd);
        return ok ? new Result(true, "Personal details saved!") : new Result(false, "Failed to save personal details.");
    }

    public PersonalDetails getPersonalDetails() {
        return resumeDAO.getPersonalDetails(uid());
    }

    // ── Education ──────────────────────────

    public Result saveEducation(String degree, String college, String university, String cgpa, String year) {
        if (!ValidationUtil.isNotEmpty(degree)) return new Result(false, "Degree is required.");
        if (!ValidationUtil.isNotEmpty(college)) return new Result(false, "College name is required.");
        if (!ValidationUtil.isValidCGPA(cgpa)) return new Result(false, "Please enter a valid CGPA (0-10) or percentage (0-100).");
        if (!ValidationUtil.isValidYear(year)) return new Result(false, "Please enter a valid year (1990-2035).");

        Education edu = new Education(uid(), degree.trim(), college.trim(), university.trim(), cgpa.trim(), year.trim());
        boolean ok = resumeDAO.saveEducation(edu);
        return ok ? new Result(true, "Education details saved!") : new Result(false, "Failed to save education.");
    }

    public Education getEducation() {
        return resumeDAO.getEducation(uid());
    }

    // ── Skills ──────────────────────────

    public Result saveSkills(String technical, String programming, String tools) {
        if (!ValidationUtil.isNotEmpty(programming)) return new Result(false, "Please enter at least one programming language.");
        Skills skills = new Skills(uid(), technical.trim(), programming.trim(), tools.trim());
        boolean ok = resumeDAO.saveSkills(skills);
        return ok ? new Result(true, "Skills saved!") : new Result(false, "Failed to save skills.");
    }

    public Skills getSkills() {
        return resumeDAO.getSkills(uid());
    }

    // ── Projects ──────────────────────────

    public Result addProject(String title, String description, String technologies, String duration) {
        if (!ValidationUtil.isNotEmpty(title)) return new Result(false, "Project title is required.");
        if (!ValidationUtil.isNotEmpty(description)) return new Result(false, "Project description is required.");

        Project p = new Project(uid(), title.trim(), description.trim(), technologies.trim(), duration.trim());
        boolean ok = resumeDAO.saveProject(p);
        return ok ? new Result(true, "Project added!") : new Result(false, "Failed to add project.");
    }

    public List<Project> getProjects() {
        return resumeDAO.getProjects(uid());
    }

    public boolean deleteProject(int id) {
        return resumeDAO.deleteProject(id);
    }

    // ── Experience ──────────────────────────

    public Result addExperience(String internshipName, String company, String duration, String responsibilities) {
        if (!ValidationUtil.isNotEmpty(internshipName)) return new Result(false, "Internship/Role name is required.");
        if (!ValidationUtil.isNotEmpty(company)) return new Result(false, "Company name is required.");

        Experience exp = new Experience(uid(), internshipName.trim(), company.trim(), duration.trim(), responsibilities.trim());
        boolean ok = resumeDAO.saveExperience(exp);
        return ok ? new Result(true, "Experience added!") : new Result(false, "Failed to add experience.");
    }

    public List<Experience> getExperiences() {
        return resumeDAO.getExperiences(uid());
    }

    public boolean deleteExperience(int id) {
        return resumeDAO.deleteExperience(id);
    }

    // ── Certifications ──────────────────────────

    public Result addCertification(String name, String organization, String year) {
        if (!ValidationUtil.isNotEmpty(name)) return new Result(false, "Certification name is required.");
        if (!ValidationUtil.isValidYear(year)) return new Result(false, "Please enter a valid year.");

        Certification c = new Certification(uid(), name.trim(), organization.trim(), year.trim());
        boolean ok = resumeDAO.saveCertification(c);
        return ok ? new Result(true, "Certification added!") : new Result(false, "Failed to add certification.");
    }

    public List<Certification> getCertifications() {
        return resumeDAO.getCertifications(uid());
    }

    public boolean deleteCertification(int id) {
        return resumeDAO.deleteCertification(id);
    }

    // ── Achievements ──────────────────────────

    public Result saveAchievements(String awards, String competitions, String extraCurricular) {
        Achievement a = new Achievement(uid(), awards.trim(), competitions.trim(), extraCurricular.trim());
        boolean ok = resumeDAO.saveAchievements(a);
        return ok ? new Result(true, "Achievements saved!") : new Result(false, "Failed to save achievements.");
    }

    public Achievement getAchievements() {
        return resumeDAO.getAchievements(uid());
    }

    // ── Aggregate Resume Data ──────────────────────────

    public ResumeData buildResumeData(String templateName) {
        ResumeData data = new ResumeData();
        data.setPersonalDetails(getPersonalDetails());
        data.setEducation(getEducation());
        data.setSkills(getSkills());
        data.setProjects(getProjects());
        data.setExperiences(getExperiences());
        data.setCertifications(getCertifications());
        data.setAchievement(getAchievements());
        data.setTemplateName(templateName);
        return data;
    }

    // ── PDF Generation ──────────────────────────

    public Result generatePDF(String templateName, String outputDir, String fileName) {
        ResumeData data = buildResumeData(templateName);
        if (data.getPersonalDetails() == null) {
            return new Result(false, "Please fill in your Personal Details first.");
        }

        File dir = new File(outputDir);
        if (!dir.exists()) dir.mkdirs();

        String fullPath = outputDir + File.separator + fileName;
        boolean ok = PDFGenerator.generatePDF(data, fullPath);

        if (ok) {
            resumeDAO.saveResumeMeta(uid(), templateName, fullPath);
            return new Result(true, fullPath);
        }
        return new Result(false, "PDF generation failed. Please check console for details.");
    }

    public List<String[]> getSavedResumes() {
        return resumeDAO.getSavedResumes(uid());
    }

    public boolean deleteResume(int resumeId, String pdfPath) {
        boolean dbOk = resumeDAO.deleteResumeMeta(resumeId);
        File f = new File(pdfPath);
        if (f.exists()) f.delete();
        return dbOk;
    }
}
