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

    public void recordAttendance(Child child, String status) {
        if (child != null && status != null && !status.equals("")) {
            child.setAttendanceStatus(status);
            System.out.println("Teacher " + getFullName() + " recorded attendance (" + status + ") for child: " + child);
        } else {
            System.out.println("Invalid child or attendance status!");
        }
    }

    public void viewChildAttendance(Child child) {
        if (child != null) {
            System.out.println("Viewing attendance for child: " + child + " by Teacher: " + getFullName());
        } else {
            System.out.println("Invalid child!");
        }
    }

    public void manageDailyActivities(Classroom classroom, String activity) {
        if (classroom != null && activity != null && !activity.equals("")) {
            System.out.println("Teacher " + getFullName() + " managed activity '" + activity + " in " + classroom);
        } else {
            System.out.println("Invalid classroom or activity!");
        }
    }

    public void createChildProgressReport(Child child, String report) {
        if (child != null && report != null && !report.equals("")) {
            System.out.println("Progress report by Teacher " + getFullName() + " for child " + child + ": " + report);
        } else {
            System.out.println("Invalid child or report!");
        }
    }

    public void manageHealthRecords(Child child, String healthNote) {
        if (child != null && healthNote != null && !healthNote.equals("")) {
            System.out.println("Health record updated by Teacher " + getFullName() + " for child " + child + ": " + healthNote);
        } else {
            System.out.println("Invalid child or health note!");
        }
    }

    public void sendAnnouncement(String recipientGroup, String message) {
        if (recipientGroup != null && !recipientGroup.equals("") && message != null && !message.equals("")) {
            System.out.println("Announcement from Teacher (" + getFullName() + ") to " + recipientGroup + ": " + message);
        } else {
            System.out.println("Invalid recipient group or message!");
        }
    }

    /**
     * Returns the role of this user.
     *
     * @return the text "Teacher"
     */
    @Override
    public String getRole() {
        return "Teacher";
    }

    @Override
    public String toString() {
        return "ID: " + getId() + " - Teacher: " + getFullName() + " - Phone: " + getPhone() + " - Specialty: " + getSpecialty();
    }
}