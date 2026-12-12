public class Parent extends Person {
    private String lastNotification;

    public Parent(String id, String fullName, String phone) {
        super(id, fullName, phone);
        this.lastNotification = "No notifications";
    }

    public String getLastNotification() {
        if (lastNotification == null || lastNotification.equals("")) {
            return "No notifications";
        }
        return lastNotification;
    }

    public void setLastNotification(String lastNotification) {
        if (lastNotification != null && !lastNotification.equals("")) {
            this.lastNotification = lastNotification;
        }
    }

    public void receiveNotification(String message) {
        setLastNotification(message);
    }

    public void enrollChild(Child child, Classroom classroom) {
        if (child != null && classroom != null) {
            System.out.println("Parent " + getFullName() + " requested enrollment for child: " + child + " in classroom: " + classroom);
        } else {
            System.out.println("Invalid child or classroom!");
        }
    }

    public void viewChildAttendance(Child child) {
        if (child != null) {
            System.out.println("Parent " + getFullName() + " viewing attendance for child: " + child + " - Attendance Status: " + child.getAttendanceStatus());
        } else {
            System.out.println("Invalid child!");
        }
    }

    public void manageTuitionFees(Child child, String feeAction) {
        if (child != null && feeAction != null && !feeAction.equals("")) {
            System.out.println("Parent " + getFullName() + " performed tuition action '" + feeAction + "' for child: " + child);
        } else {
            System.out.println("Invalid child or tuition action!");
        }
    }

    public void recordPaymentAndGenerateInvoice(Child child, double amount) {
        if (child != null && amount > 0) {
            System.out.println("Invoice generated for Parent " + getFullName() + " - Child: " + child + " - Amount paid: " + amount);
        } else {
            System.out.println("Invalid child or payment amount!");
        }
    }

    /**
     * Returns the role of this user.
     *
     * @return the text "Parent"
     */
    @Override
    public String getRole() {
        return "Parent";
    }

    @Override
    public String toString() {
        return "ID: " + getId() + " - Parent: " + getFullName() + " - Phone: " + getPhone();
    }
}
