public class Teacher extends Person {
    private String specialty;

    public Teacher(String id, String fullName, String phone, String specialty) {
        super(id, fullName, phone);
        this.specialty = specialty;
    }

    public String getSpecialty() {
        if (specialty == null || specialty.equals("")) {
            return "Not specified";
        }
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    @Override
    public String toString() {
        return "ID: " + getId() + " - Teacher: " + getFullName() + " - Phone: " + getPhone() + " - Specialty: " + getSpecialty();
    }
}