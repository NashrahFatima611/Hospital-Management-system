
package hospital.management.system.model;

public class Doctor extends Person {

    private String doctorId;
    private String specialization;
    private String availability;

    public Doctor(String doctorId, String name, int age,
                  String gender, String contactNo,
                  String specialization, String availability) {

        super(name, age, gender, contactNo);

        this.doctorId = doctorId;
        this.specialization = specialization;
        this.availability = availability;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getAvailability() {
        return availability;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    @Override
    public String getRole() {
        return "Doctor";
    }
}
