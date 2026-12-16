
package hospital.management.system;

import hospital.management.system.service.Hospital;
import hospital.management.system.ui.PatientPanel;
import hospital.management.system.ui.DoctorPanel;
import hospital.management.system.ui.AppointmentPanel;
import hospital.management.system.ui.MedicalRecordPanel;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    private Hospital hospital = new Hospital();

    private CardLayout cardLayout;
   private JPanel dashboardPanel;
   private JPanel mainContent;

    public Main() {

        setTitle("Hospital Management System");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(new Color(20, 45, 75));
        header.setPreferredSize(new Dimension(1100, 90));

        JLabel title = new JLabel("  HOSPITAL MANAGEMENT SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 26));

        JLabel subtitle = new JLabel("  Hospital Administration Dashboard");
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));

        header.add(title);
        header.add(subtitle);

        add(header, BorderLayout.NORTH);

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(6, 1, 5, 10));
        sidebar.setBackground(new Color(20, 45, 75));
        sidebar.setPreferredSize(new Dimension(210, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JButton dashboardButton = createButton("Dashboard");
        JButton patientButton = createButton("Patient Management");
        JButton doctorButton = createButton("Doctor Management");
        JButton appointmentButton = createButton("Appointments");
        JButton recordsButton = createButton("Medical Records");
        JButton exitButton = createButton("Exit");

        sidebar.add(dashboardButton);
        sidebar.add(patientButton);
        sidebar.add(doctorButton);
        sidebar.add(appointmentButton);
        sidebar.add(recordsButton);
        sidebar.add(exitButton);

        add(sidebar, BorderLayout.WEST);

        // Main Screens
        cardLayout = new CardLayout();
        mainContent = new JPanel(cardLayout);

        dashboardPanel = createDashboardPanel();
mainContent.add(dashboardPanel, "DASHBOARD");
        mainContent.add(new PatientPanel(hospital), "PATIENTS");
        mainContent.add(new DoctorPanel(hospital), "DOCTORS");
        mainContent.add(new AppointmentPanel(hospital), "APPOINTMENTS");
        mainContent.add(new MedicalRecordPanel(hospital), "RECORDS");
        

        add(mainContent, BorderLayout.CENTER);

        // Button Actions
        dashboardButton.addActionListener(e -> {
    refreshDashboard();
    cardLayout.show(mainContent, "DASHBOARD");
});

      patientButton.addActionListener(e -> {
    refreshDashboard();
    cardLayout.show(mainContent, "PATIENTS");
});

      doctorButton.addActionListener(e -> {
    refreshDashboard();
    cardLayout.show(mainContent, "DOCTORS");
});

      appointmentButton.addActionListener(e -> {
    refreshDashboard();
    cardLayout.show(mainContent, "APPOINTMENTS");
});

     recordsButton.addActionListener(e -> {
    refreshDashboard();
    cardLayout.show(mainContent, "RECORDS");
});
        exitButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to exit?",
                "Exit", JOptionPane.YES_NO_OPTION);

            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }

    private JPanel createDashboardPanel() {

        JPanel content = new JPanel(new GridLayout(2, 1, 10, 10));
        content.setBackground(new Color(240, 244, 248));
        content.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel welcome = new JLabel(
            "Welcome to Hospital Management System",
            SwingConstants.CENTER
        );

        welcome.setFont(new Font("Arial", Font.BOLD, 25));
        welcome.setForeground(new Color(20, 45, 75));

        JPanel cards = new JPanel(new GridLayout(1, 3, 20, 20));
        cards.setOpaque(false);

      cards.add(createCard("TOTAL PATIENTS",
    String.valueOf(hospital.getTotalPatients())));

cards.add(createCard("TOTAL DOCTORS",
    String.valueOf(hospital.getTotalDoctors())));

cards.add(createCard("APPOINTMENTS",
    String.valueOf(hospital.getTotalAppointments())));

        content.add(welcome);
        content.add(cards);

        return content;
    }
private void refreshDashboard() {
    mainContent.remove(dashboardPanel);

    dashboardPanel = createDashboardPanel();

    mainContent.add(dashboardPanel, "DASHBOARD");

    mainContent.revalidate();
    mainContent.repaint();
}
    private JButton createButton(String text) {

        JButton button = new JButton(text);
        button.setBackground(new Color(35, 65, 100));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);

        return button;
    }

    private JPanel createCard(String heading, String number) {

        JPanel card = new JPanel(new GridLayout(2, 1));
        card.setBackground(Color.WHITE);
        card.setBorder(
            BorderFactory.createLineBorder(new Color(200, 210, 220))
        );

        JLabel name = new JLabel(heading, SwingConstants.CENTER);
        name.setFont(new Font("Arial", Font.BOLD, 16));
        name.setForeground(new Color(70, 85, 100));

        JLabel value = new JLabel(number, SwingConstants.CENTER);
        value.setFont(new Font("Arial", Font.BOLD, 32));
        value.setForeground(new Color(20, 120, 170));

        card.add(name);
        card.add(value);
  
        return card;
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new hospital.management.system.ui.LoginFrame().setVisible(true);
        });
    }
}
