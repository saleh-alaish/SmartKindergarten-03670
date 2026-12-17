import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

/**
 * Connects the system to the SQLite database: it creates the tables,
 * saves the data and reads it back.
 * All methods are static, so they are called with the class name,
 * for example DatabaseManager.saveUser(teacher).
 *
 * @author Saleh
 * @version 2.0
 */
public class DatabaseManager {

    /** The database file. It is created next to the project the first time. */
    private static final String URL = "jdbc:sqlite:kindergarten.db";

    // ===================== 1. Connection and tables =====================

    /**
     * Opens a connection to the database.
     *
     * @return the connection
     * @throws SQLException if the database cannot be opened
     */
    private static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    /**
     * Creates the eight tables if they do not exist yet.
     */
    public static void createTables() {
        String users = "CREATE TABLE IF NOT EXISTS users ("
                + "id TEXT PRIMARY KEY, "
                + "full_name TEXT NOT NULL, "
                + "phone TEXT, "
                + "username TEXT UNIQUE, "
                + "password TEXT, "
                + "role TEXT NOT NULL, "
                + "active INTEGER)";

        String classrooms = "CREATE TABLE IF NOT EXISTS classrooms ("
                + "id TEXT PRIMARY KEY, "
                + "name TEXT NOT NULL, "
                + "capacity INTEGER, "
                + "age_group TEXT, "
                + "teacher_id TEXT REFERENCES users(id))";

        String children = "CREATE TABLE IF NOT EXISTS children ("
                + "id TEXT PRIMARY KEY, "
                + "full_name TEXT NOT NULL, "
                + "age INTEGER, "
                + "parent_id TEXT REFERENCES users(id), "
                + "classroom_id TEXT REFERENCES classrooms(id), "
                + "allergies TEXT, "
                + "health_notes TEXT, "
                + "tuition_fee REAL)";

        String attendance = "CREATE TABLE IF NOT EXISTS attendance ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "child_id TEXT REFERENCES children(id), "
                + "date TEXT, "
                + "status TEXT)";

        String payments = "CREATE TABLE IF NOT EXISTS payments ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "child_id TEXT REFERENCES children(id), "
                + "amount REAL, "
                + "date TEXT, "
                + "invoice TEXT)";

        String activities = "CREATE TABLE IF NOT EXISTS activities ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "classroom_id TEXT REFERENCES classrooms(id), "
                + "activity TEXT, "
                + "date TEXT)";

        String progressReports = "CREATE TABLE IF NOT EXISTS progress_reports ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "child_id TEXT REFERENCES children(id), "
                + "teacher_id TEXT REFERENCES users(id), "
                + "report TEXT, "
                + "date TEXT)";

        String announcements = "CREATE TABLE IF NOT EXISTS announcements ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "parent_id TEXT REFERENCES users(id), "
                + "sender TEXT, "
                + "message TEXT, "
                + "date TEXT)";

        try {
            Connection conn = connect();
            Statement stmt = conn.createStatement();
            stmt.execute(users);
            stmt.execute(classrooms);
            stmt.execute(children);
            stmt.execute(attendance);
            stmt.execute(payments);
            stmt.execute(activities);
            stmt.execute(progressReports);
            stmt.execute(announcements);
            conn.close();
            System.out.println("Database is ready.");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // ===================== 2. Saving data (INSERT) =====================

    /**
     * Saves a user, or updates him if he already exists (UC-01).
     *
     * @param user the user to save
     */
    public static void saveUser(Person user) {
        String sql = "INSERT OR REPLACE INTO users VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, user.getId());
            stmt.setString(2, user.getFullName());
            stmt.setString(3, user.getPhone());
            stmt.setString(4, user.getUsername());
            stmt.setString(5, user.getPassword());
            stmt.setString(6, user.getRole());
            if (user.isActive()) {
                stmt.setInt(7, 1);
            } else {
                stmt.setInt(7, 0);
            }
            stmt.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    /**
     * Saves a classroom, or updates it if it already exists (UC-04, UC-05).
     *
     * @param classroom the classroom to save
     */
    public static void saveClassroom(Classroom classroom) {
        String sql = "INSERT OR REPLACE INTO classrooms VALUES (?, ?, ?, ?, ?)";
        String teacherId = null;
        if (classroom.getTeacher() != null) {
            teacherId = classroom.getTeacher().getId();
        }
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, classroom.getId());
            stmt.setString(2, classroom.getName());
            stmt.setInt(3, classroom.getCapacity());
            stmt.setString(4, classroom.getAgeGroup());
            stmt.setString(5, teacherId);
            stmt.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    /**
     * Saves a child, or updates him if he already exists (UC-02, UC-03, UC-10, UC-11).
     *
     * @param child the child to save
     */
    public static void saveChild(Child child) {
        String sql = "INSERT OR REPLACE INTO children VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        String parentId = null;
        if (child.getParent() != null) {
            parentId = child.getParent().getId();
        }
        String classroomId = null;
        if (child.getClassroom() != null) {
            classroomId = child.getClassroom().getId();
        }
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, child.getId());
            stmt.setString(2, child.getFullName());
            stmt.setInt(3, child.getAge());
            stmt.setString(4, parentId);
            stmt.setString(5, classroomId);
            stmt.setString(6, child.getAllergies());
            stmt.setString(7, child.getHealthNotes());
            stmt.setDouble(8, child.getTuitionFee());
            stmt.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    /**
     * Saves today's attendance of a child (UC-06).
     *
     * @param child  the child
     * @param status "Present", "Absent" or "Late"
     */
    public static void saveAttendance(Child child, String status) {
        String sql = "INSERT INTO attendance (child_id, date, status) VALUES (?, ?, ?)";
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, child.getId());
            stmt.setString(2, LocalDate.now().toString());
            stmt.setString(3, status);
            stmt.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    /**
     * Saves a payment and its invoice (UC-12).
     *
     * @param child   the child
     * @param amount  the amount paid
     * @param invoice the invoice text
     */
    public static void savePayment(Child child, double amount, String invoice) {
        String sql = "INSERT INTO payments (child_id, amount, date, invoice) VALUES (?, ?, ?, ?)";
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, child.getId());
            stmt.setDouble(2, amount);
            stmt.setString(3, LocalDate.now().toString());
            stmt.setString(4, invoice);
            stmt.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    /**
     * Saves a daily activity of a classroom (UC-08).
     *
     * @param classroom the classroom
     * @param activity  the activity, for example "Drawing"
     */
    public static void saveActivity(Classroom classroom, String activity) {
        String sql = "INSERT INTO activities (classroom_id, activity, date) VALUES (?, ?, ?)";
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, classroom.getId());
            stmt.setString(2, activity);
            stmt.setString(3, LocalDate.now().toString());
            stmt.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    /**
     * Saves a progress report about a child (UC-09).
     *
     * @param child   the child
     * @param teacher the teacher who wrote it
     * @param report  the report text
     */
    public static void saveProgressReport(Child child, Teacher teacher, String report) {
        String sql = "INSERT INTO progress_reports (child_id, teacher_id, report, date) VALUES (?, ?, ?, ?)";
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, child.getId());
            stmt.setString(2, teacher.getId());
            stmt.setString(3, report);
            stmt.setString(4, LocalDate.now().toString());
            stmt.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    /**
     * Saves an announcement sent to a parent (UC-13).
     *
     * @param parent  the parent
     * @param sender  who sent it, for example "Director"
     * @param message the message
     */
    public static void saveAnnouncement(Parent parent, String sender, String message) {
        String sql = "INSERT INTO announcements (parent_id, sender, message, date) VALUES (?, ?, ?, ?)";
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, parent.getId());
            stmt.setString(2, sender);
            stmt.setString(3, message);
            stmt.setString(4, LocalDate.now().toString());
            stmt.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // ===================== 3. Finding one record (SELECT) =====================

    /**
     * Creates the right kind of user object from a role name.
     * The extra data of each role (office, specialty...) is not stored, so it is empty.
     *
     * @param role     the role, for example "Teacher"
     * @param id       the ID
     * @param fullName the full name
     * @param phone    the phone number
     * @return the new user, or null if the role is unknown
     */
    public static Person createUserObject(String role, String id, String fullName, String phone) {
        if (role.equals("Administrator")) {
            return new Administrator(id, fullName, phone, "");
        } else if (role.equals("Director")) {
            return new Director(id, fullName, phone, "");
        } else if (role.equals("Teacher")) {
            return new Teacher(id, fullName, phone, "");
        } else if (role.equals("Parent")) {
            return new Parent(id, fullName, phone);
        } else if (role.equals("Accountant")) {
            return new Accountant(id, fullName, phone, "");
        }
        return null;
    }

    /**
     * Finds a user by his ID.
     *
     * @param id the user's ID
     * @return the user, or null if not found
     */
    public static Person findUser(String id) {
        String sql = "SELECT * FROM users WHERE id = ?";
        Person user = null;
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                user = createUserObject(rs.getString("role"), rs.getString("id"),
                        rs.getString("full_name"), rs.getString("phone"));
                if (user != null) {
                    user.setUsername(rs.getString("username"));
                    user.setPassword(rs.getString("password"));
                    user.setActive(rs.getInt("active") == 1);
                }
            }
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return user;
    }

    /**
     * Checks if a username is already used by another account.
     *
     * @param username the username
     * @return true if it is already used
     */
    public static boolean usernameExists(String username) {
        String sql = "SELECT id FROM users WHERE username = ?";
        boolean found = false;
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            found = rs.next();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return found;
    }

    /**
     * Checks if there is at least one user in the database.
     *
     * @return true if the users table is not empty
     */
    public static boolean hasUsers() {
        String sql = "SELECT COUNT(*) FROM users";
        int count = 0;
        try {
            Connection conn = connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            if (rs.next()) {
                count = rs.getInt(1);
            }
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return count > 0;
    }

    /**
     * Finds a child by his ID, with his parent and classroom.
     *
     * @param id the child's ID
     * @return the child, or null if not found
     */
    public static Child findChild(String id) {
        String sql = "SELECT * FROM children WHERE id = ?";
        Child child = null;
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Parent parent = null;
                Person person = findUser(rs.getString("parent_id"));
                if (person instanceof Parent) {
                    parent = (Parent) person;
                }
                child = new Child(rs.getString("id"), rs.getString("full_name"),
                        rs.getInt("age"), parent, rs.getString("allergies"));
                child.setHealthNotes(rs.getString("health_notes"));
                child.setTuitionFee(rs.getDouble("tuition_fee"));
                child.setClassroom(findClassroomInfo(rs.getString("classroom_id")));
            }
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        } catch (InvalidDataException e) {
            System.out.println("Data error: " + e.getMessage());
        }
        return child;
    }

    /**
     * Finds the main data of a classroom (without its children).
     *
     * @param id the classroom's ID
     * @return the classroom, or null if not found
     */
    private static Classroom findClassroomInfo(String id) {
        String sql = "SELECT * FROM classrooms WHERE id = ?";
        Classroom classroom = null;
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                classroom = new Classroom(rs.getString("id"), rs.getString("name"),
                        rs.getInt("capacity"), rs.getString("age_group"));
                Person person = findUser(rs.getString("teacher_id"));
                if (person instanceof Teacher) {
                    classroom.setTeacher((Teacher) person);
                }
            }
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return classroom;
    }

    /**
     * Finds a classroom by its ID, with its teacher and all its children.
     *
     * @param id the classroom's ID
     * @return the classroom, or null if not found
     */
    public static Classroom findClassroom(String id) {
        Classroom classroom = findClassroomInfo(id);
        if (classroom == null) {
            return null;
        }
        String sql = "SELECT id FROM children WHERE classroom_id = ?";
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Child child = findChild(rs.getString("id"));
                if (child != null) {
                    classroom.addChild(child);
                }
            }
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        } catch (InvalidDataException e) {
            System.out.println("Data error: " + e.getMessage());
        }
        return classroom;
    }

    /**
     * Checks a username and password (login).
     *
     * @param username the username
     * @param password the password
     * @return the user, or null if the data is wrong or the account is disabled
     */
    public static Person login(String username, String password) {
        String sql = "SELECT id FROM users WHERE username = ? AND password = ? AND active = 1";
        String id = null;
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                id = rs.getString("id");
            }
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        if (id == null) {
            return null;
        }
        return findUser(id);
    }

    // ===================== 4. Lists and reports (SELECT) =====================

    /**
     * Runs a SELECT and turns every row into one line of text.
     * The other list methods use it, so the reading code is written once.
     *
     * @param sql       the SELECT command (with at most one ?)
     * @param value     the value for the ?, or null if there is no ?
     * @param columns   the columns to show on each line
     * @param emptyText the text to return if there are no rows
     * @return the rows as text
     */
    private static String readRows(String sql, String value, String[] columns, String emptyText) {
        String result = "";
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            if (value != null) {
                stmt.setString(1, value);
            }
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String line = "";
                for (int i = 0; i < columns.length; i++) {
                    if (i > 0) {
                        line = line + " | ";
                    }
                    line = line + rs.getString(columns[i]);
                }
                result = result + line + "\n";
            }
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        if (result.equals("")) {
            return emptyText;
        }
        return result;
    }

    /**
     * Returns the full attendance history of a child (UC-07).
     *
     * @param child the child
     * @return one line for each day
     */
    public static String getAttendanceHistory(Child child) {
        String sql = "SELECT date, status FROM attendance WHERE child_id = ? ORDER BY id";
        String[] columns = {"date", "status"};
        return readRows(sql, child.getId(), columns, "No attendance recorded.");
    }

    /**
     * Returns the payment history of a child (UC-12).
     *
     * @param child the child
     * @return one line for each payment
     */
    public static String getPaymentHistory(Child child) {
        String sql = "SELECT date, amount, invoice FROM payments WHERE child_id = ? ORDER BY id";
        String[] columns = {"date", "amount", "invoice"};
        return readRows(sql, child.getId(), columns, "No payments recorded.");
    }

    /**
     * Returns the progress reports of a child (UC-09).
     *
     * @param child the child
     * @return one line for each report
     */
    public static String getProgressReports(Child child) {
        String sql = "SELECT date, report FROM progress_reports WHERE child_id = ? ORDER BY id";
        String[] columns = {"date", "report"};
        return readRows(sql, child.getId(), columns, "No progress reports yet.");
    }

    /**
     * Returns the activities of a classroom (UC-08).
     *
     * @param classroom the classroom
     * @return one line for each activity
     */
    public static String getActivities(Classroom classroom) {
        String sql = "SELECT date, activity FROM activities WHERE classroom_id = ? ORDER BY id";
        String[] columns = {"date", "activity"};
        return readRows(sql, classroom.getId(), columns, "No activities yet.");
    }

    /**
     * Returns the announcements sent to a parent (UC-13).
     *
     * @param parent the parent
     * @return one line for each announcement
     */
    public static String getAnnouncements(Parent parent) {
        String sql = "SELECT date, sender, message FROM announcements WHERE parent_id = ? ORDER BY id";
        String[] columns = {"date", "sender", "message"};
        return readRows(sql, parent.getId(), columns, "No announcements.");
    }

    /**
     * Returns all users (UC-01).
     *
     * @return one line for each user
     */
    public static String getAllUsers() {
        String sql = "SELECT id, full_name, role, username, active FROM users ORDER BY role";
        String[] columns = {"id", "full_name", "role", "username", "active"};
        return readRows(sql, null, columns, "No users.");
    }

    /**
     * Returns all children (UC-02).
     *
     * @return one line for each child
     */
    public static String getAllChildren() {
        String sql = "SELECT id, full_name, age, parent_id, classroom_id FROM children ORDER BY id";
        String[] columns = {"id", "full_name", "age", "parent_id", "classroom_id"};
        return readRows(sql, null, columns, "No children.");
    }

    /**
     * Returns the IDs of all classrooms, one in each line.
     *
     * @return the classroom IDs
     */
    public static String getAllClassroomIds() {
        String sql = "SELECT id FROM classrooms ORDER BY id";
        String[] columns = {"id"};
        return readRows(sql, null, columns, "");
    }

    /**
     * Counts the rows of a table.
     *
     * @param table the table name
     * @return the number of rows
     */
    private static int countRows(String table) {
        String sql = "SELECT COUNT(*) FROM " + table;
        int count = 0;
        try {
            Connection conn = connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            if (rs.next()) {
                count = rs.getInt(1);
            }
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return count;
    }

    /**
     * Returns the number of payments saved so far.
     * It is used to give each invoice a new number.
     *
     * @return the number of payments
     */
    public static int countPayments() {
        return countRows("payments");
    }

    /**
     * Returns a short management summary (UC-14).
     *
     * @return the number of users, classrooms and children
     */
    public static String getManagementSummary() {
        return countRows("users") + " users, " + countRows("classrooms") + " classrooms, "
                + countRows("children") + " children";
    }

    /**
     * Returns a short financial summary (UC-14).
     *
     * @return the number of payments and their total
     */
    public static String getFinancialSummary() {
        String sql = "SELECT COUNT(*), SUM(amount) FROM payments";
        int count = 0;
        double total = 0;
        try {
            Connection conn = connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            if (rs.next()) {
                count = rs.getInt(1);
                total = rs.getDouble(2);
            }
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return count + " payments, total " + total;
    }

    // ===================== 5. Deleting data (DELETE) =====================

    /**
     * Deletes the rows of a table that have a given value in one column.
     *
     * @param table  the table name
     * @param column the column to check
     * @param value  the value of the rows to delete
     */
    private static void deleteRows(String table, String column, String value) {
        String sql = "DELETE FROM " + table + " WHERE " + column + " = ?";
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, value);
            stmt.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    /**
     * Counts the rows of a table that have a given value in one column.
     *
     * @param table  the table name
     * @param column the column to check
     * @param value  the value to look for
     * @return the number of rows
     */
    private static int countLinks(String table, String column, String value) {
        String sql = "SELECT COUNT(*) FROM " + table + " WHERE " + column + " = ?";
        int count = 0;
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, value);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                count = rs.getInt(1);
            }
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return count;
    }

    /**
     * Deletes a child with his attendance and progress reports.
     * His payments are kept, because they are financial records.
     *
     * @param childId the child's ID
     */
    public static void deleteChild(String childId) {
        deleteRows("attendance", "child_id", childId);
        deleteRows("progress_reports", "child_id", childId);
        deleteRows("children", "id", childId);
    }

    /**
     * Deletes a classroom with its activities.
     *
     * @param classroomId the classroom's ID
     */
    public static void deleteClassroom(String classroomId) {
        deleteRows("activities", "classroom_id", classroomId);
        deleteRows("classrooms", "id", classroomId);
    }

    /**
     * Checks if a user is still linked to children, classrooms or progress reports.
     *
     * @param userId the user's ID
     * @return true if the user is still linked to other data
     */
    public static boolean isUserLinked(String userId) {
        int links = countLinks("children", "parent_id", userId)
                + countLinks("classrooms", "teacher_id", userId)
                + countLinks("progress_reports", "teacher_id", userId);
        return links > 0;
    }

    /**
     * Deletes a user with the announcements sent to him.
     *
     * @param userId the user's ID
     */
    public static void deleteUser(String userId) {
        deleteRows("announcements", "parent_id", userId);
        deleteRows("users", "id", userId);
    }
}
