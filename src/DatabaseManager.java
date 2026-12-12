import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

/**
 * Connects the system to the SQLite database and saves its data.
 * All methods are static, so they are called with the class name,
 * for example DatabaseManager.saveUser(teacher).
 *
 * @author Saleh
 * @version 2.0
 */
public class DatabaseManager {

    /** The database file. It is created next to the project the first time. */
    private static final String URL = "jdbc:sqlite:kindergarten.db";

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
     * Creates the five tables if they do not exist yet.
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

        try {
            Connection conn = connect();
            Statement stmt = conn.createStatement();
            stmt.execute(users);
            stmt.execute(classrooms);
            stmt.execute(children);
            stmt.execute(attendance);
            stmt.execute(payments);
            conn.close();
            System.out.println("Database is ready.");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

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
     * Returns the full attendance history of a child (UC-07).
     *
     * @param child the child
     * @return one line for each day, or a message if there is nothing
     */
    public static String getAttendanceHistory(Child child) {
        String sql = "SELECT date, status FROM attendance WHERE child_id = ? ORDER BY id";
        String result = "";
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, child.getId());
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                result = result + rs.getString("date") + ": " + rs.getString("status") + "\n";
            }
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        if (result.equals("")) {
            return "No attendance recorded.";
        }
        return result;
    }

    /**
     * Checks a username and password in the database (login).
     * It creates the right kind of user from the saved role.
     *
     * @param username the username
     * @param password the password
     * @return the user, or null if the data is wrong or the account is disabled
     */
    public static Person login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ? AND active = 1";
        Person user = null;
        try {
            Connection conn = connect();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String id = rs.getString("id");
                String name = rs.getString("full_name");
                String phone = rs.getString("phone");
                String role = rs.getString("role");

                if (role.equals("Administrator")) {
                    user = new Administrator(id, name, phone, "");
                } else if (role.equals("Director")) {
                    user = new Director(id, name, phone, "");
                } else if (role.equals("Teacher")) {
                    user = new Teacher(id, name, phone, "");
                } else if (role.equals("Parent")) {
                    user = new Parent(id, name, phone);
                } else if (role.equals("Accountant")) {
                    user = new Accountant(id, name, phone, "");
                }
                if (user != null) {
                    user.setUsername(username);
                    user.setPassword(password);
                    user.setActive(true);
                }
            }
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return user;
    }
}

