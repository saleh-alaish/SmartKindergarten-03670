/**
 * The accountant manages tuition fees, payments and invoices.
 *
 * @author Saleh
 * @version 2.0
 */
public class Accountant extends Person implements Reportable {
    private static int invoiceCounter = 0;
    private String officeName;
    private double totalPayments;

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
        this.totalPayments = 0;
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
        invoiceCounter++;
        totalPayments = totalPayments + amount;
        String invoice = "Invoice #" + invoiceCounter + " - " + child.getFullName() + " paid " + amount;
        DatabaseManager.savePayment(child, amount, invoice);
        return invoice;
    }

    /** @return a short financial report (UC-14) */
    @Override
    public String generateReport() {
        return "Financial report by " + getFullName() + ": " + invoiceCounter
                + " invoices, total " + totalPayments;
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
