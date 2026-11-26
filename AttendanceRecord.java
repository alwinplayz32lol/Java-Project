public abstract class AttendanceRecord {
    private Student student;
    private String date;
    private String status;

    public AttendanceRecord(Student student, String date, String status) {
        setStudent(student);
        setDate(date);
        setStatus(status);
    }

    public static boolean isValidStatus(String status) {
        if (status == null) {
            return false;
        }
        return status.equalsIgnoreCase("Present") || status.equalsIgnoreCase("P")
                || status.equalsIgnoreCase("Absent") || status.equalsIgnoreCase("A")
                || status.equalsIgnoreCase("Late") || status.equalsIgnoreCase("L");
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        if (student != null) {
            this.student = student;
        }
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        if (date != null && !date.trim().isEmpty()) {
            this.date = date.trim();
        } else {
            System.out.println("Invalid date!");
            if (this.date == null) {
                this.date = "N/A";
            }
        }
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status.equalsIgnoreCase("Present") || status.equalsIgnoreCase("P")) {
            this.status = "PRESENT";
        } else if (status.equalsIgnoreCase("Absent") || status.equalsIgnoreCase("A")) {
            this.status = "ABSENT";
        } else if (status.equalsIgnoreCase("Late") || status.equalsIgnoreCase("L")) {
            this.status = "LATE";
        } else {
            System.out.println("Invalid status! Use Present, Absent, or Late.");
            if (this.status == null) {
                this.status = "ABSENT";
            }
        }
    }

    public void showBasicInfo() {
        System.out.println("Student: " + student.getName() + " (" + student.getStudentId() + ")");
        System.out.println("Date   : " + date);
        System.out.println("Status : " + status);
    }

    public abstract void displayRecord();
}
