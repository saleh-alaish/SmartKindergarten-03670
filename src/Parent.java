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
     * Shows the attendance of the parent's own child only (UC-07).
     *
     * @param child the child
     */
    public void viewAttendance(Child child) {
        if (child == null) {
            System.out.println("Error: child is missing.");
        } else if (child.getParent() != this) {
            System.out.println("Error: you can only view your own child.");
        } else {
            System.out.println(child.getFullName() + " attendance history:");
            System.out.println(DatabaseManager.getAttendanceHistory(child));
        }
    }

    /** @return the text "Parent" */
    @Override
    public String getRole() {
        return "Parent";
    }
}
