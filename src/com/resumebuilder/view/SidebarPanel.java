package com.resumebuilder.view;

import com.resumebuilder.util.SessionManager;
import com.resumebuilder.util.UITheme;

import javax.swing.*;
import java.awt.*;

/**
 * Reusable sidebar navigation panel shown on all main app screens.
 */
public class SidebarPanel extends JPanel {

    public interface NavigationListener {
        void onNavigate(String destination);
    }

    private NavigationListener listener;

    public SidebarPanel(String activeItem) {
        setPreferredSize(new Dimension(220, 0));
        setBackground(new Color(30, 41, 59)); // Dark sidebar regardless of theme
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        // Logo
        JLabel logo = new JLabel("  📄 ResumeBuilder");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        logo.setBorder(BorderFactory.createEmptyBorder(0, 10, 25, 0));
        add(logo);

        String userLabel = SessionManager.getInstance().isLoggedIn()
                ? SessionManager.getInstance().getCurrentUser().getUsername() : "Guest";
        JLabel userTag = new JLabel("  👤 " + userLabel);
        userTag.setFont(UITheme.FONT_SMALL);
        userTag.setForeground(new Color(148, 163, 184));
        userTag.setAlignmentX(Component.LEFT_ALIGNMENT);
        userTag.setBorder(BorderFactory.createEmptyBorder(0, 10, 20, 0));
        add(userTag);

        String[][] items = {
            {"Dashboard", "dashboard"},
            {"Personal Details", "personal"},
            {"Education", "education"},
            {"Skills", "skills"},
            {"Projects", "projects"},
            {"Experience", "experience"},
            {"Certifications", "certifications"},
            {"Achievements", "achievements"},
            {"Templates & Preview", "templates"},
            {"My Resumes", "myresumes"},
            {"Edit Profile", "profile"},
        };

        for (String[] item : items) {
            add(navButton(item[0], item[1], item[1].equals(activeItem)));
        }

        add(Box.createVerticalGlue());

        JButton darkModeBtn = new JButton(UITheme.isDarkMode() ? "☀ Light Mode" : "🌙 Dark Mode");
        styleNavButton(darkModeBtn, false);
        darkModeBtn.addActionListener(e -> {
            UITheme.setDarkMode(!UITheme.isDarkMode());
            if (listener != null) listener.onNavigate("__refresh__");
        });
        add(darkModeBtn);

        JButton logoutBtn = new JButton("🚪 Logout");
        styleNavButton(logoutBtn, false);
        logoutBtn.setForeground(new Color(252, 165, 165));
        logoutBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?",
                    "Confirm Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION && listener != null) {
                listener.onNavigate("logout");
            }
        });
        add(logoutBtn);
    }

    private JButton navButton(String label, String dest, boolean active) {
        JButton btn = new JButton("  " + label);
        styleNavButton(btn, active);
        btn.addActionListener(e -> {
            if (listener != null) listener.onNavigate(dest);
        });
        return btn;
    }

    private void styleNavButton(JButton btn, boolean active) {
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(220, 38));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setFont(UITheme.FONT_BODY);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        if (active) {
            btn.setBackground(UITheme.PRIMARY);
            btn.setForeground(Color.WHITE);
        } else {
            btn.setBackground(new Color(30, 41, 59));
            btn.setForeground(new Color(203, 213, 225));
        }
        btn.setOpaque(true);
    }

    public void setNavigationListener(NavigationListener listener) {
        this.listener = listener;
    }
}
