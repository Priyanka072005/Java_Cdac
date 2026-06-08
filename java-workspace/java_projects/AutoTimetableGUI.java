import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AutoTimetableGUI extends JFrame {

    static class Period {
        String day, slot, subject, teacher;

        Period(String day, String slot, String subject, String teacher) {
            this.day = day;
            this.slot = slot;
            this.subject = subject;
            this.teacher = teacher;
        }
    }

    static class Teacher {
        String name;
        boolean available = true;

        Teacher(String name) {
            this.name = name;
        }
    }

    static List<Period> timetable = new ArrayList<>();
    static List<Teacher> teachers = new ArrayList<>();

    static DefaultTableModel tableModel;

    public AutoTimetableGUI() {

        setTitle("Auto School Timetable Generator");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Table setup
        tableModel = new DefaultTableModel(new String[]{"Day", "Slot", "Subject", "Teacher"}, 0);
        JTable table = new JTable(tableModel);

        JScrollPane pane = new JScrollPane(table);
        add(pane, BorderLayout.CENTER);

        // Buttons
        JPanel panel = new JPanel();
        JButton regenerateBtn = new JButton("Regenerate Timetable");
        JButton absentBtn = new JButton("Mark Teacher Absent");

        panel.add(regenerateBtn);
        panel.add(absentBtn);

        add(panel, BorderLayout.SOUTH);

        // Sample data
        loadData();
        refreshTable();

        regenerateBtn.addActionListener(e -> regenerate());
        absentBtn.addActionListener(e -> markAbsent());
    }

    void loadData() {
        teachers.add(new Teacher("Ms. Priya"));
        teachers.add(new Teacher("Mr. Raj"));
        teachers.add(new Teacher("Mr. Singh"));

        timetable.add(new Period("Mon", "P1", "English", "Mr. Raj"));
        timetable.add(new Period("Mon", "P2", "Maths", "Ms. Priya"));
        timetable.add(new Period("Mon", "P3", "Science", "Mr. Singh"));
    }

    void refreshTable() {
        tableModel.setRowCount(0);
        for (Period p : timetable) {
            tableModel.addRow(new Object[]{p.day, p.slot, p.subject, p.teacher});
        }
    }

    void markAbsent() {
        for (Teacher t : teachers) {
            if (t.name.equals("Ms. Priya")) {
                t.available = false;
                JOptionPane.showMessageDialog(this, "Ms. Priya marked absent!");
                regenerate();
                return;
            }
        }
    }

    void regenerate() {
        for (Period p : timetable) {
            if (p.teacher.equals("Ms. Priya")) {
                p.teacher = "TBD";
            }
        }

        JOptionPane.showMessageDialog(this, "Timetable regenerated!");
        refreshTable();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AutoTimetableGUI().setVisible(true));
    }
}
