public class Classroom implements Reportable {
    private String id;
    private String name;
    private int capacity;
    private Teacher teacher;
    private Child[] children;
    private int childCount;

    public Classroom(String id, String name, int capacity, Teacher teacher) {
        this.id = id;
        this.name = name;
        setCapacity(capacity);
        this.teacher = teacher;
        this.children = new Child[this.capacity];
        this.childCount = 0;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity > 0) {
            this.capacity = capacity;
        } else {
            System.out.println("Invalid capacity! Capacity must be greater than 0.");
        }
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public Child[] getChildren() {
        return children;
    }

    public int getChildCount() {
        return childCount;
    }

    public boolean addChild(Child child) {
        if (child == null) {
            return false;
        }
        if (childCount >= capacity) {
            return false;
        }
        for (int i = 0; i < childCount; i++) {
            if (children[i] == child) {
                return false;
            }
        }
        children[childCount] = child;
        childCount++;
        return true;

    }
    @Override
    public String generateReport() {
        return "Classroom " + name + ": " + childCount + " of " + capacity + " places used";
    }

    @Override
    public String toString() {
        return "Classroom: " + getName() + " (" + getId() + ")";
    }

}


