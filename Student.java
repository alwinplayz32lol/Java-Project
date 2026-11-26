public class Student {
    private String studentId;
    private String name;
    private String courseSection;

    public Student(String studentId, String name, String courseSection) {
        setStudentId(studentId);
        setName(name);
        setCourseSection(courseSection);
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        if (studentId != null && !studentId.trim().isEmpty()) {
            this.studentId = studentId.trim();
        } else {
            System.out.println("Invalid Student ID!");
            if (this.studentId == null) {
                this.studentId = "0000";
            }
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        } else {
            System.out.println("Invalid Name!");
            if (this.name == null) {
                this.name = "Unknown";
            }
        }
    }

    public String getCourseSection() {
        return courseSection;
    }

    public void setCourseSection(String courseSection) {
        if (courseSection != null && !courseSection.trim().isEmpty()) {
            this.courseSection = courseSection.trim();
        } else {
            System.out.println("Invalid Course/Section!");
            if (this.courseSection == null) {
                this.courseSection = "Unassigned";
            }
        }
    }

    public void displayInfo() {
        System.out.println("ID     : " + studentId);
        System.out.println("Name   : " + name);
        System.out.println("Section: " + courseSection);
    }
}
