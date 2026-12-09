public class Director extends Person {
    private String office;

    public Director(String id, String fullName, String phone, String office) {
        super(id, fullName, phone);
        this.office = office;
    }

    public String getOffice() {
        if (office == null || office.equals("")) {
            return "Not assigned";
        }
        return office;
    }

    public void setOffice(String office) {
        this.office = office;
    }

    public void sendAnnouncement(String recipientGroup, String message) {
        System.out.println("Announcement from Director (" + getFullName() + ") to " + recipientGroup + ": " + message);
    }

    @Override
    public String toString() {
        return "ID: " + getId() + " - Director: " + getFullName() + " - Phone: " + getPhone() + " - Office: " + getOffice();
    }
}
