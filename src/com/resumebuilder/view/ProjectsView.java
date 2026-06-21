package com.resumebuilder.view;

import com.resumebuilder.controller.ResumeController;
import com.resumebuilder.model.Project;
import com.resumebuilder.util.UITheme;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProjectsView extends JFrame {

    private final ResumeController controller = new ResumeController();
    private JTextField titleField, techField, durationField;
    private JTextArea descArea;
    private JLabel statusLabel;
    private DefaultTableModel tableModel;
    private JTable projectTable;
    private List<Project> currentProjects;

    public ProjectsView() {
        initUI();
        loadProjects();
    }

    private void initUI() {
        setTitle("Resume Builder - Projects");
        setSize(1100, 750);
        setMinimumSize(new Dimension(900, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        SidebarPanel sidebar = new SidebarPanel("projects");
        sidebar.setNavigationListener(dest -> Navigator.go(this, dest));
        add(sidebar, BorderLayout.WEST);

        JPanel main = new JPanel(new BorderLayout(0, 20));
        main.setBackground(UITheme.bg());
        main.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Header
        JLabel title = UITheme.titleLabel("📁 Projects");
        JLabel sub = UITheme.bodyLabel("Add your academic and personal projects.");
        sub.setForeground(UITheme.muted());
        JPanel hp = new JPanel();
        hp.setLayout(new BoxLayout(hp, BoxLayout.Y_AXIS));
        hp.setBackground(UITheme.bg());
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        hp.add(title); hp.add(Box.createVerticalStrut(4)); hp.add(sub);
        main.add(hp, BorderLayout.NORTH);

        // Split pane: left = form, right = table
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        split.setDividerLocation(450);
        split.setBorder(null);
        split.setBackground(UITheme.bg());

        // ── Add Form ──
        JPanel form = UITheme.cardPanel();
        form.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.WEST;

        JLabel formTitle = UITheme.headingLabel("Add New Project");
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        form.add(formTitle, c);
        c.gridwidth = 1;

        addRow(form, c, 1, "Project Title *", titleField = UITheme.styledField(20));
        addRow(form, c, 2, "Technologies Used", techField = UITheme.styledField(20));
        addRow(form, c, 3, "Duration", durationField = UITheme.styledField(20));

        c.gridx = 0; c.gridy = 4;
        form.add(UITheme.bodyLabel("Description *"), c);
        descArea = UITheme.styledArea(4, 20);
        c.gridx = 1; c.gridy = 4;
        form.add(UITheme.scrollPane(descArea), c);

        statusLabel = new JLabel(" ");
        statusLabel.setFont(UITheme.FONT_SMALL);
        c.gridx = 0; c.gridy = 5; c.gridwidth = 2;
        form.add(statusLabel, c);

        JButton addBtn = UITheme.primaryButton("➕ Add Project");
        addBtn.setPreferredSize(new Dimension(180, 40));
        c.gridx = 0; c.gridy = 6; c.gridwidth = 2; c.anchor = GridBagConstraints.CENTER;
        form.add(addBtn, c);
        addBtn.addActionListener(e -> addProject());

        split.setLeftComponent(form);

        // ── Projects Table ──
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(UITheme.bg());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 0));

        JLabel listTitle = UITheme.headingLabel("Saved Projects");
        listTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        tablePanel.add(listTitle, BorderLayout.NORTH);

        String[] cols = {"#", "Title", "Technologies", "Duration"};
        tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        projectTable = new JTable(tableModel);
        projectTable.setFont(UITheme.FONT_BODY);
        projectTable.setBackground(UITheme.card());
        projectTable.setForeground(UITheme.text());
        projectTable.setRowHeight(30);
        projectTable.getTableHeader().setBackground(UITheme.PRIMARY);
        projectTable.getTableHeader().setForeground(Color.WHITE);
        projectTable.getTableHeader().setFont(UITheme.FONT_BUTTON);
        projectTable.setSelectionBackground(new Color(219, 234, 254));
        projectTable.getColumnModel().getColumn(0).setPreferredWidth(30);
        projectTable.getColumnModel().getColumn(1).setPreferredWidth(150);
        projectTable.getColumnModel().getColumn(2).setPreferredWidth(160);
        projectTable.getColumnModel().getColumn(3).setPreferredWidth(80);

        tablePanel.add(UITheme.scrollPane(projectTable), BorderLayout.CENTER);

        JButton deleteBtn = UITheme.dangerButton("🗑 Delete Selected");
        deleteBtn.addActionListener(e -> deleteProject());
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnRow.setBackground(UITheme.bg());
        btnRow.add(deleteBtn);
        tablePanel.add(btnRow, BorderLayout.SOUTH);

        split.setRightComponent(tablePanel);
        main.add(split, BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);
        UITheme.applyToFrame(this);
    }

    private void addRow(JPanel form, GridBagConstraints c, int row, String label, JComponent field) {
        c.gridx = 0; c.gridy = row; c.gridwidth = 1;
        form.add(UITheme.bodyLabel(label), c);
        c.gridx = 1; c.gridy = row;
        form.add(field, c);
    }

    private void loadProjects() {
        currentProjects = controller.getProjects();
        tableModel.setRowCount(0);
        int i = 1;
        for (Project p : currentProjects) {
            tableModel.addRow(new Object[]{i++, p.getProjectTitle(), p.getTechnologies(), p.getDuration()});
        }
    }

    private void addProject() {
        ResumeController.Result result = controller.addProject(
                titleField.getText(), descArea.getText(), techField.getText(), durationField.getText()
        );
        statusLabel.setForeground(result.success ? UITheme.ACCENT : UITheme.DANGER);
        statusLabel.setText(result.message);
        if (result.success) {
            titleField.setText(""); techField.setText(""); durationField.setText(""); descArea.setText("");
            loadProjects();
        }
    }

    private void deleteProject() {
        int row = projectTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a project to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Delete this project?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int id = currentProjects.get(row).getId();
            controller.deleteProject(id);
            loadProjects();
        }
    }
}
