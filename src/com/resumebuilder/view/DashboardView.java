package com.resumebuilder.view;

import com.resumebuilder.controller.ResumeController;
import com.resumebuilder.util.SessionManager;
import com.resumebuilder.util.UITheme;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DashboardView extends JFrame {

    private final ResumeController resumeController = new ResumeController();

    public DashboardView() {
        initUI();
    }

    private void initUI() {
        setTitle("Resume Builder - Dashboard");
        setSize(1100, 700);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        SidebarPanel sidebar = new SidebarPanel("dashboard");
        sidebar.setNavigationListener(dest -> Navigator.go(this, dest));
        add(sidebar, BorderLayout.WEST);

        JPanel main = new JPanel();
        main.setLayout(new BorderLayout());
        main.setBackground(UITheme.bg());
        main.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        String username = SessionManager.getInstance().isLoggedIn()
                ? SessionManager.getInstance().getCurrentUser().getUsername() : "User";

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UITheme.bg());
        JLabel welcome = UITheme.titleLabel("Welcome back, " + username + "! 👋");
        JLabel sub = UITheme.bodyLabel("Here's an overview of your resume profile.");
        sub.setForeground(UITheme.muted());
        JPanel headerText = new JPanel();
        headerText.setLayout(new BoxLayout(headerText, BoxLayout.Y_AXIS));
        headerText.setBackground(UITheme.bg());
        welcome.setAlignmentX(Component.LEFT_ALIGNMENT);
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        headerText.add(welcome);
        headerText.add(Box.createVerticalStrut(4));
        headerText.add(sub);
        header.add(headerText, BorderLayout.WEST);
        main.add(header, BorderLayout.NORTH);

        // Stats cards
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 16, 0));
        statsPanel.setBackground(UITheme.bg());
        statsPanel.setBorder(BorderFactory.createEmptyBorder(25, 0, 25, 0));

        int projectCount = resumeController.getProjects().size();
        int expCount = resumeController.getExperiences().size();
        int certCount = resumeController.getCertifications().size();
        int resumeCount = resumeController.getSavedResumes().size();

        statsPanel.add(statCard("📁 Projects", String.valueOf(projectCount), UITheme.PRIMARY));
        statsPanel.add(statCard("💼 Experience", String.valueOf(expCount), UITheme.ACCENT));
        statsPanel.add(statCard("🏆 Certifications", String.valueOf(certCount), UITheme.WARNING));
        statsPanel.add(statCard("📄 Resumes Generated", String.valueOf(resumeCount), new Color(124, 58, 237)));

        // Center content with stats + quick actions
        JPanel centerWrap = new JPanel();
        centerWrap.setLayout(new BoxLayout(centerWrap, BoxLayout.Y_AXIS));
        centerWrap.setBackground(UITheme.bg());
        centerWrap.add(statsPanel);

        JLabel quickTitle = UITheme.headingLabel("Quick Actions");
        quickTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        quickTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 12, 0));
        centerWrap.add(quickTitle);

        JPanel actionsPanel = new JPanel(new GridLayout(2, 3, 16, 16));
        actionsPanel.setBackground(UITheme.bg());
        actionsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        actionsPanel.setMaximumSize(new Dimension(900, 220));

        actionsPanel.add(actionButton("👤 Personal Details", "personal"));
        actionsPanel.add(actionButton("🎓 Education", "education"));
        actionsPanel.add(actionButton("💡 Skills", "skills"));
        actionsPanel.add(actionButton("📁 Projects", "projects"));
        actionsPanel.add(actionButton("🎨 Choose Template", "templates"));
        actionsPanel.add(actionButton("📂 My Resumes", "myresumes"));

        centerWrap.add(actionsPanel);
        main.add(centerWrap, BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);
        UITheme.applyToFrame(this);
    }

    private JPanel statCard(String title, String value, Color accent) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(UITheme.card());
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, accent),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)
        ));

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setForeground(UITheme.text());

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(UITheme.FONT_SMALL);
        titleLabel.setForeground(UITheme.muted());

        panel.add(valueLabel);
        panel.add(Box.createVerticalStrut(4));
        panel.add(titleLabel);
        return panel;
    }

    private JButton actionButton(String label, String dest) {
        JButton btn = new JButton(label);
        btn.setFont(UITheme.FONT_BODY);
        btn.setBackground(UITheme.card());
        btn.setForeground(UITheme.text());
        btn.setBorder(BorderFactory.createLineBorder(UITheme.border(), 1));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.addActionListener(e -> Navigator.go(this, dest));
        return btn;
    }
}
