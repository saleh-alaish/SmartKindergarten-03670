import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * The main window after login. It shows only the buttons of the user's role,
 * as written in the proposal's use cases.
 *
 * @author Saleh
 * @version 2.0
 */
public class DashboardFrame extends JFrame implements ActionListener {
    private Person user;
    private JPanel buttonPanel;

    /**
     * Builds the main window for a logged-in user.
     *
     * @param user the logged-in user
     */
    public DashboardFrame(Person user) {
        this.user = user;
        setTitle("Smart Kindergarten - " + user.getRole());
        setSize(420, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel welcomeLabel = new JLabel("Welcome, " + user.getFullName() + " (" + user.getRole() + ")",
                SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("SansSerif", Font.BOLD, 15));

        buttonPanel = new JPanel(new GridLayout(0, 1, 8, 8));
        addRoleButtons();
        addButton("Logout");

        JPanel mainPanel = new JPanel(new BorderLayout(10, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        mainPanel.add(welcomeLabel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        add(mainPanel);
    }

    // ===================== Building the buttons =====================

    /**
     * Adds one button to the window. Its text is also its command.
     *
     * @param text the button text
     */
    private void addButton(String text) {
        JButton button = new JButton(text);
        button.setActionCommand(text);
        button.addActionListener(this);
        buttonPanel.add(button);
    }

    /**
     * Adds the buttons of the user's role only.
     */
    private void addRoleButtons() {
        String role = user.getRole();
        if (role.equals("Administrator")) {
            addButton("View all users");
            addButton("Create new account");
            addButton("Disable account");
            addButton("Delete account");
        } else if (role.equals("Director")) {
            addButton("View all children");
            addButton("Add child");
            addButton("Create classroom");
            addButton("Assign teacher to classroom");
            addButton("Approve enrollment");
            addButton("View child health");
            addButton("Add health note");
            addButton("Send announcement");
            addButton("View classrooms");
            addButton("Management report");
            addButton("Delete child");
            addButton("Delete classroom");
        } else if (role.equals("Teacher")) {
            addButton("Record attendance");
            addButton("Add daily activity");
            addButton("Write progress report");
            addButton("View child health");
            addButton("Add health note");
            addButton("Send announcement");
        } else if (role.equals("Parent")) {
            addButton("View my child's attendance");
            addButton("View progress reports");
            addButton("View classroom activities");
            addButton("View announcements");
            addButton("Request enrollment");
        } else if (role.equals("Accountant")) {
            addButton("Set tuition fee");
            addButton("Record payment");
            addButton("View payment history");
            addButton("Financial report");
        }
    }

    /**
     * Runs when any button is clicked, and calls the matching method.
     *
     * @param e the click event
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        try {
            if (command.equals("Logout")) {
                logout();
            } else if (command.equals("View all users")) {
                showText("All users", "ID | Name | Role | Username | Active\n\n" + DatabaseManager.getAllUsers());
            } else if (command.equals("Create new account")) {
                createAccount();
            } else if (command.equals("Disable account")) {
                disableAccount();
            } else if (command.equals("Delete account")) {
                deleteAccount();
            } else if (command.equals("View all children")) {
                showText("All children", "ID | Name | Age | Parent | Classroom\n\n" + DatabaseManager.getAllChildren());
            } else if (command.equals("Add child")) {
                addChild();
            } else if (command.equals("Create classroom")) {
                createClassroom();
            } else if (command.equals("Assign teacher to classroom")) {
                assignTeacher();
            } else if (command.equals("Approve enrollment")) {
                approveEnrollment();
            } else if (command.equals("View child health")) {
                viewChildHealth();
            } else if (command.equals("Add health note")) {
                addHealthNote();
            } else if (command.equals("Send announcement")) {
                sendAnnouncement();
            } else if (command.equals("View classrooms")) {
                viewClassrooms();
            } else if (command.equals("Management report")) {
                showInfo(((Director) user).generateReport());
            } else if (command.equals("Delete child")) {
                deleteChild();
            } else if (command.equals("Delete classroom")) {
                deleteClassroom();
            } else if (command.equals("Record attendance")) {
                recordAttendance();
            } else if (command.equals("Add daily activity")) {
                addActivity();
            } else if (command.equals("Write progress report")) {
                writeProgressReport();
            } else if (command.equals("View my child's attendance")) {
                Child child = askChild();
                if (child != null) {
                    showText("Attendance", ((Parent) user).viewAttendance(child));
                }
            } else if (command.equals("View progress reports")) {
                Child child = askChild();
                if (child != null) {
                    showText("Progress reports", ((Parent) user).viewProgressReports(child));
                }
            } else if (command.equals("View classroom activities")) {
                Child child = askChild();
                if (child != null) {
                    showText("Activities", ((Parent) user).viewActivities(child));
                }
            } else if (command.equals("View announcements")) {
                showText("Announcements", ((Parent) user).viewAnnouncements());
            } else if (command.equals("Request enrollment")) {
                requestEnrollment();
            } else if (command.equals("Set tuition fee")) {
                setTuitionFee();
            } else if (command.equals("Record payment")) {
                recordPayment();
            } else if (command.equals("View payment history")) {
                Child child = askChild();
                if (child != null) {
                    showText("Payment history", ((Accountant) user).viewPaymentHistory(child));
                }
            } else if (command.equals("Financial report")) {
                showInfo(((Accountant) user).generateReport());
            }
        } catch (InvalidDataException ex) {
            showError(ex.getMessage());
        } catch (NumberFormatException ex) {
            showError("Please enter a valid number.");
        }
    }

    // ===================== Administrator (UC-01) =====================

    /**
     * Creates a new user and his login account.
     *
     * @throws InvalidDataException if the data is wrong
     */
    private void createAccount() throws InvalidDataException {
        String[] roles = {"Administrator", "Director", "Teacher", "Parent", "Accountant"};
        String role = (String) JOptionPane.showInputDialog(this, "Choose the role:", "New account",
                JOptionPane.QUESTION_MESSAGE, null, roles, roles[0]);
        if (role == null) {
            return;
        }
        String id = ask("User ID (for example TCH-02):");
        if (id == null) {
            return;
        }
        if (DatabaseManager.findUser(id) != null) {
            throw new InvalidDataException("ID " + id + " is already used.");
        }
        String name = ask("Full name:");
        String phone = ask("Phone:");
        String username = ask("Username:");
        String password = ask("Password:");
        if (name == null || phone == null || username == null || password == null) {
            return;
        }
        Person newUser = DatabaseManager.createUserObject(role, id, name, phone);
        ((Administrator) user).createAccount(newUser, username, password);
        showInfo("Account created for " + name + " as " + role + ".");
    }

    /**
     * Disables a user's account.
     *
     * @throws InvalidDataException if the user is not found
     */
    private void disableAccount() throws InvalidDataException {
        String id = ask("ID of the user to disable:");
        if (id == null) {
            return;
        }
        Person other = DatabaseManager.findUser(id);
        if (other == null) {
            throw new InvalidDataException("No user with ID " + id + ".");
        }
        if (other.equals(user)) {
            throw new InvalidDataException("You cannot disable your own account.");
        }
        ((Administrator) user).disableAccount(other);
        showInfo("Account disabled for " + other.getFullName() + ".");
    }

    /**
     * Deletes a user's account after asking for confirmation.
     *
     * @throws InvalidDataException if the user is not found or cannot be deleted
     */
    private void deleteAccount() throws InvalidDataException {
        String id = ask("ID of the user to delete:");
        if (id == null) {
            return;
        }
        Person other = DatabaseManager.findUser(id);
        if (other == null) {
            throw new InvalidDataException("No user with ID " + id + ".");
        }
        if (confirm("Delete the account of " + other.getFullName() + "?")) {
            ((Administrator) user).deleteAccount(other);
            showInfo("Account deleted for " + other.getFullName() + ".");
        }
    }

    // ===================== Director (UC-02 to UC-05, UC-10, UC-13, UC-14) =====================

    /**
     * Adds a new child profile (UC-02).
     *
     * @throws InvalidDataException if the data is wrong
     */
    private void addChild() throws InvalidDataException {
        String id = ask("Child ID (for example CHD-04):");
        if (id == null) {
            return;
        }
        if (DatabaseManager.findChild(id) != null) {
            throw new InvalidDataException("ID " + id + " is already used.");
        }
        String name = ask("Child full name:");
        String ageText = ask("Age (1 to 6):");
        String parentId = ask("Parent ID (for example PAR-01):");
        String allergies = ask("Allergies (or None):");
        if (name == null || ageText == null || parentId == null || allergies == null) {
            return;
        }
        Person person = DatabaseManager.findUser(parentId);
        if (!(person instanceof Parent)) {
            throw new InvalidDataException("No parent with ID " + parentId + ".");
        }
        int age = Integer.parseInt(ageText);
        Child child = new Child(id, name, age, (Parent) person, allergies);
        ((Director) user).addChildProfile(child);
        showInfo("Child profile saved: " + name + ".");
    }

    /**
     * Creates a new classroom (UC-04).
     *
     * @throws InvalidDataException if the data is wrong
     */
    private void createClassroom() throws InvalidDataException {
        String id = ask("Classroom ID (for example CLS-02):");
        if (id == null) {
            return;
        }
        if (DatabaseManager.findClassroom(id) != null) {
            throw new InvalidDataException("ID " + id + " is already used.");
        }
        String name = ask("Classroom name:");
        String capacityText = ask("Capacity (number of places):");
        String ageGroup = ask("Age group (for example 3-4 years):");
        if (name == null || capacityText == null || ageGroup == null) {
            return;
        }
        int capacity = Integer.parseInt(capacityText);
        if (capacity <= 0) {
            throw new InvalidDataException("Capacity must be more than 0.");
        }
        ((Director) user).createClassroom(id, name, capacity, ageGroup);
        showInfo("Classroom created: " + name + ".");
    }

    /**
     * Assigns a teacher to a classroom (UC-05).
     *
     * @throws InvalidDataException if the teacher or classroom is not found
     */
    private void assignTeacher() throws InvalidDataException {
        String teacherId = ask("Teacher ID (for example TCH-01):");
        if (teacherId == null) {
            return;
        }
        Person person = DatabaseManager.findUser(teacherId);
        if (!(person instanceof Teacher)) {
            throw new InvalidDataException("No teacher with ID " + teacherId + ".");
        }
        Classroom classroom = askClassroom();
        if (classroom == null) {
            return;
        }
        ((Director) user).assignTeacher((Teacher) person, classroom);
        showInfo(person.getFullName() + " assigned to " + classroom.getName() + ".");
    }

    /**
     * Accepts a child into a classroom (UC-03).
     *
     * @throws InvalidDataException if the classroom is full or the child is already in it
     */
    private void approveEnrollment() throws InvalidDataException {
        Child child = askChild();
        if (child == null) {
            return;
        }
        Classroom classroom = askClassroom();
        if (classroom == null) {
            return;
        }
        ((Director) user).approveEnrollment(child, classroom);
        showInfo("Enrollment approved: " + child.getFullName() + " in " + classroom.getName() + ".");
    }

    /**
     * Shows the health record of a child (UC-10). Only the director and teachers can see it.
     */
    private void viewChildHealth() {
        Child child = askChild();
        if (child != null) {
            showText("Health record", child.getFullName() + "\n\nAllergies: " + child.getAllergies()
                    + "\nHealth notes: " + child.getHealthNotes());
        }
    }

    /**
     * Adds a health note to a child (UC-10).
     */
    private void addHealthNote() {
        Child child = askChild();
        if (child == null) {
            return;
        }
        String note = ask("Health note:");
        if (note == null) {
            return;
        }
        if (user instanceof Director) {
            ((Director) user).addHealthNote(child, note);
        } else {
            ((Teacher) user).addHealthNote(child, note);
        }
        showInfo("Health note saved for " + child.getFullName() + ".");
    }

    /**
     * Sends an announcement to a parent (UC-13).
     *
     * @throws InvalidDataException if the parent is not found
     */
    private void sendAnnouncement() throws InvalidDataException {
        String parentId = ask("Parent ID (for example PAR-01):");
        if (parentId == null) {
            return;
        }
        Person person = DatabaseManager.findUser(parentId);
        if (!(person instanceof Parent)) {
            throw new InvalidDataException("No parent with ID " + parentId + ".");
        }
        String message = ask("Message:");
        if (message == null) {
            return;
        }
        if (user instanceof Director) {
            ((Director) user).sendAnnouncement((Parent) person, message);
        } else {
            ((Teacher) user).sendAnnouncement((Parent) person, message);
        }
        showInfo("Announcement sent to " + person.getFullName() + ".");
    }

    /**
     * Shows a report for every classroom (UC-04, UC-14).
     * Each classroom answers through the Reportable interface.
     */
    private void viewClassrooms() {
        String[] ids = DatabaseManager.getAllClassroomIds().split("\n");
        String text = "";
        for (int i = 0; i < ids.length; i++) {
            Classroom classroom = DatabaseManager.findClassroom(ids[i].trim());
            if (classroom != null) {
                Reportable report = classroom;
                text = text + report.generateReport() + "\n";
            }
        }
        if (text.equals("")) {
            text = "No classrooms.";
        }
        showText("Classrooms", text);
    }

    /**
     * Deletes a child and his records after asking for confirmation.
     *
     * @throws InvalidDataException if the child cannot be deleted
     */
    private void deleteChild() throws InvalidDataException {
        Child child = askChild();
        if (child == null) {
            return;
        }
        if (confirm("Delete " + child.getFullName() + " and his records?")) {
            ((Director) user).deleteChild(child);
            showInfo("Child deleted: " + child.getFullName() + ".");
        }
    }

    /**
     * Deletes an empty classroom after asking for confirmation.
     *
     * @throws InvalidDataException if the classroom still has children
     */
    private void deleteClassroom() throws InvalidDataException {
        Classroom classroom = askClassroom();
        if (classroom == null) {
            return;
        }
        if (confirm("Delete classroom " + classroom.getName() + "?")) {
            ((Director) user).deleteClassroom(classroom);
            showInfo("Classroom deleted: " + classroom.getName() + ".");
        }
    }

    // ===================== Teacher (UC-06, UC-08, UC-09) =====================

    /**
     * Records today's attendance of a child (UC-06).
     */
    private void recordAttendance() {
        Child child = askChild();
        if (child == null) {
            return;
        }
        String[] options = {"Present", "Absent", "Late"};
        String status = (String) JOptionPane.showInputDialog(this, "Attendance of " + child.getFullName() + ":",
                "Record attendance", JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
        if (status == null) {
            return;
        }
        ((Teacher) user).recordAttendance(child, status);
        showInfo("Attendance saved: " + child.getFullName() + " is " + status + ".");
    }

    /**
     * Adds a daily activity to a classroom (UC-08).
     */
    private void addActivity() {
        Classroom classroom = askClassroom();
        if (classroom == null) {
            return;
        }
        String activity = ask("Activity (learning, playtime, meal...):");
        if (activity == null) {
            return;
        }
        ((Teacher) user).addActivity(classroom, activity);
        showInfo("Activity saved for " + classroom.getName() + ".");
    }

    /**
     * Writes a progress report for a child (UC-09).
     */
    private void writeProgressReport() {
        Child child = askChild();
        if (child == null) {
            return;
        }
        String report = ask("Progress report for " + child.getFullName() + ":");
        if (report == null) {
            return;
        }
        ((Teacher) user).writeProgressReport(child, report);
        showInfo("Progress report saved for " + child.getFullName() + ".");
    }

    // ===================== Parent (UC-03) =====================

    /**
     * Sends an enrollment request for the parent's child (UC-03).
     */
    private void requestEnrollment() {
        Child child = askChild();
        if (child == null) {
            return;
        }
        Parent parent = (Parent) user;
        if (!parent.isMyChild(child)) {
            showError("You can only request enrollment for your own child.");
            return;
        }
        Classroom classroom = askClassroom();
        if (classroom == null) {
            return;
        }
        parent.requestEnrollment(child, classroom);
        showInfo("Request sent. The director will review the enrollment of "
                + child.getFullName() + " in " + classroom.getName() + ".");
    }

    // ===================== Accountant (UC-11, UC-12) =====================

    /**
     * Sets the tuition fee of a child (UC-11).
     *
     * @throws InvalidDataException if the fee is not positive
     */
    private void setTuitionFee() throws InvalidDataException {
        Child child = askChild();
        if (child == null) {
            return;
        }
        String feeText = ask("Tuition fee for " + child.getFullName() + ":");
        if (feeText == null) {
            return;
        }
        double fee = Double.parseDouble(feeText);
        ((Accountant) user).setTuitionFee(child, fee);
        showInfo("Tuition fee " + fee + " saved for " + child.getFullName() + ".");
    }

    /**
     * Records a payment and shows its invoice (UC-12).
     *
     * @throws InvalidDataException if the amount is not positive
     */
    private void recordPayment() throws InvalidDataException {
        Child child = askChild();
        if (child == null) {
            return;
        }
        String amountText = ask("Amount paid for " + child.getFullName() + ":");
        if (amountText == null) {
            return;
        }
        double amount = Double.parseDouble(amountText);
        String invoice = ((Accountant) user).recordPayment(child, amount);
        showInfo("Payment saved.\n\n" + invoice);
    }

    // ===================== Small helpers =====================

    /**
     * Asks the user a yes/no question before deleting.
     *
     * @param question the question
     * @return true if the user clicked Yes
     */
    private boolean confirm(String question) {
        int answer = JOptionPane.showConfirmDialog(this, question, "Confirm delete",
                JOptionPane.YES_NO_OPTION);
        return answer == JOptionPane.YES_OPTION;
    }

    /**
     * Asks the user to type a value.
     *
     * @param question the question to show
     * @return the typed value, or null if the user pressed Cancel or typed nothing
     */
    private String ask(String question) {
        String answer = JOptionPane.showInputDialog(this, question);
        if (answer == null || answer.trim().equals("")) {
            return null;
        }
        return answer.trim();
    }

    /**
     * Asks for a child ID and finds the child in the database.
     *
     * @return the child, or null if not found
     */
    private Child askChild() {
        String id = ask("Child ID (for example CHD-01):");
        if (id == null) {
            return null;
        }
        Child child = DatabaseManager.findChild(id);
        if (child == null) {
            showError("No child with ID " + id + ".");
        }
        return child;
    }

    /**
     * Asks for a classroom ID and finds the classroom in the database.
     *
     * @return the classroom, or null if not found
     */
    private Classroom askClassroom() {
        String id = ask("Classroom ID (for example CLS-01):");
        if (id == null) {
            return null;
        }
        Classroom classroom = DatabaseManager.findClassroom(id);
        if (classroom == null) {
            showError("No classroom with ID " + id + ".");
        }
        return classroom;
    }

    /**
     * Shows a short information message.
     *
     * @param message the message
     */
    private void showInfo(String message) {
        JOptionPane.showMessageDialog(this, message, "Done", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Shows an error message.
     *
     * @param message the message
     */
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Shows a long text in a window with a scroll bar.
     *
     * @param title the window title
     * @param text  the text
     */
    private void showText(String title, String text) {
        JTextArea area = new JTextArea(text);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(480, 260));
        JOptionPane.showMessageDialog(this, scroll, title, JOptionPane.PLAIN_MESSAGE);
    }

    /**
     * Closes this window and opens the login window again.
     */
    private void logout() {
        dispose();
        new LoginFrame().setVisible(true);
    }
}
