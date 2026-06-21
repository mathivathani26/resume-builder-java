package com.resumebuilder.view;

import com.resumebuilder.controller.ResumeController;
import com.resumebuilder.util.UITheme;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.Desktop;
import java.io.File;
import java.util.List;

public class MyResumesView extends JFrame {

    private final ResumeController controller = new ResumeController();
    private DefaultTableModel tableModel;
    private JTable table;
    private List<String[]> currentList;

    public MyResumesView() {
        initUI();
        loadData();
    }

    private void initUI() {
        setTitle("Resume Builder - My Resumes");
        setSize(1100, 700);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        SidebarPanel sidebar = new SidebarPanel("myresumes");
        sidebar.setNavigationListener(dest -> Navigator.go(this, dest));
        add(sidebar, BorderLayout.WEST);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(UITheme.bg());
        main.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = UITheme.titleLabel("📂 My Resumes");
        JLabel sub = UITheme.bodyLabel("All your generated resume PDFs in one place.");
        sub.setForeground(UITheme.muted());
        JPanel hp = new JPanel();
        hp.setLayout(new BoxLayout(hp, BoxLayout.Y_AXIS));
        hp.setBackground(UITheme.bg());
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        hp.add(title); hp.add(Box.createVerticalStrut(4)); hp.add(sub);
        hp.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        main.add(hp, BorderLayout.NORTH);

        JPanel tablePanel = UITheme.cardPanel();
        tablePanel.setLayout(new BorderLayout());

        String[] cols = {"#", "Template", "File Path", "Generated On"};
        tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setFont(UITheme.FONT_BODY);
        table.setBackground(UITheme.card());
        table.setForeground(UITheme.text());
        table.setRowHeight(32);
        table.getTableHeader().setBackground(UITheme.PRIMARY);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(UITheme.FONT_BUTTON);
        table.setSelectionBackground(new Color(219, 234, 254));
        table.getColumnModel().getColumn(0).setPreferredWidth(30);
        table.getColumnModel().getColumn(1).setPreferredWidth(220);
        table.getColumnModel().getColumn(2).setPreferredWidth(320);
        table.getColumnModel().getColumn(3).setPreferredWidth(160);

        tablePanel.add(UITheme.scrollPane(table), BorderLayout.CENTER);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        btnRow.setBackground(UITheme.card());
        btnRow.setBorder(BorderFactory.createEmptyBorder(12, 0, 4, 0));

        JButton openBtn = UITheme.primaryButton("📂 Open PDF");
        openBtn.addActionListener(e -> openResume());

        JButton newBtn = UITheme.accentButton("➕ New Resume");
        newBtn.addActionListener(e -> Navigator.go(this, "templates"));

        JButton deleteBtn = UITheme.dangerButton("🗑 Delete");
        deleteBtn.addActionListener(e -> deleteResume());

        btnRow.add(openBtn);
        btnRow.add(newBtn);
        btnRow.add(deleteBtn);
        tablePanel.add(btnRow, BorderLayout.SOUTH);

        main.add(tablePanel, BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);
        UITheme.applyToFrame(this);
    }

    private void loadData() {
        currentList = controller.getSavedResumes();
        tableModel.setRowCount(0);
        int i = 1;
        for (String[] row : currentList) {
            tableModel.addRow(new Object[]{i++, row[1], row[2], row[3]});
        }
        if (currentList.isEmpty()) {
            tableModel.addRow(new Object[]{"", "No resumes yet.", "Click '+ New Resume' to generate one.", ""});
        }
    }

    private void openResume() {
        int row = table.getSelectedRow();
        if (row < 0 || currentList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a resume to open.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String path = currentList.get(row)[2];
        File f = new File(path);
        if (!f.exists()) {
            JOptionPane.showMessageDialog(this, "File not found at:\n" + path
                + "\n\nThe file may have been moved or deleted.", "File Missing", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            // Try Desktop API first
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.OPEN)) {
                Desktop.getDesktop().open(f);
                return;
            }
        } catch (Exception ex) {
            System.err.println("Desktop open failed: " + ex.getMessage());
        }
        // Fallback: try OS-specific commands
        try {
            String os = System.getProperty("os.name").toLowerCase();
            if (os.contains("win")) {
                Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + path);
            } else if (os.contains("mac")) {
                Runtime.getRuntime().exec("open " + path);
            } else {
                Runtime.getRuntime().exec("xdg-open " + path);
            }
        } catch (Exception ex2) {
            // Show path so user can open manually
            JOptionPane.showMessageDialog(this,
                "Could not open PDF automatically.\n\nPlease open this file manually:\n" + path,
                "Open Manually", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void deleteResume() {
        int row = table.getSelectedRow();
        if (row < 0 || currentList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a resume to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
            "Delete this resume? This will also delete the PDF file.", "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            String[] entry = currentList.get(row);
            controller.deleteResume(Integer.parseInt(entry[0]), entry[2]);
            loadData();
        }
    }
}
