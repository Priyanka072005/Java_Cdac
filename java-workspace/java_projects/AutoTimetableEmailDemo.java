import java.util.*;
import java.util.stream.Collectors;

public class AutoTimetableEmailDemo {

    /* ---------- Domain classes ---------- */

    static class Teacher {
        final String id;
        final String name;
        boolean available = true;

        Teacher(String id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override public String toString() {
            return name + "(" + id + ")";
        }
    }

    static class Room {
        final String id;
        final int capacity;

        Room(String id, int capacity) {
            this.id = id;
            this.capacity = capacity;
        }

        @Override public String toString() {
            return id;
        }
    }

    static class Student {
        final String id;
        final String name;
        final String email;

        Student(String id, String name, String email) {
            this.id = id;
            this.name = name;
            this.email = email;
        }

        @Override public String toString() {
            return name + "(" + id + ")";
        }
    }

    static class Period {
        final String day;
        final int slot;
        String subject;
        Teacher teacher;
        Room room;

        Period(String day, int slot, String subject, Teacher teacher, Room room) {
            this.day = day;
            this.slot = slot;
            this.subject = subject;
            this.teacher = teacher;
            this.room = room;
        }

        String key() {
            return day + "-" + slot;
        }

        @Override public String toString() {
            return day + " P" + slot + " [" + subject + "] " +
                   (teacher != null ? teacher.name : "TBD") +
                   " in " + (room != null ? room.id : "TBD");
        }
    }

    static class SchoolClass {
        final String id;
        final List<Student> students;
        final Map<String, Period> timetable = new HashMap<>();

        SchoolClass(String id, List<Student> students) {
            this.id = id;
            this.students = new ArrayList<>(students);
        }

        void setPeriod(Period p) {
            timetable.put(p.key(), p);
        }

        List<Period> getAllPeriods() {
            return new ArrayList<>(timetable.values());
        }
    }

    /* ---------- Timetable Generator ---------- */

    static class TimetableGenerator {

        void regenerateForTeacherAbsence(List<SchoolClass> classes, Teacher absentTeacher) {

            absentTeacher.available = false;

            System.out.println("\nRegenerating timetable due to absence of " + absentTeacher.name);

            for (SchoolClass sc : classes) {
                for (Period p : sc.getAllPeriods()) {
                    if (p.teacher != null && p.teacher.id.equals(absentTeacher.id)) {
                        System.out.println(" Affected: " + sc.id + " - " + p);

                        // simple example: mark teacher TBD
                        p.teacher = null;
                    }
                }
            }
        }
    }

    /* ---------- Email Simulation ---------- */
    static class EmailService {
        void sendEmail(List<Student> students, SchoolClass sc, List<Period> changed) {
            System.out.println("\n===== EMAIL SIMULATION =====");

            System.out.println("Sending timetable update email to students of class: " + sc.id);

            System.out.println("Recipients:");
            for (Student s : students) {
                System.out.println(" - " + s.email);
            }

            System.out.println("\nUpdated periods:");
            for (Period p : changed) {
                System.out.println(" * " + p);
            }

            System.out.println("===== END EMAIL =====\n");
        }
    }

    /* ---------- Demo Main Method ---------- */
    public static void main(String[] args) {

        Teacher t1 = new Teacher("T1", "Mr. Raj");
        Teacher t2 = new Teacher("T2", "Ms. Priya");
        Teacher t3 = new Teacher("T3", "Mr. Singh");

        Room r1 = new Room("R1", 50);
        Room r2 = new Room("R2", 40);

        Student s1 = new Student("S1", "Anika", "anika@example.com");
        Student s2 = new Student("S2", "Rohit", "rohit@example.com");
        Student s3 = new Student("S3", "Meera", "meera@example.com");

        SchoolClass class10A = new SchoolClass("10A", Arrays.asList(s1, s2, s3));

        class10A.setPeriod(new Period("Mon", 1, "English", t1, r1));
        class10A.setPeriod(new Period("Mon", 2, "Maths", t2, r1));  // affected
        class10A.setPeriod(new Period("Mon", 3, "Science", t3, r2));

        List<SchoolClass> classes = Arrays.asList(class10A);

        TimetableGenerator generator = new TimetableGenerator();

        // simulate absence
        Teacher absent = t2;

        generator.regenerateForTeacherAbsence(classes, absent);

        // collect changed periods
        List<Period> changed = class10A.getAllPeriods().stream()
                .filter(p -> p.teacher == null)
                .collect(Collectors.toList());

        // email simulation
        EmailService mailer = new EmailService();
        mailer.sendEmail(class10A.students, class10A, changed);

        // print final timetable
        System.out.println("Final Timetable:");
        for (Period p : class10A.getAllPeriods()) {
            System.out.println(" " + p);
        }
    }
}
