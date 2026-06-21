package com.resumebuilder.view;

import com.resumebuilder.controller.ResumeController;
import com.resumebuilder.model.Certification;
import com.resumebuilder.model.Experience;
import com.resumebuilder.model.Project;
import com.resumebuilder.model.ResumeData;
import com.resumebuilder.util.UITheme;

import javax.swing.*;
import java.awt.*;
import java.awt.Desktop;
import java.io.File;

public class TemplateSelectionView extends JFrame {

    private final ResumeController controller = new ResumeController();
    private String selectedTemplate = "Template 1: Professional Corporate";
    private JPanel previewPanel;
    private JLabel statusLabel;
    private JButton[] templateButtons;

    private static final String[] TEMPLATES = {
        "Template 1: Professional Corporate",
        "Template 2: Modern Student Resume",
        "Template 3: Creative Design Resume",
        "Template 4: Minimalist Resume"
    };

    private static final Color[] TEMPLATE_COLORS = {
        new Color(37, 99, 235),
        new Color(16, 185, 129),
        new Color(124, 58, 237),
        new Color(55, 65, 81)
    };

    private static final String[] TEMPLATE_DESC = {
        "Classic two-tone corporate layout with blue header banner. Ideal for IT, engineering and corporate roles.",
        "Two-column modern layout with green accents. Perfect for fresh graduates and students.",
        "Bold purple creative design with highlighted sections. Best for design/tech portfolios.",
        "Clean minimal black-and-white layout. Universal and ATS-friendly."
    };

    private static final String[] TEMPLATE_ICONS = { "🏢", "🎓", "🎨", "📋" };

    public TemplateSelectionView() {
        initUI();
    }

    private void initUI() {
        setTitle("Resume Builder - Templates & Preview");
        setSize(1200, 800);
        setMinimumSize(new Dimension(1000, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        SidebarPanel sidebar = new SidebarPanel("templates");
        sidebar.setNavigationListener(dest -> Navigator.go(this, dest));
        add(sidebar, BorderLayout.WEST);

        JPanel main = new JPanel(new BorderLayout(0, 0));
        main.setBackground(UITheme.bg());
        main.setBorder(BorderFactory.createEmptyBorder(30, 40, 20, 40));

        // Header
        JLabel title = UITheme.titleLabel("🎨 Resume Templates");
        JLabel sub = UITheme.bodyLabel("Choose a template, preview your resume, then generate the PDF.");
        sub.setForeground(UITheme.muted());
        JPanel hp = new JPanel();
        hp.setLayout(new BoxLayout(hp, BoxLayout.Y_AXIS));
        hp.setBackground(UITheme.bg());
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        hp.add(title); hp.add(Box.createVerticalStrut(4)); hp.add(sub);
        hp.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        main.add(hp, BorderLayout.NORTH);

        // Main split: left = templates + actions, right = preview
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        split.setDividerLocation(450);
        split.setBorder(null);
        split.setBackground(UITheme.bg());

        // ── LEFT: Template grid + buttons ──
        JPanel leftPanel = new JPanel(new BorderLayout(0, 16));
        leftPanel.setBackground(UITheme.bg());

        JLabel pickLabel = UITheme.headingLabel("Select a Template");
        pickLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        leftPanel.add(pickLabel, BorderLayout.NORTH);

        JPanel templateGrid = new JPanel(new GridLayout(2, 2, 12, 12));
        templateGrid.setBackground(UITheme.bg());
        templateButtons = new JButton[TEMPLATES.length];

        for (int i = 0; i < TEMPLATES.length; i++) {
            final int idx = i;
            JButton btn = buildTemplateCard(TEMPLATES[i], TEMPLATE_ICONS[i], TEMPLATE_DESC[i], TEMPLATE_COLORS[i]);
            btn.addActionListener(e -> selectTemplate(idx));
            templateButtons[i] = btn;
            templateGrid.add(btn);
        }
        leftPanel.add(templateGrid, BorderLayout.CENTER);

        // Action buttons
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        actionPanel.setBackground(UITheme.bg());
        actionPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        JButton previewBtn = UITheme.outlineButton("👁 Preview");
        previewBtn.addActionListener(e -> refreshPreview());

        JButton pdfBtn = UITheme.accentButton("📄 Generate PDF");
        pdfBtn.setPreferredSize(new Dimension(180, 40));
        pdfBtn.addActionListener(e -> generatePDF());

        actionPanel.add(previewBtn);
        actionPanel.add(pdfBtn);

        statusLabel = new JLabel(" ");
        statusLabel.setFont(UITheme.FONT_SMALL);
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.setBackground(UITheme.bg());
        statusPanel.add(statusLabel);

        JPanel bottomLeft = new JPanel(new BorderLayout());
        bottomLeft.setBackground(UITheme.bg());
        bottomLeft.add(actionPanel, BorderLayout.NORTH);
        bottomLeft.add(statusPanel, BorderLayout.CENTER);
        leftPanel.add(bottomLeft, BorderLayout.SOUTH);

        split.setLeftComponent(leftPanel);

        // ── RIGHT: Live Preview ──
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(UITheme.bg());
        rightPanel.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 0));

        JLabel previewLabel = UITheme.headingLabel("Resume Preview");
        previewLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        rightPanel.add(previewLabel, BorderLayout.NORTH);

        previewPanel = new JPanel(new BorderLayout());
        previewPanel.setBackground(UITheme.card());
        previewPanel.setBorder(BorderFactory.createLineBorder(UITheme.border(), 1));

        JLabel previewHint = new JLabel("Click 'Preview' to see your resume", SwingConstants.CENTER);
        previewHint.setForeground(UITheme.muted());
        previewHint.setFont(UITheme.FONT_BODY);
        previewPanel.add(previewHint, BorderLayout.CENTER);

        rightPanel.add(new JScrollPane(previewPanel), BorderLayout.CENTER);

        split.setRightComponent(rightPanel);
        main.add(split, BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);

        // Default select first template
        selectTemplate(0);
        UITheme.applyToFrame(this);
    }

    private JButton buildTemplateCard(String name, String icon, String desc, Color accent) {
        JButton btn = new JButton();
        btn.setLayout(new BorderLayout(0, 4));
        btn.setBackground(UITheme.card());
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 4, 0, 0, accent),
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel iconLbl = new JLabel(icon + "  " + name.split(":")[1].trim());
        iconLbl.setFont(UITheme.FONT_BUTTON);
        iconLbl.setForeground(UITheme.text());

        JLabel descLbl = new JLabel("<html><div style='width:160px'>" + desc + "</div></html>");
        descLbl.setFont(UITheme.FONT_SMALL);
        descLbl.setForeground(UITheme.muted());

        btn.add(iconLbl, BorderLayout.NORTH);
        btn.add(descLbl, BorderLayout.CENTER);
        return btn;
    }

    private void selectTemplate(int idx) {
        selectedTemplate = TEMPLATES[idx];
        for (int i = 0; i < templateButtons.length; i++) {
            if (i == idx) {
                templateButtons[i].setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 4, 0, 0, TEMPLATE_COLORS[idx]),
                    BorderFactory.createLineBorder(TEMPLATE_COLORS[idx], 2)
                ));
            } else {
                templateButtons[i].setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 4, 0, 0, TEMPLATE_COLORS[i]),
                    BorderFactory.createEmptyBorder(12, 12, 12, 12)
                ));
            }
        }
        refreshPreview();
    }

    private void refreshPreview() {
        ResumeData data = controller.buildResumeData(selectedTemplate);
        previewPanel.removeAll();
        previewPanel.add(buildHTMLPreview(data), BorderLayout.CENTER);
        previewPanel.revalidate();
        previewPanel.repaint();
    }

    private JScrollPane buildHTMLPreview(ResumeData data) {
        StringBuilder html = new StringBuilder();
        html.append("<html><body style='font-family:Arial;font-size:11px;margin:16px;color:#1e293b'>");

        // Pick accent color per template
        String accent = "#2563eb";
        if (selectedTemplate.contains("Modern")) accent = "#10b981";
        else if (selectedTemplate.contains("Creative")) accent = "#7c3aed";
        else if (selectedTemplate.contains("Minimalist")) accent = "#111827";

        // Name banner
        if (data.getPersonalDetails() != null) {
            String pd = data.getPersonalDetails().getFullName();
            html.append("<div style='background:").append(accent)
                .append(";color:white;padding:14px 16px;border-radius:4px;font-size:18px;font-weight:bold'>")
                .append(safeStr(pd)).append("</div>");
            html.append("<p style='color:#64748b;font-size:10px;margin:4px 0 10px'>")
                .append(safeStr(data.getPersonalDetails().getPhone())).append(" | ")
                .append(safeStr(data.getPersonalDetails().getEmail())).append(" | ")
                .append(safeStr(data.getPersonalDetails().getLinkedin())).append("</p>");
            if (data.getPersonalDetails().getObjective() != null) {
                html.append(sectionHeader("CAREER OBJECTIVE", accent))
                    .append("<p>").append(safeStr(data.getPersonalDetails().getObjective())).append("</p>");
            }
        }

        if (data.getEducation() != null) {
            html.append(sectionHeader("EDUCATION", accent));
            html.append("<b>").append(safeStr(data.getEducation().getDegree())).append("</b> – ")
                .append(safeStr(data.getEducation().getCollege())).append("<br/>")
                .append(safeStr(data.getEducation().getUniversity())).append(" | CGPA: ")
                .append(safeStr(data.getEducation().getCgpa())).append(" | Year: ")
                .append(safeStr(data.getEducation().getYearOfPassing()));
        }

        if (data.getSkills() != null) {
            html.append(sectionHeader("SKILLS", accent));
            html.append("<b>Languages:</b> ").append(safeStr(data.getSkills().getProgrammingLanguages())).append("<br/>")
                .append("<b>Tools:</b> ").append(safeStr(data.getSkills().getToolsTechnologies()));
        }

        if (data.getProjects() != null && !data.getProjects().isEmpty()) {
            html.append(sectionHeader("PROJECTS", accent));
            for (Project p : data.getProjects()) {
                html.append("<b>").append(safeStr(p.getProjectTitle())).append("</b> ")
                    .append("<span style='color:#64748b'>[").append(safeStr(p.getDuration())).append("]</span><br/>")
                    .append(safeStr(p.getDescription())).append("<br/>")
                    .append("<i>Tech: ").append(safeStr(p.getTechnologies())).append("</i><br/><br/>");
            }
        }

        if (data.getExperiences() != null && !data.getExperiences().isEmpty()) {
            html.append(sectionHeader("EXPERIENCE", accent));
            for (Experience e : data.getExperiences()) {
                html.append("<b>").append(safeStr(e.getInternshipName())).append(" @ ")
                    .append(safeStr(e.getCompanyName())).append("</b> ")
                    .append("<span style='color:#64748b'>(").append(safeStr(e.getDuration())).append(")</span><br/>")
                    .append(safeStr(e.getResponsibilities())).append("<br/><br/>");
            }
        }

        if (data.getCertifications() != null && !data.getCertifications().isEmpty()) {
            html.append(sectionHeader("CERTIFICATIONS", accent));
            for (Certification c : data.getCertifications()) {
                html.append("• ").append(safeStr(c.getCertificationName()))
                    .append(" – ").append(safeStr(c.getOrganization()))
                    .append(" (").append(safeStr(c.getYear())).append(")<br/>");
            }
        }

        if (data.getAchievement() != null) {
            html.append(sectionHeader("ACHIEVEMENTS", accent));
            if (data.getAchievement().getAwards() != null)
                html.append("<b>Awards:</b> ").append(data.getAchievement().getAwards()).append("<br/>");
            if (data.getAchievement().getCompetitions() != null)
                html.append("<b>Competitions:</b> ").append(data.getAchievement().getCompetitions()).append("<br/>");
        }

        html.append("</body></html>");

        JEditorPane editor = new JEditorPane("text/html", html.toString());
        editor.setEditable(false);
        editor.setBackground(UITheme.card());
        JScrollPane sp = new JScrollPane(editor);
        sp.setBorder(null);
        return sp;
    }

    private String sectionHeader(String text, String accent) {
        return "<div style='background:" + accent + "22;border-left:4px solid " + accent +
               ";padding:4px 8px;margin:12px 0 6px;font-weight:bold;color:" + accent + "'>" + text + "</div>";
    }

    private String safeStr(String s) { return s != null ? s : ""; }

    private void generatePDF() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save Resume PDF");
        chooser.setSelectedFile(new File("My_Resume.pdf"));
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("PDF Files", "pdf"));
        int res = chooser.showSaveDialog(this);
        if (res != JFileChooser.APPROVE_OPTION) return;

        File file = chooser.getSelectedFile();
        String path = file.getAbsolutePath();
        if (!path.endsWith(".pdf")) path += ".pdf";

        String dir = file.getParent();
        String name = file.getName().endsWith(".pdf") ? file.getName() : file.getName() + ".pdf";

        statusLabel.setForeground(UITheme.muted());
        statusLabel.setText("⏳ Generating PDF...");

        final String finalPath = path;
        final String finalDir = dir;
        final String finalName = name;

        SwingWorker<ResumeController.Result, Void> worker = new SwingWorker<ResumeController.Result, Void>() {
            protected ResumeController.Result doInBackground() {
                return controller.generatePDF(selectedTemplate, finalDir, finalName);
            }
            protected void done() {
                try {
                    ResumeController.Result result = get();
                    if (result.success) {
                        statusLabel.setForeground(UITheme.ACCENT);
                        statusLabel.setText("✅ PDF saved: " + result.message);
                        int open = JOptionPane.showConfirmDialog(
                            TemplateSelectionView.this,
                            "Resume PDF generated!\n" + result.message + "\n\nOpen file now?",
                            "PDF Ready", JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE
                        );
                        if (open == JOptionPane.YES_OPTION) {
                            try { Desktop.getDesktop().open(new File(result.message)); }
                            catch (Exception ex) {
                                JOptionPane.showMessageDialog(TemplateSelectionView.this,
                                    "Could not open file automatically. Please open it manually from:\n" + result.message);
                            }
                        }
                    } else {
                        statusLabel.setForeground(UITheme.DANGER);
                        statusLabel.setText("❌ " + result.message);
                    }
                } catch (Exception ex) {
                    statusLabel.setForeground(UITheme.DANGER);
                    statusLabel.setText("❌ Error: " + ex.getMessage());
                }
            }
        };
        worker.execute();
    }
}
