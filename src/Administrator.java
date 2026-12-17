/**
 * The administrator manages user accounts (UC-01).
 *
 * @author Saleh
 * @version 2.0
 */
public class Administrator extends Person {
    private String adminLevel;

    /**
     * Creates an administrator.
     *
     * @param id         the ID
     * @param fullName   the full name
     * @param phone      the phone number
     * @param adminLevel the admin level, for example "Super Admin"
     */
    public Administrator(String id, String fullName, String phone, String adminLevel) {
        super(id, fullName, phone);
        this.adminLevel = adminLevel;
    }

    /** @return the admin level */
    public String getAdminLevel() {
        return adminLevel;
    }

    /** @param adminLevel the new admin level */
    public void setAdminLevel(String adminLevel) {
        if (adminLevel == null || adminLevel.equals("")) {
            System.out.println("Error: admin level cannot be empty.");
        } else {
            this.adminLevel = adminLevel;
        }
    }

    /**
     * Creates a login account for a user.
     * The user's role comes from his class (Teacher, Parent, ...).
     *
     * @param user     the user who gets the account
     * @param username the username
     * @param password the password
     * @throws InvalidDataException if the user is missing, the data is empty or the username is used
     */
    public void createAccount(Person user, String username, String password) throws InvalidDataException {
        if (user == null) {
            throw new InvalidDataException("User is missing.");
        }
        if (username == null || username.equals("") || password == null || password.equals("")) {
            throw new InvalidDataException("Username and password cannot be empty.");
        }
        if (DatabaseManager.usernameExists(username) && !username.equals(user.getUsername())) {
            throw new InvalidDataException("Username '" + username + "' is already used.");
        }
        user.setUsername(username);
        user.setPassword(password);
        user.setActive(true);
        DatabaseManager.saveUser(user);
        System.out.println("Account created for " + user.getFullName() + " as " + user.getRole());
    }

    /**
     * Disables a user's account so he cannot log in.
     *
     * @param user the user to disable
     */
    public void disableAccount(Person user) {
        if (user == null) {
            System.out.println("Error: user is missing.");
        } else {
            user.setActive(false);
            DatabaseManager.saveUser(user);
            System.out.println("Account disabled for " + user.getFullName());
        }
    }

    /**
     * Deletes a user's account from the system.
     * A user who is still linked to other data cannot be deleted.
     *
     * @param user the user to delete
     * @throws InvalidDataException if the user is missing, is the administrator himself, or is still linked
     */
    public void deleteAccount(Person user) throws InvalidDataException {
        if (user == null) {
            throw new InvalidDataException("User is missing.");
        }
        if (user.equals(this)) {
            throw new InvalidDataException("You cannot delete your own account.");
        }
        if (DatabaseManager.isUserLinked(user.getId())) {
            throw new InvalidDataException(user.getFullName()
                    + " is still linked to children, classrooms or reports.");
        }
        DatabaseManager.deleteUser(user.getId());
        System.out.println("Account deleted for " + user.getFullName());
    }

    /** @return the text "Administrator" */
    @Override
    public String getRole() {
        return "Administrator";
    }

    /** @return the administrator's data as text */
    @Override
    public String toString() {
        return super.toString() + " - Level: " + adminLevel;
    }
}
