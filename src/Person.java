/**
 * The base class for every user of the kindergarten system.
 * It holds the data that all users share, including the login account.
 *
 * @author Saleh
 * @version 2.0
 */
public abstract class Person {
    private String id;
    private String fullName;
    private String phone;
    private String username;
    private String password;
    private boolean active;

    /**
     * Creates a person without a login account.
     *
     * @param id       the person's ID
     * @param fullName the person's full name
     * @param phone    the person's phone number
     */
    public Person(String id, String fullName, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.username = "";
        this.password = "";
        this.active = false;
    }

    /**
     * Returns the role of this user in the system.
     * Each subclass must give its own answer.
     *
     * @return the role name, for example "Teacher"
     */
    public abstract String getRole();

    /**
     * Checks a username and password for login.
     *
     * @param username the username typed by the user
     * @param password the password typed by the user
     * @return true if the account is active and the data is correct
     */
    public boolean checkLogin(String username, String password) {
        return active && this.username.equals(username) && this.password.equals(password);
    }

    /** @return the person's ID */
    public String getId() {
        return id;
    }

    /** @param id the new ID */
    public void setId(String id) {
        if (id == null || id.equals("")) {
            System.out.println("Error: ID cannot be empty.");
        } else {
            this.id = id;
        }
    }

    /** @return the person's full name */
    public String getFullName() {
        return fullName;
    }

    /** @param fullName the new full name */
    public void setFullName(String fullName) {
        if (fullName == null || fullName.equals("")) {
            System.out.println("Error: name cannot be empty.");
        } else {
            this.fullName = fullName;
        }
    }

    /** @return the person's phone number */
    public String getPhone() {
        return phone;
    }

    /** @param phone the new phone number */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /** @return the login username */
    public String getUsername() {
        return username;
    }

    /** @param username the new login username */
    public void setUsername(String username) {
        this.username = username;
    }

    /** @return the login password */
    public String getPassword() {
        return password;
    }

    /** @param password the new login password */
    public void setPassword(String password) {
        this.password = password;
    }

    /** @return true if the account can log in */
    public boolean isActive() {
        return active;
    }

    /** @param active true to allow login, false to block it */
    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Two people are equal if they are the same type and have the same ID.
     *
     * @param otherObject the object to compare with
     * @return true if both have the same ID
     */
    @Override
    public boolean equals(Object otherObject) {
        if (otherObject == null) {
            return false;
        } else if (getClass() != otherObject.getClass()) {
            return false;
        } else {
            Person otherPerson = (Person) otherObject;
            return id.equals(otherPerson.id);
        }
    }

    /** @return the person's main data as text */
    @Override
    public String toString() {
        return getRole() + ": " + fullName + " (ID: " + id + ", Phone: " + phone + ")";
    }
}
