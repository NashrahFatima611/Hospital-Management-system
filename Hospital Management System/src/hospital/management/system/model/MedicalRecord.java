
package hospital.management.system.model;

public class MedicalRecord implements java.io.Serializable {

    private String recordId;
    private String patientId;
    private String diagnosis;
    private String treatment;
    private String medicalHistory;

    // Constructor
    public MedicalRecord(String recordId, String patientId,
                         String diagnosis, String treatment,
                         String medicalHistory) {

        this.recordId = recordId;
        this.patientId = patientId;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
        this.medicalHistory = medicalHistory;
    }

    // Getters
    public String getRecordId() {
        return recordId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getTreatment() {
        return treatment;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    // Setters
    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public void setTreatment(String treatment) {
        this.treatment = treatment;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }
}
