import java.util.ArrayList;

public class AttendanceManager {
    private ArrayList<Student> students;
    private ArrayList<AttendanceRecord> records;

    public AttendanceManager() {
        students = new ArrayList<>();
        records = new ArrayList<>();
        loadSampleData();
    }

    private void loadSampleData() {
        Student s1 = new Student("2026-001", "Maria Santos", "Grade 11 - ICT");
        Student s2 = new Student("2026-002", "Juan Dela Cruz", "Grade 11 - ICT");
        Student s3 = new Student("2026-003", "Ana Reyes", "Grade 11 - ICT");

        students.add(s1);
        students.add(s2);
        students.add(s3);

        records.add(new DailyAttendance(s1, "November 12, 2026", "PRESENT", "OOP Java"));
        records.add(new DailyAttendance(s1, "November 13, 2026", "LATE", "OOP Java"));
        records.add(new EventAttendance(s1, "November 14, 2026", "PRESENT", "ICT Seminar"));
        records.add(new DailyAttendance(s2, "November 13, 2026", "ABSENT", "OOP Java"));
        records.add(new DailyAttendance(s3, "November 14, 2026", "PRESENT", "OOP Java"));
    }

    public boolean registerStudent(Student student) {
        if (findStudentById(student.getStudentId()) != null) {
            return false;
        }
        students.add(student);
        return true;
    }

    public Student findStudentById(String studentId) {
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(studentId.trim())) {
                return student;
            }
        }
        return null;
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public ArrayList<AttendanceRecord> getAllRecords() {
        return records;
    }

    public void addRecord(AttendanceRecord record) {
        records.add(record);
    }

    public boolean updateRecordStatus(int recordNumber, String newStatus) {
        if (recordNumber < 1 || recordNumber > records.size()) {
            return false;
        }
        records.get(recordNumber - 1).setStatus(newStatus);
        return true;
    }

    public boolean deleteRecord(int recordNumber) {
        if (recordNumber < 1 || recordNumber > records.size()) {
            return false;
        }
        records.remove(recordNumber - 1);
        return true;
    }

    // Method Overloading #1: Display all attendance records
    public void displayRecords() {
        if (records.isEmpty()) {
            System.out.println("No attendance records yet.");
            return;
        }
        for (int i = 0; i < records.size(); i++) {
            System.out.println("[Record #" + (i + 1) + "]");
            records.get(i).displayRecord();
            System.out.println();
        }
    }

    // Method Overloading #2: Display attendance records for one student
    public void displayRecords(String studentId) {
        boolean found = false;
        for (int i = 0; i < records.size(); i++) {
            AttendanceRecord record = records.get(i);
            if (record.getStudent().getStudentId().equalsIgnoreCase(studentId)) {
                System.out.println("[Record #" + (i + 1) + "]");
                record.displayRecord();
                System.out.println();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No attendance records found for this student.");
        }
    }

    public void searchStudents(String keyword) {
        boolean found = false;
        String search = keyword.trim().toLowerCase();

        for (Student student : students) {
            if (student.getStudentId().toLowerCase().contains(search)
                    || student.getName().toLowerCase().contains(search)) {
                found = true;
                displayStudentSummary(student);
                System.out.println("\n--- Record History ---");
                displayRecords(student.getStudentId());
            }
        }
        if (!found) {
            System.out.println("No matching student found.");
        }
    }

    public void displayStudentSummary(Student student) {
        int presentCount = 0;
        int absentCount = 0;
        int lateCount = 0;
        String latestDate = "N/A";
        String latestStatus = "N/A";

        for (AttendanceRecord record : records) {
            if (record.getStudent().getStudentId().equalsIgnoreCase(student.getStudentId())) {
                if (record.getStatus().equals("PRESENT")) {
                    presentCount++;
                } else if (record.getStatus().equals("ABSENT")) {
                    absentCount++;
                } else if (record.getStatus().equals("LATE")) {
                    lateCount++;
                }
                latestDate = record.getDate();
                latestStatus = record.getStatus();
            }
        }

        int total = presentCount + absentCount + lateCount;
        int rate = 0;
        if (total > 0) {
            rate = ((presentCount + lateCount) * 100) / total;
        }

        System.out.println("===== ATTENDANCE RECORD =====");
        System.out.println("Student: " + student.getName() + " (" + student.getStudentId() + ")");
        System.out.println("Date: " + latestDate);
        System.out.println("Status: " + latestStatus);
        System.out.println();
        System.out.println("Total Present: " + presentCount);
        System.out.println("Total Absent: " + absentCount);
        System.out.println("Total Late: " + lateCount);
        System.out.println("Attendance Rate: " + rate + "%");
        if (absentCount >= 3) {
            System.out.println("Warning: 3 or more absences!");
        }
        System.out.println("=============================");
    }

    public void displayAllSummaries() {
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        System.out.println("===== CLASS ATTENDANCE SUMMARIES =====");
        for (Student student : students) {
            displayStudentSummary(student);
            System.out.println();
        }
    }
}
