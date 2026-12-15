import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DashboardFrame extends JFrame implements ActionListener {
    private Person user;
    private JPanel buttonPanel;

    public DashboardFrame(Person user) {
        this.user = user;
        setTitle("Smart Kindergarten - " + user.getRole());
        setSize(420, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel welcomeLabel = new JLabel("Welcome, " + user.getFullName()
                + " (" + user.getRole() + ")", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("SansSerif", Font.BOLD, 15));

        buttonPanel = new JPanel(new GridLayout(0, 1, 8, 8));
        addRoleButtons();
        addButton("Logout");

        JPanel mainPanel = new JPanel(new BorderLayout(10, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        mainPanel.add(welcomeLabel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        add(mainPanel);
    }

    private void addButton(String text) {
        JButton button = new JButton(text);
        button.setActionCommand(text);
        button.addActionListener(this);
        buttonPanel.add(button);
    }

    private void addRoleButtons() {
        String role = user.getRole();
        if (role.equals("Administrator")) {
            addButton("View all users");
            addButton("Create new account");
            addButton("Disable account");
        } else if (role.equals("Director")) {
            addButton("View all children");
            addButton("Add child");
            addButton("Create classroom");
            addButton("Assign teacher to classroom");
            addButton("Approve enrollment");
            addButton("View child health");
            addButton("Add health note");
            addButton("Send announcement");
            addButton("View classrooms");
            addButton("Management report");
        } else if (role.equals("Teacher")) {
            addButton("Record attendance");
            addButton("Add daily activity");
            addButton("Write progress report");
            addButton("View child health");
            addButton("Add health note");
            addButton("Send announcement");
        } else if (role.equals("Parent")) {
            addButton("View my child's attendance");
            addButton("View progress reports");
            addButton("View classroom activities");
            addButton("View announcements");
            addButton("Request enrollment");
        } else if (role.equals("Accountant")) {
            addButton("Set tuition fee");
            addButton("Record payment");
            addButton("View payment history");
            addButton("Financial report");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        if (command.equals("Logout")) {
            logout();
        }
    }

    private void logout() {
        dispose();
        new LoginFrame().setVisible(true);
    }
}