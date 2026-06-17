import java.util.List;
import java.util.ArrayList;

/**
 * AttendanceManager.java
 * Handles all CRUD operations for AttendanceRecord entries.
 */
public class AttendanceManager {
    private List<AttendanceRecord> records;

    public AttendanceManager() {
        this.records = FileStorage.loadAttendance();
    }

    // CREATE / UPDATE (mark attendance — overwrites if same student+date exists)
    public void markAttendance(String studentId, String date, String status) {
        AttendanceRecord existing = findRecord(studentId, date);
        if (existing != null) {
            existing.setStatus(status);
        } else {
            records.add(new AttendanceRecord(studentId, date, status));
        }
        FileStorage.saveAttendance(records);
    }

    // READ (single)
    public AttendanceRecord findRecord(String studentId, String date) {
        for (AttendanceRecord r : records) {
            if (r.getStudentId().equalsIgnoreCase(studentId) && r.getDate().equals(date)) {
                return r;
            }
        }
        return null;
    }

    // READ (all records for one student)
    public List<AttendanceRecord> getRecordsForStudent(String studentId) {
        List<AttendanceRecord> result = new ArrayList<>();
        for (AttendanceRecord r : records) {
            if (r.getStudentId().equalsIgnoreCase(studentId)) {
                result.add(r);
            }
        }
        return result;
    }

    // READ (all records for one date)
    public List<AttendanceRecord> getRecordsForDate(String date) {
        List<AttendanceRecord> result = new ArrayList<>();
        for (AttendanceRecord r : records) {
            if (r.getDate().equals(date)) {
                result.add(r);
            }
        }
        return result;
    }

    // READ (all)
    public List<AttendanceRecord> getAllRecords() {
        return records;
    }

    // DELETE
    public boolean deleteRecord(String studentId, String date) {
        AttendanceRecord r = findRecord(studentId, date);
        if (r == null) {
            return false;
        }
        records.remove(r);
        FileStorage.saveAttendance(records);
        return true;
    }

    // Calculate attendance percentage for a student
    public double getAttendancePercentage(String studentId) {
        List<AttendanceRecord> studentRecords = getRecordsForStudent(studentId);
        if (studentRecords.isEmpty()) {
            return 0.0;
        }
        long presentCount = studentRecords.stream()
                .filter(r -> r.getStatus().equalsIgnoreCase("Present"))
                .count();
        return (presentCount * 100.0) / studentRecords.size();
    }
}
