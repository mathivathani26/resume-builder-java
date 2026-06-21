package com.resumebuilder.view;

import com.resumebuilder.controller.ResumeController;
import com.resumebuilder.model.Achievement;
import com.resumebuilder.util.UITheme;

import javax.swing.*;
import java.awt.*;

public class AchievementsView extends JFrame {

    private final ResumeController controller = new ResumeController();
    private JTextArea awardsArea, competitionsArea, extraArea;
    private JLabel statusLabel;

    public AchievementsView() {
        initUI();
        loadExisting();
    }

    private void initUI() {
        setTitle("Resume Builder - Achievements");
        setSize(1000, 680);
        setMinimumSize(new Dimension(850, 580));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        SidebarPanel sidebar = new SidebarPanel("achievements");
        sidebar.setNavigationListener(dest -> Navigator.go(this, dest));
        add(sidebar, BorderLayout.WEST);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(UITheme.bg());
        main.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = UITheme.titleLabel("🌟 Achievements");
        JLabel sub = UITheme.bodyLabel("Highlight your awards, competitions, and activities.");
        sub.setForeground(UITheme.muted());
        JPanel hp = new JPanel();
        hp.setLayout(new BoxLayout(hp, BoxLayout.Y_AXIS));
        hp.setBackground(UITheme.bg());
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        hp.add(title); hp.add(Box.createVerticalStrut(4)); hp.add(sub);
        hp.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        main.add(hp, BorderLayout.NORTH);

        JPanel form = UITheme.cardPanel();
        form.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0; c.gridy = 0;
        form.add(UITheme.bodyLabel("Awards & Recognitions"), c);
        awardsArea = UITheme.styledArea(3, 35);
        awardsArea.setToolTipText("e.g., Best Project Award - 2023, Dean's List");
        c.gridx = 1; c.gridy = 0;
        form.add(UITheme.scrollPane(awardsArea), c);

        c.gridx = 0; c.gridy = 1;
        form.add(UITheme.bodyLabel("Competitions & Hackathons"), c);
        competitionsArea = UITheme.styledArea(3, 35);
        competitionsArea.setToolTipText("e.g., Smart India Hackathon 2023 - Finalist");
        c.gridx = 1; c.gridy = 1;
        form.add(UITheme.scrollPane(competitionsArea), c);

        c.gridx = 0; c.gridy = 2;
        form.add(UITheme.bodyLabel("Extra-Curricular Activities"), c);
        extraArea = UITheme.styledArea(3, 35);
        extraArea.setToolTipText("e.g., NSS Volunteer, Chess Club Secretary");
        c.gridx = 1; c.gridy = 2;
        form.add(UITheme.scrollPane(extraArea), c);

        statusLabel = new JLabel(" ");
        statusLabel.setFont(UITheme.FONT_SMALL);
        c.gridx = 0; c.gridy = 3; c.gridwidth = 2;
        form.add(statusLabel, c);

        JButton saveBtn = UITheme.primaryButton("💾 Save Achievements");
        saveBtn.setPreferredSize(new Dimension(210, 40));
        c.gridx = 0; c.gridy = 4; c.gridwidth = 2; c.anchor = GridBagConstraints.CENTER;
        form.add(saveBtn, c);
        saveBtn.addActionListener(e -> save());

        main.add(form, BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);
        UITheme.applyToFrame(this);
    }

    private void loadExisting() {
        Achievement a = controller.getAchievements();
        if (a != null) {
            awardsArea.setText(a.getAwards());
            competitionsArea.setText(a.getCompetitions());
            extraArea.setText(a.getExtraCurricular());
        }
    }

    private void save() {
        ResumeController.Result result = controller.saveAchievements(
                awardsArea.getText(), competitionsArea.getText(), extraArea.getText()
        );
        statusLabel.setForeground(result.success ? UITheme.ACCENT : UITheme.DANGER);
        statusLabel.setText(result.message);
    }
}
