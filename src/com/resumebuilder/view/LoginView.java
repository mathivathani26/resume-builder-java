package com.resumebuilder.view;

import com.resumebuilder.controller.UserController;
import com.resumebuilder.util.UITheme;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class LoginView extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel statusLabel;
    private final UserController userController;

    public LoginView() {
        userController = new UserController();
        initUI();
    }

    private void initUI() {
        setTitle("Resume Builder - Login");
        setSize(480, 560);
        setMinimumSize(new Dimension(420, 520));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UITheme.bg());
        setLayout(new GridBagLayout());

        JPanel card = UITheme.cardPanel();
        card.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridwidth = 1; c.insets = new Insets(8, 4, 8, 4);
        c.fill = GridBagConstraints.HORIZONTAL;

        // Logo / Title
        JLabel logo = new JLabel("📄", SwingConstants.CENTER);
        logo.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        c.gridy = 0; c.anchor = GridBagConstraints.CENTER;
        card.add(logo, c);

        JLabel title = UITheme.titleLabel("Resume Builder");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        c.gridy = 1;
        card.add(title, c);

        JLabel subtitle = UITheme.bodyLabel("Sign in to build your professional resume");
        subtitle.setForeground(UITheme.muted());
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        c.gridy = 2; c.insets = new Insets(0, 4, 20, 4);
        card.add(subtitle, c);

        // Username
        c.insets = new Insets(8, 4, 4, 4);
        c.gridy = 3;
        card.add(UITheme.bodyLabel("Username"), c);
        usernameField = UITheme.styledField(20);
        c.gridy = 4;
        card.add(usernameField, c);

        // Password
        c.gridy = 5;
        card.add(UITheme.bodyLabel("Password"), c);
        passwordField = UITheme.styledPasswordField(20);
        c.gridy = 6;
        card.add(passwordField, c);

        // Status label
        statusLabel = new JLabel(" ");
        statusLabel.setFont(UITheme.FONT_SMALL);
        statusLabel.setForeground(UITheme.DANGER);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        c.gridy = 7; c.insets = new Insets(8, 4, 4, 4);
        card.add(statusLabel, c);

        // Login button
        JButton loginBtn = UITheme.primaryButton("Login");
        loginBtn.setPreferredSize(new Dimension(200, 42));
        c.gridy = 8; c.insets = new Insets(10, 4, 8, 4);
        card.add(loginBtn, c);

        // Register link
        JButton registerLink = new JButton("Don't have an account? Register here");
        registerLink.setBorderPainted(false);
        registerLink.setContentAreaFilled(false);
        registerLink.setForeground(UITheme.PRIMARY);
        registerLink.setFont(UITheme.FONT_SMALL);
        registerLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        c.gridy = 9; c.insets = new Insets(4, 4, 4, 4);
        card.add(registerLink, c);

        add(card);

        // Actions
        loginBtn.addActionListener(e -> doLogin());
        registerLink.addActionListener(e -> {
            new RegisterView().setVisible(true);
            dispose();
        });

        // Enter key triggers login
        KeyAdapter enterKey = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) doLogin();
            }
        };
        usernameField.addKeyListener(enterKey);
        passwordField.addKeyListener(enterKey);
    }

    private void doLogin() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        UserController.Result result = userController.login(username, password);
        if (result.success) {
            statusLabel.setForeground(UITheme.ACCENT);
            statusLabel.setText(result.message);
            new DashboardView().setVisible(true);
            dispose();
        } else {
            statusLabel.setForeground(UITheme.DANGER);
            statusLabel.setText(result.message);
        }
    }
}
