public class Accountant extends Person implements Reportable {
    private String officeName;

    public Accountant(String id, String fullName, String phone, String officeName) {
        super(id, fullName, phone);
        this.setOfficeName(officeName);
    }

    public String getOfficeName() {
        return officeName;
    }

    public void setOfficeName(String officeName) {
        if (officeName != null && !officeName.equals("")) {
            this.officeName = officeName;
        } else {
            System.out.println("Invalid office name!");
        }
    }

    public void assignTuitionFee(Child child, double feeAmount) {
        if (child != null && feeAmount > 0) {
            System.out.println("Tuition fee (" + feeAmount + ") assigned to child: " + child.getFullName());
        } else {
            System.out.println("Invalid child or tuition fee amount!");
        }
    }

    public void recordPayment(Child child, double amount) {
        if (child != null && amount > 0) {
            System.out.println("Payment of " + amount + " recorded and invoice created for: " + child.getFullName());
        } else {
            System.out.println("Invalid child or payment amount!");
        }
    }

    public void printFinancialReport() {
        System.out.println("Financial report printed by: " + getFullName());
    }

    /**
     * Returns the role of this user.
     *
     * @return the text "Accountant"
     */
    @Override
    public String getRole() {
        return "Accountant";
    }

    @Override
    public String generateReport() {
        return "Financial report prepared by Accountant: " + getFullName();
    }

    @Override
    public String toString() {
        return getFullName() + " (" + officeName + ")";
    }
}
