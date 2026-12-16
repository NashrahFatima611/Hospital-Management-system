
package hospital.management.system.service;

import hospital.management.system.model.*;
import java.util.ArrayList;
import java.io.*;

public class Hospital implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final String FILE_NAME = "hospital_data.ser";

    private ArrayList<Patient> patients = new ArrayList<>();
    private ArrayList<Doctor> doctors = new ArrayList<>();
    private ArrayList<Appointment> appointments = new ArrayList<>();
    private ArrayList<MedicalRecord> medicalRecords = new ArrayList<>();

    public Hospital() {
        loadData();
    }

    private void saveData() {
        try (ObjectOutputStream out =
                new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            out.writeObject(this);

        } catch (IOException e) {
            System.out.println("Error saving hospital data: " + e.getMessage());
        }
    }

    private void loadData() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream in =
                new ObjectInputStream(new FileInputStream(file))) {

            Hospital saved = (Hospital) in.readObject();

            patients = saved.patients;
            doctors = saved.doctors;
            appointments = saved.appointments;
            medicalRecords = saved.medicalRecords;

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading hospital data: " + e.getMessage());
        }
    }

    public boolean addPatient(Patient patient) {
        if (searchPatient(patient.getPatientId()) != null) return false;
        patients.add(patient);
        saveData();
        return true;
    }

    public Patient searchPatient(String patientId) {
        for (Patient p : patients)
            if (p.getPatientId().equalsIgnoreCase(patientId)) return p;
        return null;
    }

    public boolean updatePatient(String patientId, String name, int age,
            String gender, String contactNo, String bloodGroup, String address) {

        Patient p = searchPatient(patientId);
        if (p == null) return false;

        p.setName(name);
        p.setAge(age);
        p.setGender(gender);
        p.setContactNo(contactNo);
        p.setBloodGroup(bloodGroup);
        p.setAddress(address);

        saveData();
        return true;
    }

    public boolean deletePatient(String patientId) {
        Patient p = searchPatient(patientId);
        if (p == null) return false;

        patients.remove(p);
        saveData();
        return true;
    }

    public ArrayList<Patient> getPatients() {
        return new ArrayList<>(patients);
    }

    public boolean addDoctor(Doctor doctor) {
        if (searchDoctor(doctor.getDoctorId()) != null) return false;

        doctors.add(doctor);
        saveData();
        return true;
    }

    public Doctor searchDoctor(String doctorId) {
        for (Doctor d : doctors)
            if (d.getDoctorId().equalsIgnoreCase(doctorId)) return d;
        return null;
    }

    public boolean updateDoctor(String doctorId, String name, int age,
            String gender, String contactNo, String specialization,
            String availability) {

        Doctor d = searchDoctor(doctorId);
        if (d == null) return false;

        d.setName(name);
        d.setAge(age);
        d.setGender(gender);
        d.setContactNo(contactNo);
        d.setSpecialization(specialization);
        d.setAvailability(availability);

        saveData();
        return true;
    }

    public boolean deleteDoctor(String doctorId) {
        Doctor d = searchDoctor(doctorId);
        if (d == null) return false;

        doctors.remove(d);
        saveData();
        return true;
    }

    public ArrayList<Doctor> getDoctors() {
        return new ArrayList<>(doctors);
    }

    public boolean bookAppointment(Appointment appointment) {
        if (searchPatient(appointment.getPatientId()) == null) return false;
        if (searchDoctor(appointment.getDoctorId()) == null) return false;
        if (searchAppointment(appointment.getAppointmentId()) != null) return false;

        appointments.add(appointment);
        saveData();
        return true;
    }

    public Appointment searchAppointment(String appointmentId) {
        for (Appointment a : appointments)
            if (a.getAppointmentId().equalsIgnoreCase(appointmentId)) return a;
        return null;
    }

    public boolean cancelAppointment(String appointmentId) {
        Appointment a = searchAppointment(appointmentId);

        if (a == null || a.getStatus().equals("Cancelled")) return false;

        a.cancelAppointment();
        saveData();
        return true;
    }

    public ArrayList<Appointment> getAppointments() {
        return new ArrayList<>(appointments);
    }

    public boolean addMedicalRecord(MedicalRecord record) {
        if (searchPatient(record.getPatientId()) == null) return false;

        for (MedicalRecord r : medicalRecords) {
            if (r.getRecordId().equalsIgnoreCase(record.getRecordId()))
                return false;
        }

        medicalRecords.add(record);
        saveData();
        return true;
    }

    public ArrayList<MedicalRecord> getMedicalRecords() {
        return new ArrayList<>(medicalRecords);
    }

    public ArrayList<MedicalRecord> searchMedicalRecords(String patientId) {
        ArrayList<MedicalRecord> results = new ArrayList<>();

        for (MedicalRecord r : medicalRecords) {
            if (r.getPatientId().equalsIgnoreCase(patientId))
                results.add(r);
        }

        return results;
    }

    public int getTotalPatients() {
        return patients.size();
    }

    public int getTotalDoctors() {
        return doctors.size();
    }

    public int getTotalAppointments() {
        return appointments.size();
    }

    public int getTotalMedicalRecords() {
        return medicalRecords.size();
    }
}
