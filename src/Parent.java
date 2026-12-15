/**
 * The parent follows his own child and receives announcements.
 *
 * @author Saleh
 * @version 2.0
 */
public class Parent extends Person {
    private String lastNotification;

    /**
     * Creates a parent.
     *
     * @param id       the ID
     * @param fullName the full name
     * @param phone    the phone number
     */
    public Parent(String id, String fullName, String phone) {
        super(id, fullName, phone);
        this.lastNotification = "No notifications";
    }

    /** @return the last notification received */
    public String getLastNotification() {
        return lastNotification;
    }

    /**
     * Receives an announcement (UC-13).
     *
     * @param message the message
     */
    public void receiveNotification(String message) {
        if (message != null && !message.equals("")) {
            this.lastNotification = message;
            System.out.println("Notification to " + getFullName() + ": " + message);
        }
    }

    /**
     * Sends an enrollment request for a child (UC-03).
     * The director must approve it.
     *
     * @param child     the child
     * @param classroom the wanted classroom
     */
    public void requestEnrollment(Child child, Classroom classroom) {
        if (child == null || classroom == null) {
            System.out.println("Error: child or classroom is missing.");
        } else {
            System.out.println(getFullName() + " requested enrollment of " + child.getFullName()
                    + " in " + classroom.getName());
        }
    }

    /**
     * Checks if a child belongs to this parent.
     *
     * @param child the child
     * @return true if this parent is the child's parent
     */
    public boolean isMyChild(Child child) {
        return child != null && child.getParent() != null && child.getParent().equals(this);
    }

    /**
     * Returns the attendance history of the parent's own child only (UC-07).
     *
     * @param child the child
     * @return the history, or an error message
     */
    public String viewAttendance(Child child) {
        if (!isMyChild(child)) {
            return "Error: you can only view your own child.";
        }
        return child.getFullName() + " attendance history:\n" + DatabaseManager.getAttendanceHistory(child);
    }

    /**
     * Returns the progress reports of the parent's own child only (UC-09).
     *
     * @param child the child
     * @return the reports, or an error message
     */
    public String viewProgressReports(Child child) {
        if (!isMyChild(child)) {
            return "Error: you can only view your own child.";
        }
        return child.getFullName() + " progress reports:\n" + DatabaseManager.getProgressReports(child);
    }

    /**
     * Returns the activities of the classroom of the parent's own child (UC-08).
     *
     * @param child the child
     * @return the activities, or an error message
     */
    public String viewActivities(Child child) {
        if (!isMyChild(child)) {
            return "Error: you can only view your own child.";
        }
        if (child.getClassroom() == null) {
            return child.getFullName() + " is not in a classroom yet.";
        }
        return child.getClassroom().getName() + " activities:\n"
                + DatabaseManager.getActivities(child.getClassroom());
    }

    /**
     * Returns all announcements sent to this parent (UC-13).
     *
     * @return the announcements
     */
    public String viewAnnouncements() {
        return "Announcements for " + getFullName() + ":\n" + DatabaseManager.getAnnouncements(this);
    }

    /** @return the text "Parent" */
    @Override
    public String getRole() {
        return "Parent";
    }
}
