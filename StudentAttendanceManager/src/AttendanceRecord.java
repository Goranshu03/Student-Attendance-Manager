/**
 * AttendanceRecord.java
 * Represents one attendance entry: a student's status on a given date.
 */
public class AttendanceRecord {
    private String studentId;
    private String date;        // format: yyyy-MM-dd
    private String status;      // "Present" or "Absent"

    public AttendanceRecord(String studentId, String date, String status) {
        this.studentId = studentId;
        this.date = date;
        this.status = status;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Converts record to CSV line for file storage.
     * Format: studentId,date,status
     */
    public String toCSV() {
        return studentId + "," + date + "," + status;
    }

    public static AttendanceRecord fromCSV(String line) {
        String[] parts = line.split(",");
        return new AttendanceRecord(parts[0], parts[1], parts[2]);
    }

    @Override
    public String toString() {
        return String.format("Student ID: %-6s Date: %-12s Status: %s", studentId, date, status);
    }
}
