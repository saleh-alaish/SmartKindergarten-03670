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

    @Override
    public String toString() {
        return "ID: " + getId() + " - Parent: " + getFullName() + " - Phone: " + getPhone() + " - Last Notification: " + getLastNotification();
    }
}
