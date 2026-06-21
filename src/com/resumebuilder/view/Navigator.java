package com.resumebuilder.view;

import javax.swing.*;

/**
 * Helper to centralize navigation between main app screens from the sidebar.
 */
public class Navigator {

    public static void go(JFrame current, String destination) {
        JFrame next = null;
        switch (destination) {
            case "dashboard": next = new DashboardView(); break;
            case "personal": next = new PersonalDetailsView(); break;
            case "education": next = new EducationView(); break;
            case "skills": next = new SkillsView(); break;
            case "projects": next = new ProjectsView(); break;
            case "experience": next = new ExperienceView(); break;
            case "certifications": next = new CertificationsView(); break;
            case "achievements": next = new AchievementsView(); break;
            case "templates": next = new TemplateSelectionView(); break;
            case "myresumes": next = new MyResumesView(); break;
            case "profile": next = new EditProfileView(); break;
            case "logout":
                new LoginView().setVisible(true);
                current.dispose();
                return;
            case "__refresh__":
                // Reload current screen to apply theme change
                next = recreate(current);
                break;
            default: return;
        }
        if (next != null) {
            next.setVisible(true);
            current.dispose();
        }
    }

    private static JFrame recreate(JFrame current) {
        String className = current.getClass().getSimpleName();
        switch (className) {
            case "DashboardView": return new DashboardView();
            case "PersonalDetailsView": return new PersonalDetailsView();
            case "EducationView": return new EducationView();
            case "SkillsView": return new SkillsView();
            case "ProjectsView": return new ProjectsView();
            case "ExperienceView": return new ExperienceView();
            case "CertificationsView": return new CertificationsView();
            case "AchievementsView": return new AchievementsView();
            case "TemplateSelectionView": return new TemplateSelectionView();
            case "MyResumesView": return new MyResumesView();
            case "EditProfileView": return new EditProfileView();
            default: return new DashboardView();
        }
    }
}
