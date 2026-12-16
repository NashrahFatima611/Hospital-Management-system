
package hospital.management.system.ui;

import hospital.management.system.model.MedicalRecord;
import hospital.management.system.service.Hospital;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MedicalRecordPanel extends JPanel {

    private Hospital hospital;

    private JTextField recordIdField;
    private JTextField patientIdField;
    private JTextField diagnosisField;
    private JTextField treatmentField;
    private JTextField historyField;

    private DefaultTableModel tableModel;

    public MedicalRecordPanel(Hospital hospital) {

        this.hospital = hospital;

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 248, 252));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel("Medical Records Management");
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(new Color(20, 45, 75));

        add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(4, 4, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder(
            "Medical Record Details"));
        form.setBackground(Color.WHITE);

        recordIdField = new JTextField();
        patientIdField = new JTextField();
        diagnosisField = new JTextField();
        treatmentField = new JTextField();
        historyField = new JTextField();

        form.add(new JLabel("Record ID:"));
        form.add(recordIdField);

        form.add(new JLabel("Patient ID:"));
        form.add(patientIdField);

        form.add(new JLabel("Diagnosis:"));
        form.add(diagnosisField);

        form.add(new JLabel("Treatment:"));
        form.add(treatmentField);

        form.add(new JLabel("Medical History:"));
        form.add(historyField);

        JButton addButton = new JButton("Add Record");
        JButton searchButton = new JButton("Search Records");
        JButton clearButton = new JButton("Clear Fields");

        form.add(addButton);
        form.add(searchButton);
        form.add(clearButton);

        tableModel = new DefaultTableModel(
            new String[]{
                "Record ID", "Patient ID", "Diagnosis",
                "Treatment", "Medical History"
            }, 0
        );

        JTable table = new JTable(tableModel);
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
            "Medical Records"));

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.add(form, BorderLayout.NORTH);
        center.add(scrollPane, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);

        addButton.addActionListener(e -> addRecord());
        searchButton.addActionListener(e -> searchRecords());
        clearButton.addActionListener(e -> clearFields());

        loadRecords();
    }

    private void addRecord() {

        String recordId = recordIdField.getText().trim();
        String patientId = patientIdField.getText().trim();
        String diagnosis = diagnosisField.getText().trim();
        String treatment = treatmentField.getText().trim();
        String history = historyField.getText().trim();

        if (recordId.isEmpty() || patientId.isEmpty()
                || diagnosis.isEmpty() || treatment.isEmpty()
                || history.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Please fill all fields!");
            return;
        }

        MedicalRecord record = new MedicalRecord(
            recordId, patientId, diagnosis, treatment, history
        );

        if (hospital.addMedicalRecord(record)) {

            JOptionPane.showMessageDialog(this,
                "Medical record added successfully!");

            loadRecords();
            clearFields();

        } else {

            JOptionPane.showMessageDialog(this,
                "Patient not found or Record ID already exists!");
        }
    }

    private void searchRecords() {

        String patientId = patientIdField.getText().trim();

        if (patientId.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter Patient ID!");
            return;
        }

        tableModel.setRowCount(0);

        for (MedicalRecord r :
                hospital.searchMedicalRecords(patientId)) {

            tableModel.addRow(new Object[]{
                r.getRecordId(),
                r.getPatientId(),
                r.getDiagnosis(),
                r.getTreatment(),
                r.getMedicalHistory()
            });
        }

        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                "No medical records found!");
        }
    }

    private void loadRecords() {

        tableModel.setRowCount(0);

        for (MedicalRecord r : hospital.getMedicalRecords()) {

            tableModel.addRow(new Object[]{
                r.getRecordId(),
                r.getPatientId(),
                r.getDiagnosis(),
                r.getTreatment(),
                r.getMedicalHistory()
            });
        }
    }

    private void clearFields() {

        recordIdField.setText("");
        patientIdField.setText("");
        diagnosisField.setText("");
        treatmentField.setText("");
        historyField.setText("");

        loadRecords();
    }
}
