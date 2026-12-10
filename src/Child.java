public class Child {
    private String id;
    private String fullName;
    private int age;
    private Parent parent;
    private String attendanceStatus;

    public Child(String id, String fullName, int age, Parent parent) {
        this.id = id;
        this.fullName = fullName;
        setAge(age);
        this.parent = parent;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }
    }

    public Parent getParent() {
        return parent;
    }

    public void setParent(Parent parent) {
        this.parent = parent;
    }

    public String getAttendanceStatus() {
        if (attendanceStatus == null || attendanceStatus.equals("")) {
            return "Not recorded";
        }
        return attendanceStatus;
    }

    public void setAttendanceStatus(String attendanceStatus) {
        if (attendanceStatus != null && !attendanceStatus.equals("")) {
            this.attendanceStatus = attendanceStatus;
        }
    }

    private String getParentName() {
        if (parent == null) {
            return "No parent assigned";
        }
        return parent.getFullName();
    }

    @Override
    public String toString() {
        return "ID: " + id + " - Child: " + fullName + " - Age: " + age + " - Parent: " + getParentName();
    }
}