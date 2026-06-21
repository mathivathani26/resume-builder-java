package com.resumebuilder.view;

import com.resumebuilder.controller.ResumeController;
import com.resumebuilder.model.Certification;
import com.resumebuilder.util.UITheme;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CertificationsView extends JFrame {

    private final ResumeController controller = new ResumeController();
    private JTextField certNameField, orgField, yearField;
    private JLabel statusLabel;
    private DefaultTableModel tableModel;
    private JTable table;
    private List<Certification> currentList;

    public CertificationsView() {
        initUI();
        loadData();
    }

    private void initUI() {
        setTitle("Resume Builder - Certifications");
        setSize(1100, 700);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        SidebarPanel sidebar = new SidebarPanel("certifications");
        sidebar.setNavigationListener(dest -> Navigator.go(this, dest));
        add(sidebar, BorderLayout.WEST);

        JPanel main = new JPanel(new BorderLayout(0, 20));
        main.setBackground(UITheme.bg());
        main.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = UITheme.titleLabel("🏆 Certifications");
        JLabel sub = UITheme.bodyLabel("Add online courses, professional certifications, and badges.");
        sub.setForeground(UITheme.muted());
        JPanel hp = new JPanel();
        hp.setLayout(new BoxLayout(hp, BoxLayout.Y_AXIS));
        hp.setBackground(UITheme.bg());
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        hp.add(title); hp.add(Box.createVerticalStrut(4)); hp.add(sub);
        main.add(hp, BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        split.setDividerLocation(430);
        split.setBorder(null);

        // ── Form ──
        JPanel form = UITheme.cardPanel();
        form.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.WEST;

        JLabel formTitle = UITheme.headingLabel("Add Certification");
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        form.add(formTitle, c);
        c.gridwidth = 1;

        addRow(form, c, 1, "Certification Name *", certNameField = UITheme.styledField(20));
        addRow(form, c, 2, "Issuing Organization", orgField = UITheme.styledField(20));
        addRow(form, c, 3, "Year *", yearField = UITheme.styledField(20));

        statusLabel = new JLabel(" ");
        statusLabel.setFont(UITheme.FONT_SMALL);
        c.gridx = 0; c.gridy = 4; c.gridwidth = 2;
        form.add(statusLabel, c);

        JButton addBtn = UITheme.primaryButton("➕ Add Certification");
        addBtn.setPreferredSize(new Dimension(200, 40));
        c.gridx = 0; c.gridy = 5; c.gridwidth = 2; c.anchor = GridBagConstraints.CENTER;
        form.add(addBtn, c);
        addBtn.addActionListener(e -> add());

        split.setLeftComponent(form);

        // ── Table ──
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(UITheme.bg());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 0));

        JLabel listTitle = UITheme.headingLabel("Saved Certifications");
        listTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        tablePanel.add(listTitle, BorderLayout.NORTH);

        String[] cols = {"#", "Certification", "Organization", "Year"};
        tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setFont(UITheme.FONT_BODY);
        table.setBackground(UITheme.card());
        table.setForeground(UITheme.text());
        table.setRowHeight(30);
        table.getTableHeader().setBackground(UITheme.PRIMARY);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(UITheme.FONT_BUTTON);
        table.getColumnModel().getColumn(0).setPreferredWidth(30);

        tablePanel.add(UITheme.scrollPane(table), BorderLayout.CENTER);

        JButton deleteBtn = UITheme.dangerButton("🗑 Delete Selected");
        deleteBtn.addActionListener(e -> delete());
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

    private void loadData() {
        currentList = controller.getCertifications();
        tableModel.setRowCount(0);
        int i = 1;
        for (Certification cert : currentList) {
            tableModel.addRow(new Object[]{i++, cert.getCertificationName(), cert.getOrganization(), cert.getYear()});
        }
    }

    private void add() {
        ResumeController.Result r = controller.addCertification(
                certNameField.getText(), orgField.getText(), yearField.getText()
        );
        statusLabel.setForeground(r.success ? UITheme.ACCENT : UITheme.DANGER);
        statusLabel.setText(r.message);
        if (r.success) {
            certNameField.setText(""); orgField.setText(""); yearField.setText("");
            loadData();
        }
    }

    private void delete() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a certification to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Delete this certification?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            controller.deleteCertification(currentList.get(row).getId());
            loadData();
        }
    }
}
