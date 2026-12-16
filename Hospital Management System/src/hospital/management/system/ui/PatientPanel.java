
package hospital.management.system.ui;

import hospital.management.system.model.Patient;
import hospital.management.system.service.Hospital;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PatientPanel extends JPanel {

    private Hospital hospital;

    private JTextField idField, nameField, ageField;
    private JTextField genderField, contactField;
    private JTextField bloodField, addressField;

    private DefaultTableModel tableModel;
    private JTable patientTable;

    public PatientPanel(Hospital hospital) {
        this.hospital = hospital;

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 248, 252));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel("Patient Management");
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(new Color(20, 45, 75));
        add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(5, 4, 10, 10));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder("Patient Details"));

        idField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();
        genderField = new JTextField();
        contactField = new JTextField();
        bloodField = new JTextField();
        addressField = new JTextField();

        formPanel.add(new JLabel("Patient ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("Full Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Age:"));
        formPanel.add(ageField);
        formPanel.add(new JLabel("Gender:"));
        formPanel.add(genderField);

        formPanel.add(new JLabel("Contact No:"));
        formPanel.add(contactField);
        formPanel.add(new JLabel("Blood Group:"));
        formPanel.add(bloodField);

        formPanel.add(new JLabel("Address:"));
        formPanel.add(addressField);

        JButton addButton = new JButton("Add Patient");
        JButton updateButton = new JButton("Update Patient");
        JButton searchButton = new JButton("Search Patient");
        JButton deleteButton = new JButton("Delete Patient");
        JButton clearButton = new JButton("Clear Fields");

        formPanel.add(addButton);
formPanel.add(updateButton);
formPanel.add(searchButton);
formPanel.add(deleteButton);
formPanel.add(clearButton);

        tableModel = new DefaultTableModel(
            new String[]{"Patient ID", "Name", "Age", "Gender",
                "Contact", "Blood Group", "Address"}, 0
        );

        patientTable = new JTable(tableModel);
        patientTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(patientTable);
        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Patient Records")
        );

       JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
centerPanel.add(formPanel, BorderLayout.NORTH);
centerPanel.add(scrollPane, BorderLayout.CENTER);

add(centerPanel, BorderLayout.CENTER);

        addButton.addActionListener(e -> addPatient());
        updateButton.addActionListener(e -> updatePatient());
        searchButton.addActionListener(e -> searchPatient());
        deleteButton.addActionListener(e -> deletePatient());
        clearButton.addActionListener(e -> clearFields());

        loadPatients();
    }

    private void addPatient() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String gender = genderField.getText().trim();
            String contact = contactField.getText().trim();
            String blood = bloodField.getText().trim();
            String address = addressField.getText().trim();

            if (id.isEmpty() || name.isEmpty() ||
                ageField.getText().trim().isEmpty() ||
                gender.isEmpty() || contact.isEmpty() ||
                blood.isEmpty() || address.isEmpty()) {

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

            Patient patient = new Patient(
                id, name, age, gender, contact, blood, address
            );

            if (hospital.addPatient(patient)) {
                JOptionPane.showMessageDialog(this,
                    "Patient added successfully!");
                loadPatients();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Patient ID already exists!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Age must be a number.");
        }
    }

    private void updatePatient() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String gender = genderField.getText().trim();
            String contact = contactField.getText().trim();
            String blood = bloodField.getText().trim();
            String address = addressField.getText().trim();

            if (id.isEmpty() || name.isEmpty() ||
                ageField.getText().trim().isEmpty() ||
                gender.isEmpty() || contact.isEmpty() ||
                blood.isEmpty() || address.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Fill all fields before updating.");
                return;
            }

            int age = Integer.parseInt(ageField.getText().trim());

            if (age <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Please enter a valid age.");
                return;
            }

            boolean updated = hospital.updatePatient(
                id, name, age, gender, contact, blood, address
            );

            if (updated) {
                JOptionPane.showMessageDialog(this,
                    "Patient updated successfully!");
                loadPatients();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Patient not found!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Age must be a number.");
        }
    }

    private void searchPatient() {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Enter Patient ID to search.");
            return;
        }

        Patient p = hospital.searchPatient(id);

        if (p != null) {
            nameField.setText(p.getName());
            ageField.setText(String.valueOf(p.getAge()));
            genderField.setText(p.getGender());
            contactField.setText(p.getContactNo());
            bloodField.setText(p.getBloodGroup());
            addressField.setText(p.getAddress());

            JOptionPane.showMessageDialog(this,
                "Patient found!");
        } else {
            JOptionPane.showMessageDialog(this,
                "Patient not found!");
        }
    }

    private void deletePatient() {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Enter Patient ID to delete.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this patient?",
            "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            if (hospital.deletePatient(id)) {
                JOptionPane.showMessageDialog(this,
                    "Patient deleted successfully!");
                loadPatients();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Patient not found!");
            }
        }
    }

    private void loadPatients() {
        tableModel.setRowCount(0);

        for (Patient p : hospital.getPatients()) {
            tableModel.addRow(new Object[]{
                p.getPatientId(),
                p.getName(),
                p.getAge(),
                p.getGender(),
                p.getContactNo(),
                p.getBloodGroup(),
                p.getAddress()
            });
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        genderField.setText("");
        contactField.setText("");
        bloodField.setText("");
        addressField.setText("");
    }
}
