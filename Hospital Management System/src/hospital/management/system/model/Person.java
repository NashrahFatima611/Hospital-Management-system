
package hospital.management.system.model;

public abstract class Person implements java.io.Serializable {

    private String name;
    private int age;
    private String gender;
    private String contactNo;

    public Person(String name, int age, String gender, String contactNo) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contactNo = contactNo;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public abstract String getRole();
}
