
package hospital.management.system.model;

public class Patient extends Person {

    private String patientId;
    private String bloodGroup;
    private String address;

    public Patient(String patientId, String name, int age,
                   String gender, String contactNo,
                   String bloodGroup, String address) {

        super(name, age, gender, contactNo);

        this.patientId = patientId;
        this.bloodGroup = bloodGroup;
        this.address = address;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getAddress() {
        return address;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String getRole() {
        return "Patient";
    }
}
