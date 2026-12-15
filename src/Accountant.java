/**
 * The accountant manages tuition fees, payments and invoices.
 *
 * @author Saleh
 * @version 2.0
 */
public class Accountant extends Person implements Reportable {
    private String officeName;

    /**
     * Creates an accountant.
     *
     * @param id         the ID
     * @param fullName   the full name
     * @param phone      the phone number
     * @param officeName the office name
     */
    public Accountant(String id, String fullName, String phone, String officeName) {
        super(id, fullName, phone);
        this.officeName = officeName;
    }

    /** @return the office name */
    public String getOfficeName() {
        return officeName;
    }

    /** @param officeName the new office name */
    public void setOfficeName(String officeName) {
        if (officeName == null || officeName.equals("")) {
            System.out.println("Error: office name cannot be empty.");
        } else {
            this.officeName = officeName;
        }
    }

    /**
     * Sets the tuition fee of a child (UC-11).
     *
     * @param child the child
     * @param fee   the fee amount
     * @throws InvalidDataException if the child is missing or the fee is not positive
     */
    public void setTuitionFee(Child child, double fee) throws InvalidDataException {
        if (child == null) {
            throw new InvalidDataException("Child is missing.");
        }
        if (fee <= 0) {
            throw new InvalidDataException("Fee must be more than 0.");
        }
        child.setTuitionFee(fee);
        DatabaseManager.saveChild(child);
        System.out.println("Tuition fee " + fee + " set for " + child.getFullName());
    }

    /**
     * Records a payment and creates an invoice (UC-12).
     * The invoice number continues from the payments already saved.
     *
     * @param child  the child
     * @param amount the amount paid
     * @return the invoice text
     * @throws InvalidDataException if the child is missing or the amount is not positive
     */
    public String recordPayment(Child child, double amount) throws InvalidDataException {
        if (child == null) {
            throw new InvalidDataException("Child is missing.");
        }
        if (amount <= 0) {
            throw new InvalidDataException("Amount must be more than 0.");
        }
        int invoiceNumber = DatabaseManager.countPayments() + 1;
        String invoice = "Invoice #" + invoiceNumber + " - " + child.getFullName() + " paid " + amount;
        DatabaseManager.savePayment(child, amount, invoice);
        return invoice;
    }

    /**
     * Returns the payment history of a child (UC-12).
     *
     * @param child the child
     * @return the payments, or an error message
     */
    public String viewPaymentHistory(Child child) {
        if (child == null) {
            return "Error: child is missing.";
        }
        return child.getFullName() + " payments:\n" + DatabaseManager.getPaymentHistory(child);
    }

    /** @return a short financial report from the database (UC-14) */
    @Override
    public String generateReport() {
        return "Financial report by " + getFullName() + ": " + DatabaseManager.getFinancialSummary();
    }

    /** @return the text "Accountant" */
    @Override
    public String getRole() {
        return "Accountant";
    }

    /** @return the accountant's data as text */
    @Override
    public String toString() {
        return super.toString() + " - Office: " + officeName;
    }
}
