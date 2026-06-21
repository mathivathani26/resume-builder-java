package com.resumebuilder.view;

import com.resumebuilder.controller.ResumeController;
import com.resumebuilder.model.Education;
import com.resumebuilder.util.UITheme;

import javax.swing.*;
import java.awt.*;

public class EducationView extends JFrame {

    private final ResumeController controller = new ResumeController();
    private JTextField degreeField, collegeField, universityField, cgpaField, yearField;
    private JLabel statusLabel;

    public EducationView() {
        initUI();
        loadExisting();
    }

    private void initUI() {
        setTitle("Resume Builder - Education");
        setSize(1000, 650);
        setMinimumSize(new Dimension(850, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        SidebarPanel sidebar = new SidebarPanel("education");
        sidebar.setNavigationListener(dest -> Navigator.go(this, dest));
        add(sidebar, BorderLayout.WEST);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(UITheme.bg());
        main.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = UITheme.titleLabel("🎓 Education Details");
        JLabel sub = UITheme.bodyLabel("Add your highest or current degree information.");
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

        addRow(form, c, 0, "Degree (e.g., B.E. Computer Science) *", degreeField = UITheme.styledField(28));
        addRow(form, c, 1, "College Name *", collegeField = UITheme.styledField(28));
        addRow(form, c, 2, "University *", universityField = UITheme.styledField(28));
        addRow(form, c, 3, "CGPA / Percentage *", cgpaField = UITheme.styledField(28));
        addRow(form, c, 4, "Year of Passing *", yearField = UITheme.styledField(28));

        statusLabel = new JLabel(" ");
        statusLabel.setFont(UITheme.FONT_SMALL);
        c.gridx = 0; c.gridy = 5; c.gridwidth = 2;
        form.add(statusLabel, c);

        JButton saveBtn = UITheme.primaryButton("💾 Save Education");
        saveBtn.setPreferredSize(new Dimension(200, 40));
        c.gridx = 0; c.gridy = 6; c.gridwidth = 2; c.anchor = GridBagConstraints.CENTER;
        form.add(saveBtn, c);
        saveBtn.addActionListener(e -> save());

        main.add(form, BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);
        UITheme.applyToFrame(this);
    }

    private void addRow(JPanel form, GridBagConstraints c, int row, String label, JComponent field) {
        c.gridx = 0; c.gridy = row; c.gridwidth = 1;
        form.add(UITheme.bodyLabel(label), c);
        c.gridx = 1; c.gridy = row;
        form.add(field, c);
    }

    private void loadExisting() {
        Education edu = controller.getEducation();
        if (edu != null) {
            degreeField.setText(edu.getDegree());
            collegeField.setText(edu.getCollege());
            universityField.setText(edu.getUniversity());
            cgpaField.setText(edu.getCgpa());
            yearField.setText(edu.getYearOfPassing());
        }
    }

    private void save() {
        ResumeController.Result result = controller.saveEducation(
                degreeField.getText(), collegeField.getText(), universityField.getText(),
                cgpaField.getText(), yearField.getText()
        );
        statusLabel.setForeground(result.success ? UITheme.ACCENT : UITheme.DANGER);
        statusLabel.setText(result.message);
    }
}
