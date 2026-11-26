public class EventAttendance extends AttendanceRecord {
    private String eventName;

    public EventAttendance(Student student, String date, String status, String eventName) {
        super(student, date, status);
        setEventName(eventName);
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        if (eventName != null && !eventName.trim().isEmpty()) {
            this.eventName = eventName.trim();
        } else {
            this.eventName = "School Event";
        }
    }

    @Override
    public void displayRecord() {
        System.out.println("===== EVENT ATTENDANCE =====");
        showBasicInfo();
        System.out.println("Event  : " + eventName);
        System.out.println("============================");
    }
}
