/**
 * A classroom in the kindergarten (UC-04).
 * It has a teacher and a list of children (association, not inheritance).
 *
 * @author Saleh
 * @version 2.0
 */
public class Classroom implements Reportable {
    private String id;
    private String name;
    private int capacity;
    private String ageGroup;
    private Teacher teacher;
    private Child[] children;
    private int childCount;

    /**
     * Creates an empty classroom without a teacher.
     *
     * @param id       the classroom ID
     * @param name     the classroom name
     * @param capacity the number of places (at least 1)
     * @param ageGroup the age group, for example "4-5 years"
     */
    public Classroom(String id, String name, int capacity, String ageGroup) {
        this.id = id;
        this.name = name;
        this.ageGroup = ageGroup;
        if (capacity > 0) {
            this.capacity = capacity;
        } else {
            System.out.println("Error: capacity must be more than 0. Using 1.");
            this.capacity = 1;
        }
        this.children = new Child[this.capacity];
        this.childCount = 0;
    }

    /** @return the classroom ID */
    public String getId() {
        return id;
    }

    /** @return the classroom name */
    public String getName() {
        return name;
    }

    /** @param name the new classroom name */
    public void setName(String name) {
        if (name == null || name.equals("")) {
            System.out.println("Error: name cannot be empty.");
        } else {
            this.name = name;
        }
    }

    /** @return the number of places */
    public int getCapacity() {
        return capacity;
    }

    /** @return the age group */
    public String getAgeGroup() {
        return ageGroup;
    }

    /** @param ageGroup the new age group */
    public void setAgeGroup(String ageGroup) {
        this.ageGroup = ageGroup;
    }

    /** @return the classroom's teacher, or null if none */
    public Teacher getTeacher() {
        return teacher;
    }

    /** @param teacher the new teacher */
    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    /** @return the number of children in the classroom */
    public int getChildCount() {
        return childCount;
    }

    /**
     * Returns a copy of the children list, so the real list cannot be changed
     * from outside (no privacy leak).
     *
     * @return a new array with the children
     */
    public Child[] getChildren() {
        Child[] copy = new Child[childCount];
        for (int i = 0; i < childCount; i++) {
            copy[i] = children[i];
        }
        return copy;
    }

    /**
     * Adds a child to the classroom.
     *
     * @param child the child to add
     * @throws InvalidDataException if the child is missing, already added, or the classroom is full
     */
    public void addChild(Child child) throws InvalidDataException {
        if (child == null) {
            throw new InvalidDataException("Child is missing.");
        }
        if (childCount >= capacity) {
            throw new InvalidDataException("Classroom " + name + " is full.");
        }
        for (int i = 0; i < childCount; i++) {
            if (children[i].equals(child)) {
                throw new InvalidDataException(child.getFullName() + " is already in this classroom.");
            }
        }
        children[childCount] = child;
        childCount++;
        child.setClassroom(this);
    }

    /** @return a short report about the classroom */
    @Override
    public String generateReport() {
        String teacherName = "No teacher";
        if (teacher != null) {
            teacherName = teacher.getFullName();
        }
        return "Classroom " + name + " (" + ageGroup + "): " + childCount + " of " + capacity
                + " places used, teacher: " + teacherName;
    }

    /**
     * Two classrooms are equal if they have the same ID.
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
            Classroom otherClassroom = (Classroom) otherObject;
            return id.equals(otherClassroom.id);
        }
    }

    /** @return the classroom's data as text */
    @Override
    public String toString() {
        return "Classroom: " + name + " (ID: " + id + ", Age group: " + ageGroup + ")";
    }
}
