/**
 * The director manages classrooms, teachers, enrollment and reports.
 *
 * @author Saleh
 * @version 2.0
 */
public class Director extends Person implements Reportable {
    private String office;

    /**
     * Creates a director.
     *
     * @param id       the ID
     * @param fullName the full name
     * @param phone    the phone number
     * @param office   the office name
     */
    public Director(String id, String fullName, String phone, String office) {
        super(id, fullName, phone);
        this.office = office;
    }

    /** @return the office name */
    public String getOffice() {
        return office;
    }

    /** @param office the new office name */
    public void setOffice(String office) {
        if (office == null || office.equals("")) {
            System.out.println("Error: office cannot be empty.");
        } else {
            this.office = office;
        }
    }

    /**
     * Creates a new classroom (UC-04).
     *
     * @param id       the classroom ID
     * @param name     the classroom name
     * @param capacity the number of places
     * @param ageGroup the age group, for example "4-5 years"
     * @return the new classroom
     */
    public Classroom createClassroom(String id, String name, int capacity, String ageGroup) {
        Classroom classroom = new Classroom(id, name, capacity, ageGroup);
        DatabaseManager.saveClassroom(classroom);
        System.out.println("Classroom created: " + classroom.getName());
        return classroom;
    }

    /**
     * Adds a new child profile to the system (UC-02).
     *
     * @param child the child
     */
    public void addChildProfile(Child child) {
        if (child == null) {
            System.out.println("Error: child is missing.");
        } else {
            DatabaseManager.saveChild(child);
            System.out.println("Child profile saved: " + child.getFullName());
        }
    }

    /**
     * Assigns a teacher to a classroom (UC-05).
     *
     * @param teacher   the teacher
     * @param classroom the classroom
     */
    public void assignTeacher(Teacher teacher, Classroom classroom) {
        if (teacher == null || classroom == null) {
            System.out.println("Error: teacher or classroom is missing.");
        } else {
            classroom.setTeacher(teacher);
            DatabaseManager.saveClassroom(classroom);
            System.out.println(teacher.getFullName() + " assigned to " + classroom.getName());
        }
    }

    /**
     * Accepts a child's enrollment and adds him to a classroom (UC-03).
     *
     * @param child     the child
     * @param classroom the classroom
     * @throws InvalidDataException if the child cannot be added
     */
    public void approveEnrollment(Child child, Classroom classroom) throws InvalidDataException {
        if (classroom == null) {
            throw new InvalidDataException("Classroom is missing.");
        }
        classroom.addChild(child);
        DatabaseManager.saveChild(child);
        System.out.println("Enrollment approved: " + child.getFullName() + " in " + classroom.getName());
    }

    /**
     * Adds a health note to a child's record (UC-10).
     *
     * @param child the child
     * @param note  the health note
     */
    public void addHealthNote(Child child, String note) {
        if (child == null || note == null || note.equals("")) {
            System.out.println("Error: child or note is missing.");
        } else {
            child.setHealthNotes(note);
            DatabaseManager.saveChild(child);
            System.out.println("Health note saved for " + child.getFullName());
        }
    }

    /**
     * Sends an announcement to a parent (UC-13).
     *
     * @param parent  the parent
     * @param message the message
     */
    public void sendAnnouncement(Parent parent, String message) {
        if (parent == null || message == null || message.equals("")) {
            System.out.println("Error: parent or message is missing.");
        } else {
            parent.receiveNotification("From Director: " + message);
            DatabaseManager.saveAnnouncement(parent, "Director", message);
        }
    }

    /**
     * Deletes a child and his records from the system.
     *
     * @param child the child to delete
     * @throws InvalidDataException if the child is missing
     */
    public void deleteChild(Child child) throws InvalidDataException {
        if (child == null) {
            throw new InvalidDataException("Child is missing.");
        }
        DatabaseManager.deleteChild(child.getId());
        System.out.println("Child deleted: " + child.getFullName());
    }

    /**
     * Deletes an empty classroom from the system.
     *
     * @param classroom the classroom to delete
     * @throws InvalidDataException if the classroom is missing or still has children
     */
    public void deleteClassroom(Classroom classroom) throws InvalidDataException {
        if (classroom == null) {
            throw new InvalidDataException("Classroom is missing.");
        }
        if (classroom.getChildCount() > 0) {
            throw new InvalidDataException("Classroom " + classroom.getName() + " still has children.");
        }
        DatabaseManager.deleteClassroom(classroom.getId());
        System.out.println("Classroom deleted: " + classroom.getName());
    }

    /** @return a short management report from the database (UC-14) */
    @Override
    public String generateReport() {
        return "Management report by " + getFullName() + ": " + DatabaseManager.getManagementSummary();
    }

    /** @return the text "Director" */
    @Override
    public String getRole() {
        return "Director";
    }

    /** @return the director's data as text */
    @Override
    public String toString() {
        return super.toString() + " - Office: " + office;
    }
}
