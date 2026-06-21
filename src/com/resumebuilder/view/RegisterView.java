package com.resumebuilder.view;

import com.resumebuilder.controller.UserController;
import com.resumebuilder.util.UITheme;

import javax.swing.*;
import java.awt.*;

public class RegisterView extends JFrame {

    private JTextField usernameField, emailField;
    private JPasswordField passwordField, confirmPasswordField;
    private JLabel statusLabel;
    private final UserController userController;

    public RegisterView() {
        userController = new UserController();
        initUI();
    }

    private void initUI() {
        setTitle("Resume Builder - Register");
        setSize(480, 640);
        setMinimumSize(new Dimension(420, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UITheme.bg());
        setLayout(new GridBagLayout());

        JPanel card = UITheme.cardPanel();
        card.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.insets = new Insets(6, 4, 6, 4);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = UITheme.titleLabel("Create Account");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        c.gridy = 0;
        card.add(title, c);

        JLabel subtitle = UITheme.bodyLabel("Start building your professional resume");
        subtitle.setForeground(UITheme.muted());
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        c.gridy = 1; c.insets = new Insets(0, 4, 16, 4);
        card.add(subtitle, c);

        c.insets = new Insets(6, 4, 2, 4);

        c.gridy = 2;
        card.add(UITheme.bodyLabel("Username"), c);
        usernameField = UITheme.styledField(20);
        c.gridy = 3;
        card.add(usernameField, c);

        c.gridy = 4;
        card.add(UITheme.bodyLabel("Email"), c);
        emailField = UITheme.styledField(20);
        c.gridy = 5;
        card.add(emailField, c);

        c.gridy = 6;
        card.add(UITheme.bodyLabel("Password"), c);
        passwordField = UITheme.styledPasswordField(20);
        c.gridy = 7;
        card.add(passwordField, c);

        c.gridy = 8;
        card.add(UITheme.bodyLabel("Confirm Password"), c);
        confirmPasswordField = UITheme.styledPasswordField(20);
        c.gridy = 9;
        card.add(confirmPasswordField, c);

        statusLabel = new JLabel(" ");
        statusLabel.setFont(UITheme.FONT_SMALL);
        statusLabel.setForeground(UITheme.DANGER);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        c.gridy = 10; c.insets = new Insets(10, 4, 4, 4);
        card.add(statusLabel, c);

        JButton registerBtn = UITheme.primaryButton("Create Account");
        registerBtn.setPreferredSize(new Dimension(220, 42));
        c.gridy = 11; c.insets = new Insets(8, 4, 8, 4);
        card.add(registerBtn, c);

        JButton backLink = new JButton("Already have an account? Login");
        backLink.setBorderPainted(false);
        backLink.setContentAreaFilled(false);
        backLink.setForeground(UITheme.PRIMARY);
        backLink.setFont(UITheme.FONT_SMALL);
        backLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        c.gridy = 12;
        card.add(backLink, c);

        add(card);

        registerBtn.addActionListener(e -> doRegister());
        backLink.addActionListener(e -> {
            new LoginView().setVisible(true);
            dispose();
        });
    }

    private void doRegister() {
        String username = usernameField.getText();
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());
        String confirm = new String(confirmPasswordField.getPassword());

        UserController.Result result = userController.register(username, email, password, confirm);
        if (result.success) {
            statusLabel.setForeground(UITheme.ACCENT);
            statusLabel.setText(result.message);
            JOptionPane.showMessageDialog(this, result.message, "Success", JOptionPane.INFORMATION_MESSAGE);
            new LoginView().setVisible(true);
            dispose();
        } else {
            statusLabel.setForeground(UITheme.DANGER);
            statusLabel.setText(result.message);
        }
    }
}
