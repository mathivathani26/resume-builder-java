package com.resumebuilder.util;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

/**
 * Centralized UI Theme constants and factory methods.
 * Supports Light and Dark modes.
 */
public class UITheme {

    // ── Palette ──────────────────────────────────────────────
    public static final Color PRIMARY       = new Color(37, 99, 235);    // Blue
    public static final Color PRIMARY_DARK  = new Color(29, 78, 216);
    public static final Color ACCENT        = new Color(16, 185, 129);   // Green
    public static final Color DANGER        = new Color(239, 68, 68);    // Red
    public static final Color WARNING       = new Color(245, 158, 11);   // Amber

    // Light Mode
    public static final Color BG_LIGHT      = new Color(248, 250, 252);
    public static final Color CARD_LIGHT    = Color.WHITE;
    public static final Color TEXT_LIGHT    = new Color(15, 23, 42);
    public static final Color MUTED_LIGHT   = new Color(100, 116, 139);
    public static final Color BORDER_LIGHT  = new Color(226, 232, 240);

    // Dark Mode
    public static final Color BG_DARK       = new Color(15, 23, 42);
    public static final Color CARD_DARK     = new Color(30, 41, 59);
    public static final Color TEXT_DARK     = new Color(248, 250, 252);
    public static final Color MUTED_DARK    = new Color(148, 163, 184);
    public static final Color BORDER_DARK   = new Color(51, 65, 85);

    // ── Fonts ────────────────────────────────────────────────
    public static final Font FONT_TITLE   = new Font("Segoe UI", Font.BOLD,  22);
    public static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD,  16);
    public static final Font FONT_BODY    = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_SMALL   = new Font("Segoe UI", Font.PLAIN, 11);
    public static final Font FONT_BUTTON  = new Font("Segoe UI", Font.BOLD,  13);

    // ── State ────────────────────────────────────────────────
    private static boolean darkMode = false;

    public static void setDarkMode(boolean dark) { darkMode = dark; }
    public static boolean isDarkMode() { return darkMode; }

    // ── Dynamic colors ───────────────────────────────────────
    public static Color bg()     { return darkMode ? BG_DARK     : BG_LIGHT;    }
    public static Color card()   { return darkMode ? CARD_DARK   : CARD_LIGHT;  }
    public static Color text()   { return darkMode ? TEXT_DARK   : TEXT_LIGHT;  }
    public static Color muted()  { return darkMode ? MUTED_DARK  : MUTED_LIGHT; }
    public static Color border() { return darkMode ? BORDER_DARK : BORDER_LIGHT;}

    // ── Factory methods ──────────────────────────────────────

    public static JButton primaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setBackground(PRIMARY);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(150, 38));
        return btn;
    }

    public static JButton dangerButton(String text) {
        JButton btn = primaryButton(text);
        btn.setBackground(DANGER);
        return btn;
    }

    public static JButton accentButton(String text) {
        JButton btn = primaryButton(text);
        btn.setBackground(ACCENT);
        return btn;
    }

    public static JButton outlineButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setBackground(card());
        btn.setForeground(PRIMARY);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(PRIMARY, 2));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(150, 38));
        return btn;
    }

    public static JTextField styledField(int cols) {
        JTextField f = new JTextField(cols);
        f.setFont(FONT_BODY);
        f.setBackground(card());
        f.setForeground(text());
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(border(), 1),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        return f;
    }

    public static JPasswordField styledPasswordField(int cols) {
        JPasswordField f = new JPasswordField(cols);
        f.setFont(FONT_BODY);
        f.setBackground(card());
        f.setForeground(text());
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(border(), 1),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        return f;
    }

    public static JTextArea styledArea(int rows, int cols) {
        JTextArea a = new JTextArea(rows, cols);
        a.setFont(FONT_BODY);
        a.setBackground(card());
        a.setForeground(text());
        a.setLineWrap(true);
        a.setWrapStyleWord(true);
        a.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
        return a;
    }

    public static JLabel label(String text, Font font) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(font);
        lbl.setForeground(UITheme.text());
        return lbl;
    }

    public static JLabel titleLabel(String text) {
        return label(text, FONT_TITLE);
    }

    public static JLabel headingLabel(String text) {
        return label(text, FONT_HEADING);
    }

    public static JLabel bodyLabel(String text) {
        return label(text, FONT_BODY);
    }

    public static JPanel cardPanel() {
        JPanel p = new JPanel();
        p.setBackground(card());
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(border(), 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        return p;
    }

    public static JScrollPane scrollPane(Component comp) {
        JScrollPane sp = new JScrollPane(comp);
        sp.setBorder(BorderFactory.createLineBorder(border(), 1));
        sp.getViewport().setBackground(card());
        return sp;
    }

    public static void applyToFrame(JFrame frame) {
        frame.getContentPane().setBackground(bg());
    }
}
