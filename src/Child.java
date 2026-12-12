/**
 * A child in the kindergarten (UC-02). It is not a user, so it does not extend Person.
 *
 * @author Saleh
 * @version 2.0
 */
public class Child {
    private String id;
    private String fullName;
    private int age;
    private Parent parent;
    private String attendanceStatus;
    private String allergies;
    private String healthNotes;
    private double tuitionFee;
    private Classroom classroom;

    /**
     * Creates a child with no known allergies.
     *
     * @param id       the child's ID
     * @param fullName the child's full name
     * @param age      the age, from 1 to 6
     * @param parent   the child's parent
     * @throws InvalidDataException if the name is empty or the age is wrong
     */
    public Child(String id, String fullName, int age, Parent parent) throws InvalidDataException {
        this(id, fullName, age, parent, "None");
    }

    /**
     * Creates a child with allergies information.
     *
     * @param id        the child's ID
     * @param fullName  the child's full name
     * @param age       the age, from 1 to 6
     * @param parent    the child's parent
     * @param allergies the child's allergies
     * @throws InvalidDataException if the name is empty or the age is wrong
     */
    public Child(String id, String fullName, int age, Parent parent, String allergies)
            throws InvalidDataException {
        if (fullName == null || fullName.equals("")) {
            throw new InvalidDataException("Child name cannot be empty.");
        }
        if (age < 1 || age > 6) {
            throw new InvalidDataException("Child age must be from 1 to 6.");
        }
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.parent = parent;
        this.allergies = allergies;
        this.attendanceStatus = "Not recorded";
        this.healthNotes = "None";
        this.tuitionFee = 0;
        this.classroom = null;
    }

    /** @return the child's ID */
    public String getId() {
        return id;
    }

    /** @return the child's full name */
    public String getFullName() {
        return fullName;
    }

    /** @param fullName the new full name */
    public void setFullName(String fullName) {
        if (fullName == null || fullName.equals("")) {
            System.out.println("Error: name cannot be empty.");
        } else {
            this.fullName = fullName;
        }
    }

    /** @return the child's age */
    public int getAge() {
        return age;
    }

    /** @param age the new age, from 1 to 6 */
    public void setAge(int age) {
        if (age < 1 || age > 6) {
            System.out.println("Error: age must be from 1 to 6.");
        } else {
            this.age = age;
        }
    }

    /** @return the child's parent */
    public Parent getParent() {
        return parent;
    }

    /** @param parent the new parent */
    public void setParent(Parent parent) {
        this.parent = parent;
    }

    /** @return the last attendance status */
    public String getAttendanceStatus() {
        return attendanceStatus;
    }

    /** @param attendanceStatus the new attendance status */
    public void setAttendanceStatus(String attendanceStatus) {
        this.attendanceStatus = attendanceStatus;
    }

    /** @return the child's allergies */
    public String getAllergies() {
        return allergies;
    }

    /** @param allergies the child's allergies */
    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    /** @return the child's health notes */
    public String getHealthNotes() {
        return healthNotes;
    }

    /** @param healthNotes the new health notes */
    public void setHealthNotes(String healthNotes) {
        this.healthNotes = healthNotes;
    }

    /** @return the tuition fee */
    public double getTuitionFee() {
        return tuitionFee;
    }

    /** @param tuitionFee the new tuition fee */
    public void setTuitionFee(double tuitionFee) {
        this.tuitionFee = tuitionFee;
    }

    /** @return the child's classroom, or null if not enrolled */
    public Classroom getClassroom() {
        return classroom;
    }

    /** @param classroom the child's classroom */
    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    /**
     * Two children are equal if they have the same ID.
     *
     * @param otherObject the object to compare with
     * @return true if both have the same ID
     */
    @Override
    public boolean equals(Object otherObject) {
        if (otherObject == null) {
            return false;
        } else if (getClass() != otherObject.getClass()) {
            return false;
        } else {
            Child otherChild = (Child) otherObject;
            return id.equals(otherChild.id);
        }
    }

    /** @return the child's data as text */
    @Override
    public String toString() {
        String parentName = "No parent";
        if (parent != null) {
            parentName = parent.getFullName();
        }
        return "Child: " + fullName + " (ID: " + id + ", Age: " + age + ", Parent: " + parentName + ")";
    }
}
