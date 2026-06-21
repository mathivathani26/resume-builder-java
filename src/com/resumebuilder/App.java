package com.resumebuilder;

import com.resumebuilder.database.DatabaseConnection;
import com.resumebuilder.util.UITheme;
import com.resumebuilder.view.LoginView;

import javax.swing.*;

/**
 * ╔══════════════════════════════════════════════════════╗
 *  Resume Builder Desktop Application
 *  3rd Year CSE Mini Project
 *  Tech: Java Swing + MySQL + iText 5
 * ╚══════════════════════════════════════════════════════╝
 *
 * SETUP INSTRUCTIONS (Eclipse IDE):
 *  1. File → Import → Existing Projects into Workspace → select ResumeBuilder folder
 *  2. Right-click project → Build Path → Add External JARs:
 *       lib/mysql-connector-j-8.x.x.jar
 *       lib/itextpdf-5.5.13.jar
 *       lib/zxing-core-3.5.x.jar
 *       lib/zxing-javase-3.5.x.jar
 *  3. Run schema.sql in MySQL Workbench (database/schema.sql)
 *  4. Edit DB password in DatabaseConnection.java if needed
 *  5. Run this file as Java Application
 */
public class App {

    public static void main(String[] args) {
        // Set FlatLaf or system look-and-feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Fallback to default
        }

        // Smoother rendering
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        // Verify DB connection at startup
        if (DatabaseConnection.getInstance().getConnection() == null) {
            JOptionPane.showMessageDialog(null,
                "❌ Cannot connect to the database!\n\n" +
                "Please check:\n" +
                "  1. MySQL server is running\n" +
                "  2. Database 'resume_builder' exists (run schema.sql)\n" +
                "  3. Password in DatabaseConnection.java is correct\n",
                "Database Connection Error",
                JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        SwingUtilities.invokeLater(() -> new LoginView().setVisible(true));
    }
}
