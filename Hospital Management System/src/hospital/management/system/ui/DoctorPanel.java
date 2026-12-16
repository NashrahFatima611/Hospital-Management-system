
package hospital.management.system.ui;

import hospital.management.system.model.Doctor;
import hospital.management.system.service.Hospital;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DoctorPanel extends JPanel {

    private Hospital hospital;

    private JTextField idField, nameField, ageField;
    private JTextField genderField, contactField;
    private JTextField specializationField, availabilityField;

    private DefaultTableModel tableModel;

    public DoctorPanel(Hospital hospital) {

        this.hospital = hospital;

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 248, 252));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel("Doctor Management");
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(new Color(20, 45, 75));

        add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(5, 4, 10, 10));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder("Doctor Details"));

        idField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();
        genderField = new JTextField();
        contactField = new JTextField();
        specializationField = new JTextField();
        availabilityField = new JTextField();

        formPanel.add(new JLabel("Doctor ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("Full Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Age:"));
        formPanel.add(ageField);
        formPanel.add(new JLabel("Gender:"));
        formPanel.add(genderField);

        formPanel.add(new JLabel("Contact No:"));
        formPanel.add(contactField);
        formPanel.add(new JLabel("Specialization:"));
        formPanel.add(specializationField);

        formPanel.add(new JLabel("Availability:"));
        formPanel.add(availabilityField);

        JButton addButton = new JButton("Add Doctor");
        JButton updateButton = new JButton("Update Doctor");
        JButton searchButton = new JButton("Search Doctor");
        JButton deleteButton = new JButton("Delete Doctor");
        JButton clearButton = new JButton("Clear Fields");

        formPanel.add(addButton);
        formPanel.add(updateButton);
        formPanel.add(searchButton);
        formPanel.add(deleteButton);
        formPanel.add(clearButton);

        tableModel = new DefaultTableModel(
            new String[]{"Doctor ID", "Name", "Age", "Gender",
                "Contact", "Specialization", "Availability"}, 0
        );

        JTable doctorTable = new JTable(tableModel);
        doctorTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(doctorTable);
        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Doctor Records")
        );

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.add(formPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        addButton.addActionListener(e -> addDoctor());
        updateButton.addActionListener(e -> updateDoctor());
        searchButton.addActionListener(e -> searchDoctor());
        deleteButton.addActionListener(e -> deleteDoctor());
        clearButton.addActionListener(e -> clearFields());

        loadDoctors();
    }

    private void addDoctor() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String gender = genderField.getText().trim();
            String contact = contactField.getText().trim();
            String specialization = specializationField.getText().trim();
            String availability = availabilityField.getText().trim();

            if (id.isEmpty() || name.isEmpty() ||
                ageField.getText().trim().isEmpty() ||
                gender.isEmpty() || contact.isEmpty() ||
                specialization.isEmpty() || availability.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please fill all fields.");
                return;
            }

            int age = Integer.parseInt(ageField.getText().trim());

            if (age <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Please enter a valid age.");
                return;
            }

            Doctor doctor = new Doctor(id, name, age, gender,
                contact, specialization, availability);

            if (hospital.addDoctor(doctor)) {
                JOptionPane.showMessageDialog(this,
                    "Doctor added successfully!");
                loadDoctors();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Doctor ID already exists!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Age must be a number.");
        }
    }

    private void searchDoctor() {
        String id = idField.getText().trim();

        Doctor d = hospital.searchDoctor(id);

        if (d == null) {
            JOptionPane.showMessageDialog(this, "Doctor not found!");
            return;
        }

        nameField.setText(d.getName());
        ageField.setText(String.valueOf(d.getAge()));
        genderField.setText(d.getGender());
        contactField.setText(d.getContactNo());
        specializationField.setText(d.getSpecialization());
        availabilityField.setText(d.getAvailability());

        JOptionPane.showMessageDialog(this, "Doctor found!");
    }

    private void updateDoctor() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String gender = genderField.getText().trim();
            String contact = contactField.getText().trim();
            String specialization = specializationField.getText().trim();
            String availability = availabilityField.getText().trim();

            if (id.isEmpty() || name.isEmpty() ||
                ageField.getText().trim().isEmpty() ||
                gender.isEmpty() || contact.isEmpty() ||
                specialization.isEmpty() || availability.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please fill all fields.");
                return;
            }

            int age = Integer.parseInt(ageField.getText().trim());

            if (age <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Please enter a valid age.");
                return;
            }

            boolean updated = hospital.updateDoctor(id, name, age,
                gender, contact, specialization, availability);

            if (updated) {
                JOptionPane.showMessageDialog(this,
                    "Doctor updated successfully!");
                loadDoctors();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Doctor not found!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Age must be a number.");
        }
    }

    private void deleteDoctor() {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Enter Doctor ID first.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this doctor?",
            "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            if (hospital.deleteDoctor(id)) {
                JOptionPane.showMessageDialog(this,
                    "Doctor deleted successfully!");
                loadDoctors();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Doctor not found!");
            }
        }
    }

    private void loadDoctors() {
        tableModel.setRowCount(0);

        for (Doctor d : hospital.getDoctors()) {
            tableModel.addRow(new Object[]{
                d.getDoctorId(), d.getName(), d.getAge(),
                d.getGender(), d.getContactNo(),
                d.getSpecialization(), d.getAvailability()
            });
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        genderField.setText("");
        contactField.setText("");
        specializationField.setText("");
        availabilityField.setText("");
    }
}
