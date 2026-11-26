public class DailyAttendance extends AttendanceRecord {
    private String subject;

    public DailyAttendance(Student student, String date, String status, String subject) {
        super(student, date, status);
        setSubject(subject);
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        if (subject != null && !subject.trim().isEmpty()) {
            this.subject = subject.trim();
        } else {
            this.subject = "General Class";
        }
    }

    @Override
    public void displayRecord() {
        System.out.println("===== DAILY ATTENDANCE =====");
        showBasicInfo();
        System.out.println("Subject: " + subject);
        System.out.println("============================");
    }
}
