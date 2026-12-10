import java.util.ArrayList;
import java.util.Scanner;

/**
 * SCHOOL MANAGEMENT SYSTEM PRO
 * Main application: connects the seven school-management modules.
 * Data is kept in memory while the program is running.
 */
public class Main {
    public static final Scanner INPUT = new Scanner(System.in);

    public static final ArrayList<Student> STUDENTS = new ArrayList<>();
    public static final ArrayList<Teacher> TEACHERS = new ArrayList<>();
    public static final ArrayList<Course> COURSES = new ArrayList<>();
    public static final ArrayList<AttendanceRecord> ATTENDANCE = new ArrayList<>();
    public static final ArrayList<GradeRecord> GRADES = new ArrayList<>();
    public static final ArrayList<PaymentRecord> PAYMENTS = new ArrayList<>();

    public static class Student {
        int id;
        String name, email, grade, phone;
        Student(int id, String name, String email, String grade, String phone) {
            this.id=id; this.name=name; this.email=email; this.grade=grade; this.phone=phone;
        }
    }

    public static class Teacher {
        int id;
        String name, email, subject;
        Teacher(int id, String name, String email, String subject) {
            this.id=id; this.name=name; this.email=email; this.subject=subject;
        }
    }

    public static class Course {
        int id;
        String name, teacher, room;
        Course(int id, String name, String teacher, String room) {
            this.id=id; this.name=name; this.teacher=teacher; this.room=room;
        }
    }

    public static class AttendanceRecord {
        int studentId;
        String date, status;
        AttendanceRecord(int studentId, String date, String status) {
            this.studentId=studentId; this.date=date; this.status=status;
        }
    }

    public static class GradeRecord {
        int studentId;
        String subject;
        double score;
        GradeRecord(int studentId, String subject, double score) {
            this.studentId=studentId; this.subject=subject; this.score=score;
        }
    }

    public static class PaymentRecord {
        int studentId;
        String date, description;
        double amount;
        PaymentRecord(int studentId, String date, String description, double amount) {
            this.studentId=studentId; this.date=date; this.description=description; this.amount=amount;
        }
    }

    public static String readText(String prompt) {
        System.out.print(prompt);
        return INPUT.nextLine().trim();
    }

    public static int readInt(String prompt) {
        System.out.print(prompt);
        try { return Integer.parseInt(INPUT.nextLine().trim()); }
        catch (NumberFormatException ex) { System.out.println("Enter a whole number."); return -1; }
    }

    public static double readDouble(String prompt) {
        System.out.print(prompt);
        try { return Double.parseDouble(INPUT.nextLine().trim()); }
        catch (NumberFormatException ex) { System.out.println("Enter a valid number."); return -1; }
    }

    public static boolean nonEmpty(String... values) {
        for (String value : values) if (value == null || value.trim().isEmpty()) return false;
        return true;
    }

    public static Student findStudent(int id) {
        for (Student s : STUDENTS) if (s.id == id) return s;
        return null;
    }

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\\n======================================");
            System.out.println("       SCHOOL MANAGEMENT SYSTEM PRO");
            System.out.println("======================================");
            System.out.println("1. Students management");
            System.out.println("2. Teachers management");
            System.out.println("3. Courses management");
            System.out.println("4. Attendance management");
            System.out.println("5. Grades management");
            System.out.println("6. Payments management");
            System.out.println("7. Reports and dashboard");
            System.out.println("0. Exit");
            int option = readInt("Choose an option: ");
            switch (option) {
                case 1: Students.menu(); break;
                case 2: Teachers.menu(); break;
                case 3: Courses.menu(); break;
                case 4: Attendance.menu(); break;
                case 5: Grades.menu(); break;
                case 6: Payments.menu(); break;
                case 7: Reports.menu(); break;
                case 0: running = false; System.out.println("System closed."); break;
                default: System.out.println("Invalid option.");
            }
        }
    }
}
