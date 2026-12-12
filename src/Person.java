public abstract class Person {
    private String id;
    private String fullName;
    private String phone;

    public Person(String id, String fullName, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
    }

    public String getId() {
        if (id == null || id.equals("")) {
            return "No ID";
        }
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFullName() {
        if (fullName == null || fullName.equals("")) {
            return "Unknown name";
        }
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        if (phone == null || phone.equals("")) {
            return "No phone";
        }
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Returns the role of this user in the system.
     * Each subclass must give its own answer.
     *
     * @return the role name, for example "Teacher"
     */
    public abstract String getRole();
}
