
package hospital.management.system.ui;

import hospital.management.system.model.Appointment;
import hospital.management.system.service.Hospital;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AppointmentPanel extends JPanel {

    private Hospital hospital;
    private JTextField idField, patientField, doctorField;
    private JTextField dateField, timeField;
    private DefaultTableModel tableModel;

    public AppointmentPanel(Hospital hospital) {

        this.hospital = hospital;
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 248, 252));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel("Appointment Management");
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(new Color(20, 45, 75));
        add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(4, 4, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder("Appointment Details"));
        form.setBackground(Color.WHITE);

        idField = new JTextField();
        patientField = new JTextField();
        doctorField = new JTextField();
        dateField = new JTextField();
        timeField = new JTextField();

        form.add(new JLabel("Appointment ID:"));
        form.add(idField);
        form.add(new JLabel("Patient ID:"));
        form.add(patientField);

        form.add(new JLabel("Doctor ID:"));
        form.add(doctorField);
        form.add(new JLabel("Date (DD-MM-YYYY):"));
        form.add(dateField);

        form.add(new JLabel("Time:"));
        form.add(timeField);

        JButton bookButton = new JButton("Book Appointment");
        JButton cancelButton = new JButton("Cancel Appointment");
        JButton clearButton = new JButton("Clear");

        form.add(bookButton);
        form.add(cancelButton);
        form.add(clearButton);

        tableModel = new DefaultTableModel(
            new String[]{"Appointment ID", "Patient ID", "Doctor ID",
                "Date", "Time", "Status"}, 0
        );

        JTable table = new JTable(tableModel);
        table.setRowHeight(25);

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.add(form, BorderLayout.NORTH);
        center.add(new JScrollPane(table), BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);

        bookButton.addActionListener(e -> bookAppointment());
        cancelButton.addActionListener(e -> cancelAppointment());
        clearButton.addActionListener(e -> clearFields());

        loadAppointments();
    }

    private void bookAppointment() {

        String id = idField.getText().trim();
        String patient = patientField.getText().trim();
        String doctor = doctorField.getText().trim();
        String date = dateField.getText().trim();
        String time = timeField.getText().trim();

        if (id.isEmpty() || patient.isEmpty() || doctor.isEmpty()
                || date.isEmpty() || time.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill all fields!");
            return;
        }

        Appointment appointment =
            new Appointment(id, patient, doctor, date, time);

        if (hospital.bookAppointment(appointment)) {
            JOptionPane.showMessageDialog(this,
                "Appointment booked successfully!");
            loadAppointments();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this,
                "Invalid Patient ID, Doctor ID or duplicate Appointment ID!");
        }
    }

    private void cancelAppointment() {

        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Enter Appointment ID!");
            return;
        }

        if (hospital.cancelAppointment(id)) {
            JOptionPane.showMessageDialog(this,
                "Appointment cancelled successfully!");
            loadAppointments();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this,
                "Appointment not found or already cancelled!");
        }
    }

    private void loadAppointments() {

        tableModel.setRowCount(0);

        for (Appointment a : hospital.getAppointments()) {
            tableModel.addRow(new Object[]{
                a.getAppointmentId(),
                a.getPatientId(),
                a.getDoctorId(),
                a.getAppointmentDate(),
                a.getAppointmentTime(),
                a.getStatus()
            });
        }
    }

    private void clearFields() {
        idField.setText("");
        patientField.setText("");
        doctorField.setText("");
        dateField.setText("");
        timeField.setText("");
    }
}
