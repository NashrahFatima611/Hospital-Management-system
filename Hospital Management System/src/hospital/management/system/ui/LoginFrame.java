
package hospital.management.system.ui;

import hospital.management.system.Main;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {

        setTitle("Hospital Management System - Login");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        // Left panel
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(20, 45, 75));
        leftPanel.setLayout(new GridBagLayout());

        JLabel hospitalIcon = new JLabel("✚");
        hospitalIcon.setFont(new Font("Arial", Font.BOLD, 75));
        hospitalIcon.setForeground(Color.WHITE);

        JLabel hospitalName = new JLabel("CITY CARE");
        hospitalName.setFont(new Font("Arial", Font.BOLD, 30));
        hospitalName.setForeground(Color.WHITE);

        JLabel hospitalText = new JLabel("HOSPITAL MANAGEMENT SYSTEM");
        hospitalText.setFont(new Font("Arial", Font.PLAIN, 13));
        hospitalText.setForeground(Color.WHITE);

        JPanel branding = new JPanel(new GridLayout(3, 1, 5, 5));
        branding.setOpaque(false);
        branding.add(hospitalIcon);
        branding.add(hospitalName);
        branding.add(hospitalText);

        leftPanel.add(branding);

        // Right panel
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setLayout(null);

        JLabel loginTitle = new JLabel("Welcome Back!");
        loginTitle.setFont(new Font("Arial", Font.BOLD, 27));
        loginTitle.setForeground(new Color(20, 45, 75));
        loginTitle.setBounds(45, 65, 300, 40);

        JLabel subtitle = new JLabel("Please login to continue");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setBounds(45, 105, 300, 25);

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setBounds(45, 160, 300, 25);

        usernameField = new JTextField();
        usernameField.setBounds(45, 190, 300, 38);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(45, 245, 300, 25);

        passwordField = new JPasswordField();
        passwordField.setBounds(45, 275, 300, 38);

        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(45, 345, 300, 42);
        loginButton.setBackground(new Color(20, 120, 170));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 15));
        loginButton.setFocusPainted(false);

        JLabel footer = new JLabel("Secure Hospital Administration Portal");
        footer.setBounds(45, 415, 330, 25);
        footer.setForeground(Color.GRAY);
        footer.setFont(new Font("Arial", Font.PLAIN, 11));

        loginButton.addActionListener(e -> login());

        passwordField.addActionListener(e -> login());

        rightPanel.add(loginTitle);
        rightPanel.add(subtitle);
        rightPanel.add(usernameLabel);
        rightPanel.add(usernameField);
        rightPanel.add(passwordLabel);
        rightPanel.add(passwordField);
        rightPanel.add(loginButton);
        rightPanel.add(footer);

        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel);
    }

    private void login() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.equals("admin") &&
            password.equals("admin123")) {

            JOptionPane.showMessageDialog(
                this,
                "Login Successful! Welcome to the Hospital System."
            );

            this.dispose();

            new Main().setVisible(true);

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Invalid Username or Password!",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
