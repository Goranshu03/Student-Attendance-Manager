import java.util.List;
import java.util.ArrayList;

/**
 * StudentManager.java
 * Handles all CRUD operations for Student records.
 * Acts as the "service layer" between the Main menu and FileStorage.
 */
public class StudentManager {
    private List<Student> students;

    public StudentManager() {
        this.students = FileStorage.loadStudents();
    }

    // CREATE
    public boolean addStudent(String id, String name, String rollNumber) {
        if (findById(id) != null) {
            return false; // ID already exists
        }
        students.add(new Student(id, name, rollNumber));
        FileStorage.saveStudents(students);
        return true;
    }

    // READ (single)
    public Student findById(String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    // READ (all)
    public List<Student> getAllStudents() {
        return students;
    }

    // UPDATE
    public boolean updateStudent(String id, String newName, String newRollNumber) {
        Student s = findById(id);
        if (s == null) {
            return false;
        }
        s.setName(newName);
        s.setRollNumber(newRollNumber);
        FileStorage.saveStudents(students);
        return true;
    }

    // DELETE
    public boolean deleteStudent(String id) {
        Student s = findById(id);
        if (s == null) {
            return false;
        }
        students.remove(s);
        FileStorage.saveStudents(students);
        return true;
    }

    public boolean isEmpty() {
        return students.isEmpty();
    }
}
