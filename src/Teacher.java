/**
 * The teacher records attendance, activities, progress and health notes.
 *
 * @author Saleh
 * @version 2.0
 */
public class Teacher extends Person {
    private String specialty;

    /**
     * Creates a teacher.
     *
     * @param id        the ID
     * @param fullName  the full name
     * @param phone     the phone number
     * @param specialty the teacher's specialty
     */
    public Teacher(String id, String fullName, String phone, String specialty) {
        super(id, fullName, phone);
        this.specialty = specialty;
    }

    /** @return the specialty */
    public String getSpecialty() {
        return specialty;
    }

    /** @param specialty the new specialty */
    public void setSpecialty(String specialty) {
        if (specialty == null || specialty.equals("")) {
            System.out.println("Error: specialty cannot be empty.");
        } else {
            this.specialty = specialty;
        }
    }

    /**
     * Records a child's attendance (UC-06).
     *
     * @param child  the child
     * @param status "Present", "Absent" or "Late"
     */
    public void recordAttendance(Child child, String status) {
        if (child == null) {
            System.out.println("Error: child is missing.");
        } else if (!status.equals("Present") && !status.equals("Absent") && !status.equals("Late")) {
            System.out.println("Error: status must be Present, Absent or Late.");
        } else {
            child.setAttendanceStatus(status);
            DatabaseManager.saveAttendance(child, status);
            System.out.println("Attendance recorded: " + child.getFullName() + " is " + status);
        }
    }

    /**
     * Records a daily activity for a classroom (UC-08).
     *
     * @param classroom the classroom
     * @param activity  the activity, for example "Drawing"
     */
    public void addActivity(Classroom classroom, String activity) {
        if (classroom == null || activity == null || activity.equals("")) {
            System.out.println("Error: classroom or activity is missing.");
        } else {
            DatabaseManager.saveActivity(classroom, activity);
            System.out.println("Activity '" + activity + "' added to " + classroom.getName());
        }
    }

    /**
     * Writes a progress report for a child (UC-09).
     *
     * @param child  the child
     * @param report the report text
     */
    public void writeProgressReport(Child child, String report) {
        if (child == null || report == null || report.equals("")) {
            System.out.println("Error: child or report is missing.");
        } else {
            DatabaseManager.saveProgressReport(child, this, report);
            System.out.println("Progress report for " + child.getFullName() + ": " + report);
        }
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
            parent.receiveNotification("From Teacher: " + message);
            DatabaseManager.saveAnnouncement(parent, "Teacher", message);
        }
    }

    /** @return the text "Teacher" */
    @Override
    public String getRole() {
        return "Teacher";
    }

    /** @return the teacher's data as text */
    @Override
    public String toString() {
        return super.toString() + " - Specialty: " + specialty;
    }
}
