/**
 * Student.java
 * Represents a single student record.
 * Demonstrates OOP: encapsulation via private fields + getters/setters.
 */
public class Student {
    private String id;
    private String name;
    private String rollNumber;

    public Student(String id, String name, String rollNumber) {
        this.id = id;
        this.name = name;
        this.rollNumber = rollNumber;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    /**
     * Converts student object to a CSV line for file storage.
     * Format: id,name,rollNumber
     */
    public String toCSV() {
        return id + "," + name + "," + rollNumber;
    }

    /**
     * Recreates a Student object from a CSV line.
     */
    public static Student fromCSV(String line) {
        String[] parts = line.split(",");
        return new Student(parts[0], parts[1], parts[2]);
    }

    @Override
    public String toString() {
        return String.format("ID: %-6s Name: %-20s Roll No: %s", id, name, rollNumber);
    }
}
