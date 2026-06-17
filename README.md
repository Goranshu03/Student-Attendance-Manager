# Student Attendance Manager – Java Console Application

A console-based CRUD application to manage student records and daily attendance, built with core Java OOP and file handling (no external libraries or database required).

## Features
- Add, view, update, and delete student records
- Mark attendance (Present/Absent) per student per date
- View attendance by date or by student
- View attendance percentage report for all students
- Data persisted to plain CSV files — survives program restarts

## Folder Structure
```
StudentAttendanceManager/
├── src/
│   ├── Student.java            # Student model (OOP entity)
│   ├── AttendanceRecord.java   # Attendance entry model
│   ├── FileStorage.java        # Handles all file read/write (CSV)
│   ├── StudentManager.java     # CRUD logic for students
│   ├── AttendanceManager.java  # CRUD logic for attendance
│   └── Main.java               # Console menu / entry point
├── data/
│   ├── students.csv            # Auto-created on first run
│   └── attendance.csv          # Auto-created on first run
└── README.md
```

## Design Notes
- **Modular structure**: models, file storage, and business logic (managers) are separated from the console UI (`Main.java`), so any layer can be swapped or extended independently.
- **OOP principles**: encapsulation (private fields + getters/setters), single-responsibility classes.
- **File handling**: CSV format chosen for simplicity and human-readability; `FileStorage` is the only class that touches the filesystem.

## How to Compile & Run

From the `StudentAttendanceManager` folder:

```bash
cd src
javac *.java -d ../bin
cd ../bin
java Main
```

(Run `java Main` from the `bin` folder, or add `-cp bin` if running from elsewhere. The program automatically creates a `data/` folder with the required CSV files in your **current working directory** on first run — so run `java Main` from the project root if you want `data/` to land there, e.g. `java -cp bin Main` from `StudentAttendanceManager/`.)

## Sample Usage
```
===== STUDENT ATTENDANCE MANAGER =====
1. Manage Students
2. Manage Attendance
3. View Reports
0. Exit
Enter choice: 1

--- Manage Students ---
1. Add Student
...
Enter choice: 1
Enter Student ID: S1
Enter Name: Aarav Sharma
Enter Roll Number: 101
Student added successfully.
```

## Possible Future Enhancements
- Export reports to PDF/CSV summary
- Date-range attendance percentage
- GUI version using JavaFX or Swing
