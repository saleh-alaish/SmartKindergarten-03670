/**
 * Starts the Smart Kindergarten system.
 * For now it runs a demo that tests all the classes.
 *
 * @author Saleh
 * @version 2.0
 */
public class Main {

    /**
     * The program starts here.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        runDemo();
    }

    /**
     * Tests the main use cases of the system in the console.
     */
    public static void runDemo() {
        // 0. Prepare the database tables
        DatabaseManager.createTables();

        // 1. Create the five users (inheritance from Person)
        Administrator admin = new Administrator("ADM-01", "Omar Hassan", "0910000001", "Super Admin");
        Director director = new Director("DIR-01", "Khaled Mansour", "0910000003", "Main Office");
        Teacher teacher = new Teacher("TCH-01", "Mona Salem", "0910000004", "Early Education");
        Parent parent = new Parent("PAR-01", "Youssef Saleh", "0910000005");
        Accountant accountant = new Accountant("ACC-01", "Sara Ali", "0910000002", "Finance Office");

        // 2. Classroom and teacher (UC-04, UC-05)
        Classroom roomA = director.createClassroom("CLS-01", "Sunflowers", 2, "4-5 years");
        director.assignTeacher(teacher, roomA);

        try {
            // 3. Accounts and login (UC-01)
            admin.createAccount(admin, "omar", "1234");
            admin.createAccount(director, "khaled", "1234");
            admin.createAccount(teacher, "mona", "1234");
            admin.createAccount(parent, "youssef", "1234");
            admin.createAccount(accountant, "sara", "1234");
            System.out.println("Login mona/1234: " + teacher.checkLogin("mona", "1234"));
            System.out.println("Login mona/0000: " + teacher.checkLogin("mona", "0000"));

            // 4. Children and enrollment (UC-02, UC-03)
            Child child1 = new Child("CHD-01", "Adam Youssef", 4, parent);
            Child child2 = new Child("CHD-02", "Lina Youssef", 5, parent, "Peanuts");
            Child child3 = new Child("CHD-03", "Sami Tariq", 4, null);
            parent.requestEnrollment(child1, roomA);
            director.approveEnrollment(child1, roomA);
            director.approveEnrollment(child2, roomA);

            // 5. Teacher work (UC-06, UC-08, UC-09, UC-10)
            teacher.recordAttendance(child1, "Present");
            teacher.recordAttendance(child2, "Late");
            teacher.addActivity(roomA, "Drawing");
            teacher.writeProgressReport(child1, "Good participation today");
            teacher.addHealthNote(child2, "Needs inhaler after sport");

            // 6. Parent sees only his own child (UC-07)
            parent.viewAttendance(child1);
            parent.viewAttendance(child3);

            // 7. Announcements (UC-13)
            director.sendAnnouncement(parent, "Semester starts on Sunday.");

            // 8. Fees and payments (UC-11, UC-12)
            accountant.setTuitionFee(child1, 600);
            System.out.println(accountant.recordPayment(child1, 250));

            // 9. Exception: the classroom is full (capacity 2)
            director.approveEnrollment(child3, roomA);
        } catch (InvalidDataException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 10. Exception: wrong child age
        try {
            Child wrongChild = new Child("CHD-09", "Test Child", 10, parent);
        } catch (InvalidDataException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 11. Polymorphism: each user answers with his own role
        Person[] users = {admin, director, teacher, parent, accountant};
        for (int i = 0; i < users.length; i++) {
            System.out.println(users[i].getFullName() + " -> " + users[i].getRole());
        }

        // 12. Login from the database: the right type of user comes back
        Person loggedIn = DatabaseManager.login("mona", "1234");
        if (loggedIn != null) {
            System.out.println("Database login OK: " + loggedIn.getFullName() + " is a " + loggedIn.getRole());
        }
        if (DatabaseManager.login("mona", "0000") == null) {
            System.out.println("Database login with wrong password: refused");
        }

        // 13. Interface: unrelated classes share the Reportable contract
        Reportable[] reports = {director, accountant, roomA};
        for (int i = 0; i < reports.length; i++) {
            System.out.println(reports[i].generateReport());
        }
    }
}
