import java.util.List;
import java.util.Scanner;

/**
 * Main.java
 * Entry point — console menu that ties StudentManager and AttendanceManager together.
 */
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static StudentManager studentManager;
    private static AttendanceManager attendanceManager;

    public static void main(String[] args) {
        FileStorage.initStorage();
        studentManager = new StudentManager();
        attendanceManager = new AttendanceManager();

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt();
            switch (choice) {
                case 1:
                    studentMenu();
                    break;
                case 2:
                    attendanceMenu();
                    break;
                case 3:
                    reportsMenu();
                    break;
                case 0:
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }

    // ---------- MAIN MENU ----------

    private static void printMainMenu() {
        System.out.println("\n===== STUDENT ATTENDANCE MANAGER =====");
        System.out.println("1. Manage Students");
        System.out.println("2. Manage Attendance");
        System.out.println("3. View Reports");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    // ---------- STUDENT CRUD MENU ----------

    private static void studentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Manage Students ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice: ");
            int choice = readInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewAllStudents(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Roll Number: ");
        String roll = scanner.nextLine().trim();

        if (id.isEmpty() || name.isEmpty() || roll.isEmpty()) {
            System.out.println("Error: Fields cannot be empty.");
            return;
        }

        boolean added = studentManager.addStudent(id, name, roll);
        if (added) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("Error: Student ID already exists.");
        }
    }

    private static void viewAllStudents() {
        List<Student> students = studentManager.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n--- All Students ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        String id = scanner.nextLine().trim();
        Student existing = studentManager.findById(id);
        if (existing == null) {
            System.out.println("Error: Student not found.");
            return;
        }
        System.out.print("Enter new Name (current: " + existing.getName() + "): ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter new Roll Number (current: " + existing.getRollNumber() + "): ");
        String roll = scanner.nextLine().trim();

        if (name.isEmpty()) name = existing.getName();
        if (roll.isEmpty()) roll = existing.getRollNumber();

        studentManager.updateStudent(id, name, roll);
        System.out.println("Student updated successfully.");
    }

    private static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        String id = scanner.nextLine().trim();
        boolean deleted = studentManager.deleteStudent(id);
        System.out.println(deleted ? "Student deleted successfully." : "Error: Student not found.");
    }

    // ---------- ATTENDANCE CRUD MENU ----------

    private static void attendanceMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Manage Attendance ---");
            System.out.println("1. Mark Attendance");
            System.out.println("2. View Attendance by Date");
            System.out.println("3. View Attendance by Student");
            System.out.println("4. Delete Attendance Record");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice: ");
            int choice = readInt();

            switch (choice) {
                case 1: markAttendance(); break;
                case 2: viewByDate(); break;
                case 3: viewByStudent(); break;
                case 4: deleteAttendance(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void markAttendance() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();
        if (studentManager.findById(id) == null) {
            System.out.println("Error: Student ID does not exist. Add the student first.");
            return;
        }
        System.out.print("Enter Date (yyyy-MM-dd): ");
        String date = scanner.nextLine().trim();
        System.out.print("Enter Status (Present/Absent): ");
        String status = scanner.nextLine().trim();

        if (!status.equalsIgnoreCase("Present") && !status.equalsIgnoreCase("Absent")) {
            System.out.println("Error: Status must be 'Present' or 'Absent'.");
            return;
        }

        attendanceManager.markAttendance(id, date, status);
        System.out.println("Attendance marked successfully.");
    }

    private static void viewByDate() {
        System.out.print("Enter Date (yyyy-MM-dd): ");
        String date = scanner.nextLine().trim();
        List<AttendanceRecord> records = attendanceManager.getRecordsForDate(date);
        if (records.isEmpty()) {
            System.out.println("No attendance records found for this date.");
            return;
        }
        System.out.println("\n--- Attendance on " + date + " ---");
        for (AttendanceRecord r : records) {
            Student s = studentManager.findById(r.getStudentId());
            String name = (s != null) ? s.getName() : "Unknown";
            System.out.println(name + " (" + r.getStudentId() + "): " + r.getStatus());
        }
    }

    private static void viewByStudent() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();
        List<AttendanceRecord> records = attendanceManager.getRecordsForStudent(id);
        if (records.isEmpty()) {
            System.out.println("No attendance records found for this student.");
            return;
        }
        System.out.println("\n--- Attendance for Student " + id + " ---");
        for (AttendanceRecord r : records) {
            System.out.println(r.getDate() + ": " + r.getStatus());
        }
    }

    private static void deleteAttendance() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter Date (yyyy-MM-dd): ");
        String date = scanner.nextLine().trim();
        boolean deleted = attendanceManager.deleteRecord(id, date);
        System.out.println(deleted ? "Record deleted successfully." : "Error: Record not found.");
    }

    // ---------- REPORTS MENU ----------

    private static void reportsMenu() {
        System.out.println("\n--- Reports ---");
        List<Student> students = studentManager.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println(String.format("%-10s %-20s %-10s", "ID", "Name", "Attendance %"));
        for (Student s : students) {
            double pct = attendanceManager.getAttendancePercentage(s.getId());
            System.out.println(String.format("%-10s %-20s %.2f%%", s.getId(), s.getName(), pct));
        }
    }

    // ---------- HELPER ----------

    private static int readInt() {
        try {
            int val = Integer.parseInt(scanner.nextLine().trim());
            return val;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
