package com.resumebuilder.view;

import com.resumebuilder.controller.ResumeController;
import com.resumebuilder.model.PersonalDetails;
import com.resumebuilder.util.UITheme;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;

public class PersonalDetailsView extends JFrame {

    private final ResumeController controller = new ResumeController();
    private JTextField nameField, emailField, phoneField, linkedinField, githubField;
    private JTextArea addressArea, objectiveArea;
    private JLabel photoPreview;
    private byte[] photoBytes;
    private JLabel statusLabel;

    public PersonalDetailsView() {
        initUI();
        loadExistingData();
    }

    private void initUI() {
        setTitle("Resume Builder - Personal Details");
        setSize(1100, 750);
        setMinimumSize(new Dimension(900, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        SidebarPanel sidebar = new SidebarPanel("personal");
        sidebar.setNavigationListener(dest -> Navigator.go(this, dest));
        add(sidebar, BorderLayout.WEST);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(UITheme.bg());
        main.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = UITheme.titleLabel("👤 Personal Information");
        JLabel sub = UITheme.bodyLabel("This information will appear at the top of your resume.");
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

        // Photo upload section
        photoPreview = new JLabel();
        photoPreview.setPreferredSize(new Dimension(100, 100));
        photoPreview.setHorizontalAlignment(SwingConstants.CENTER);
        photoPreview.setBorder(BorderFactory.createDashedBorder(UITheme.muted()));
        photoPreview.setText("No Photo");
        photoPreview.setForeground(UITheme.muted());

        JButton uploadBtn = UITheme.outlineButton("📷 Upload Photo");
        uploadBtn.addActionListener(e -> uploadPhoto());

        c.gridx = 0; c.gridy = 0; c.gridwidth = 1; c.anchor = GridBagConstraints.WEST;
        form.add(photoPreview, c);
        c.gridx = 1; c.gridy = 0;
        form.add(uploadBtn, c);

        c.gridwidth = 1; c.anchor = GridBagConstraints.WEST;

        addRow(form, c, 1, "Full Name *", nameField = UITheme.styledField(25));
        addRow(form, c, 2, "Email *", emailField = UITheme.styledField(25));
        addRow(form, c, 3, "Phone Number *", phoneField = UITheme.styledField(25));
        addRow(form, c, 4, "LinkedIn Profile URL", linkedinField = UITheme.styledField(25));
        addRow(form, c, 5, "GitHub Profile URL", githubField = UITheme.styledField(25));

        c.gridx = 0; c.gridy = 6; c.gridwidth = 1;
        form.add(UITheme.bodyLabel("Address"), c);
        addressArea = UITheme.styledArea(3, 25);
        c.gridx = 1; c.gridy = 6;
        form.add(UITheme.scrollPane(addressArea), c);

        c.gridx = 0; c.gridy = 7;
        form.add(UITheme.bodyLabel("Career Objective"), c);
        objectiveArea = UITheme.styledArea(4, 25);
        c.gridx = 1; c.gridy = 7;
        form.add(UITheme.scrollPane(objectiveArea), c);

        statusLabel = new JLabel(" ");
        statusLabel.setFont(UITheme.FONT_SMALL);
        c.gridx = 0; c.gridy = 8; c.gridwidth = 2;
        form.add(statusLabel, c);

        JButton saveBtn = UITheme.primaryButton("💾 Save Personal Details");
        saveBtn.setPreferredSize(new Dimension(220, 40));
        c.gridx = 0; c.gridy = 9; c.gridwidth = 2; c.anchor = GridBagConstraints.CENTER;
        form.add(saveBtn, c);
        saveBtn.addActionListener(e -> save());

        JScrollPane scrollPane = new JScrollPane(form);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(UITheme.bg());
        main.add(scrollPane, BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);
        UITheme.applyToFrame(this);
    }

    private void addRow(JPanel form, GridBagConstraints c, int row, String label, JComponent field) {
        c.gridx = 0; c.gridy = row; c.gridwidth = 1;
        form.add(UITheme.bodyLabel(label), c);
        c.gridx = 1; c.gridy = row;
        form.add(field, c);
    }

    private void uploadPhoto() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                "Image files", "jpg", "jpeg", "png"));
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try {
                BufferedImage img = ImageIO.read(file);
                BufferedImage scaled = scaleImage(img, 100, 100);
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ImageIO.write(scaled, "png", baos);
                photoBytes = baos.toByteArray();
                photoPreview.setIcon(new ImageIcon(scaled));
                photoPreview.setText("");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Failed to load image: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private BufferedImage scaleImage(BufferedImage src, int w, int h) {
        BufferedImage scaled = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = scaled.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.drawImage(src, 0, 0, w, h, null);
        g.dispose();
        return scaled;
    }

    private void loadExistingData() {
        PersonalDetails pd = controller.getPersonalDetails();
        if (pd != null) {
            nameField.setText(pd.getFullName());
            emailField.setText(pd.getEmail());
            phoneField.setText(pd.getPhone());
            linkedinField.setText(pd.getLinkedin());
            githubField.setText(pd.getGithub());
            addressArea.setText(pd.getAddress());
            objectiveArea.setText(pd.getObjective());
            if (pd.getProfilePhoto() != null) {
                try {
                    BufferedImage img = ImageIO.read(new ByteArrayInputStream(pd.getProfilePhoto()));
                    photoPreview.setIcon(new ImageIcon(img));
                    photoPreview.setText("");
                    photoBytes = pd.getProfilePhoto();
                } catch (IOException ignored) {}
            }
        }
    }

    private void save() {
        ResumeController.Result result = controller.savePersonalDetails(
                nameField.getText(), phoneField.getText(), emailField.getText(),
                addressArea.getText(), linkedinField.getText(), githubField.getText(),
                objectiveArea.getText(), photoBytes
        );
        statusLabel.setForeground(result.success ? UITheme.ACCENT : UITheme.DANGER);
        statusLabel.setText(result.message);
    }
}
