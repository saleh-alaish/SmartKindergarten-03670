public class Administrator extends Person {
    private String adminLevel;

    public Administrator(String id, String fullName, String phone, String adminLevel) {
        super(id, fullName, phone);
        this.setAdminLevel(adminLevel);
    }

    public String getAdminLevel() {
        return adminLevel;
    }

    public void setAdminLevel(String adminLevel) {
        if (adminLevel != null && !adminLevel.equals("")) {
            this.adminLevel = adminLevel;
        } else {
            System.out.println("Invalid admin level!");
        }
    }

    public void createUserAccount(Person user) {
        if (user != null) {
            System.out.println("Account created for user: " + user.getFullName());
        } else {
            System.out.println("Cannot create account! User is null.");
        }
    }

    public void disableUserAccount(Person user) {
        if (user != null) {
            System.out.println("Account disabled for user: " + user.getFullName());
        } else {
            System.out.println("Cannot disable account! User is null.");
        }
    }
    /**
     * Returns the role of this user.
     *
     * @return the text "Administrator"
     */
    @Override
    public String getRole() {
        return "Administrator";
    }

    @Override
    public String toString() {
        return getFullName() + " (" + adminLevel + ")";


    }
}



