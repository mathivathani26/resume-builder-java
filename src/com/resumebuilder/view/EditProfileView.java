package com.resumebuilder.view;

import com.resumebuilder.controller.UserController;
import com.resumebuilder.util.SessionManager;
import com.resumebuilder.util.UITheme;

import javax.swing.*;
import java.awt.*;

public class EditProfileView extends JFrame {

    private final UserController controller = new UserController();
    private JPasswordField newPassField, confirmPassField;
    private JLabel statusLabel;

    public EditProfileView() {
        initUI();
    }

    private void initUI() {
        setTitle("Resume Builder - Edit Profile");
        setSize(1000, 600);
        setMinimumSize(new Dimension(850, 520));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        SidebarPanel sidebar = new SidebarPanel("profile");
        sidebar.setNavigationListener(dest -> Navigator.go(this, dest));
        add(sidebar, BorderLayout.WEST);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(UITheme.bg());
        main.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = UITheme.titleLabel("⚙ Edit Profile");
        JLabel sub = UITheme.bodyLabel("Manage your account settings.");
        sub.setForeground(UITheme.muted());
        JPanel hp = new JPanel();
        hp.setLayout(new BoxLayout(hp, BoxLayout.Y_AXIS));
        hp.setBackground(UITheme.bg());
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        hp.add(title); hp.add(Box.createVerticalStrut(4)); hp.add(sub);
        hp.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        main.add(hp, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridLayout(1, 2, 24, 0));
        content.setBackground(UITheme.bg());

        // Account info card
        JPanel infoCard = UITheme.cardPanel();
        infoCard.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.WEST;

        JLabel infoTitle = UITheme.headingLabel("Account Information");
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        infoCard.add(infoTitle, c);

        String username = SessionManager.getInstance().isLoggedIn()
                ? SessionManager.getInstance().getCurrentUser().getUsername() : "-";
        String email = SessionManager.getInstance().isLoggedIn()
                ? SessionManager.getInstance().getCurrentUser().getEmail() : "-";
        int userId = SessionManager.getInstance().getUserId();

        addInfoRow(infoCard, c, 1, "User ID", String.valueOf(userId));
        addInfoRow(infoCard, c, 2, "Username", username);
        addInfoRow(infoCard, c, 3, "Email", email);

        content.add(infoCard);

        // Change password card
        JPanel passCard = UITheme.cardPanel();
        passCard.setLayout(new GridBagLayout());
        GridBagConstraints pc = new GridBagConstraints();
        pc.insets = new Insets(8, 8, 8, 8);
        pc.fill = GridBagConstraints.HORIZONTAL;
        pc.anchor = GridBagConstraints.WEST;

        JLabel passTitle = UITheme.headingLabel("Change Password");
        pc.gridx = 0; pc.gridy = 0; pc.gridwidth = 2;
        passCard.add(passTitle, pc);
        pc.gridwidth = 1;

        pc.gridx = 0; pc.gridy = 1;
        passCard.add(UITheme.bodyLabel("New Password"), pc);
        newPassField = UITheme.styledPasswordField(18);
        pc.gridx = 1; pc.gridy = 1;
        passCard.add(newPassField, pc);

        pc.gridx = 0; pc.gridy = 2;
        passCard.add(UITheme.bodyLabel("Confirm Password"), pc);
        confirmPassField = UITheme.styledPasswordField(18);
        pc.gridx = 1; pc.gridy = 2;
        passCard.add(confirmPassField, pc);

        statusLabel = new JLabel(" ");
        statusLabel.setFont(UITheme.FONT_SMALL);
        pc.gridx = 0; pc.gridy = 3; pc.gridwidth = 2;
        passCard.add(statusLabel, pc);

        JButton changeBtn = UITheme.primaryButton("🔒 Update Password");
        changeBtn.setPreferredSize(new Dimension(200, 40));
        pc.gridx = 0; pc.gridy = 4; pc.gridwidth = 2; pc.anchor = GridBagConstraints.CENTER;
        passCard.add(changeBtn, pc);
        changeBtn.addActionListener(e -> changePassword());

        content.add(passCard);
        main.add(content, BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);
        UITheme.applyToFrame(this);
    }

    private void addInfoRow(JPanel panel, GridBagConstraints c, int row, String label, String value) {
        c.gridx = 0; c.gridy = row; c.gridwidth = 1;
        panel.add(UITheme.bodyLabel(label + ":"), c);

        JLabel val = UITheme.bodyLabel(value);
        val.setFont(new Font("Segoe UI", Font.BOLD, 13));
        c.gridx = 1; c.gridy = row;
        panel.add(val, c);
    }

    private void changePassword() {
        String newPass = new String(newPassField.getPassword());
        String confirm = new String(confirmPassField.getPassword());
        UserController.Result result = controller.updatePassword(newPass, confirm);
        statusLabel.setForeground(result.success ? UITheme.ACCENT : UITheme.DANGER);
        statusLabel.setText(result.message);
        if (result.success) {
            newPassField.setText("");
            confirmPassField.setText("");
        }
    }
}
