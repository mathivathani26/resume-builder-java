package com.resumebuilder.view;

import com.resumebuilder.controller.ResumeController;
import com.resumebuilder.model.Skills;
import com.resumebuilder.util.UITheme;

import javax.swing.*;
import java.awt.*;

public class SkillsView extends JFrame {

    private final ResumeController controller = new ResumeController();
    private JTextArea technicalArea, programmingArea, toolsArea;
    private JLabel statusLabel;

    public SkillsView() {
        initUI();
        loadExisting();
    }

    private void initUI() {
        setTitle("Resume Builder - Skills");
        setSize(1000, 650);
        setMinimumSize(new Dimension(850, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        SidebarPanel sidebar = new SidebarPanel("skills");
        sidebar.setNavigationListener(dest -> Navigator.go(this, dest));
        add(sidebar, BorderLayout.WEST);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(UITheme.bg());
        main.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = UITheme.titleLabel("💡 Skills");
        JLabel sub = UITheme.bodyLabel("List your skills separated by commas (e.g., Java, Python, MySQL).");
        sub.setForeground(UITheme.muted());
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(UITheme.bg());
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        headerPanel.add(title);
        headerPanel.add(Box.createVerticalStrut(4));
        headerPanel.add(sub);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        main.add(headerPanel, BorderLayout.NORTH);

        JPanel form = UITheme.cardPanel();
        form.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0; c.gridy = 0;
        form.add(UITheme.bodyLabel("Programming Languages *"), c);
        programmingArea = UITheme.styledArea(2, 35);
        c.gridx = 1; c.gridy = 0;
        form.add(UITheme.scrollPane(programmingArea), c);

        c.gridx = 0; c.gridy = 1;
        form.add(UITheme.bodyLabel("Technical Skills"), c);
        technicalArea = UITheme.styledArea(3, 35);
        c.gridx = 1; c.gridy = 1;
        form.add(UITheme.scrollPane(technicalArea), c);

        c.gridx = 0; c.gridy = 2;
        form.add(UITheme.bodyLabel("Tools & Technologies"), c);
        toolsArea = UITheme.styledArea(3, 35);
        c.gridx = 1; c.gridy = 2;
        form.add(UITheme.scrollPane(toolsArea), c);

        statusLabel = new JLabel(" ");
        statusLabel.setFont(UITheme.FONT_SMALL);
        c.gridx = 0; c.gridy = 3; c.gridwidth = 2;
        form.add(statusLabel, c);

        JButton saveBtn = UITheme.primaryButton("💾 Save Skills");
        saveBtn.setPreferredSize(new Dimension(180, 40));
        c.gridx = 0; c.gridy = 4; c.gridwidth = 2; c.anchor = GridBagConstraints.CENTER;
        form.add(saveBtn, c);
        saveBtn.addActionListener(e -> save());

        main.add(form, BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);
        UITheme.applyToFrame(this);
    }

    private void loadExisting() {
        Skills s = controller.getSkills();
        if (s != null) {
            technicalArea.setText(s.getTechnicalSkills());
            programmingArea.setText(s.getProgrammingLanguages());
            toolsArea.setText(s.getToolsTechnologies());
        }
    }

    private void save() {
        ResumeController.Result result = controller.saveSkills(
                technicalArea.getText(), programmingArea.getText(), toolsArea.getText()
        );
        statusLabel.setForeground(result.success ? UITheme.ACCENT : UITheme.DANGER);
        statusLabel.setText(result.message);
    }
}
