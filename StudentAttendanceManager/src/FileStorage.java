import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * FileStorage.java
 * Handles all file read/write operations.
 * Keeping file I/O isolated here = modular design (easy to swap storage later).
 */
public class FileStorage {
    private static final String STUDENTS_FILE = "data/students.csv";
    private static final String ATTENDANCE_FILE = "data/attendance.csv";

    /**
     * Ensures the data directory and files exist before any read/write happens.
     */
    public static void initStorage() {
        File dir = new File("data");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        createFileIfMissing(STUDENTS_FILE);
        createFileIfMissing(ATTENDANCE_FILE);
    }

    private static void createFileIfMissing(String path) {
        File file = new File(path);
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Error creating file " + path + ": " + e.getMessage());
        }
    }

    // ---------- STUDENT FILE OPERATIONS ----------

    public static List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(STUDENTS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    students.add(Student.fromCSV(line));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading students file: " + e.getMessage());
        }
        return students;
    }

    public static void saveStudents(List<Student> students) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(STUDENTS_FILE))) {
            for (Student s : students) {
                writer.write(s.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing students file: " + e.getMessage());
        }
    }

    // ---------- ATTENDANCE FILE OPERATIONS ----------

    public static List<AttendanceRecord> loadAttendance() {
        List<AttendanceRecord> records = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(ATTENDANCE_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    records.add(AttendanceRecord.fromCSV(line));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading attendance file: " + e.getMessage());
        }
        return records;
    }

    public static void saveAttendance(List<AttendanceRecord> records) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ATTENDANCE_FILE))) {
            for (AttendanceRecord r : records) {
                writer.write(r.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing attendance file: " + e.getMessage());
        }
    }
}
