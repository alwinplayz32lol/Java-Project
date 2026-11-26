import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AttendanceManager manager = new AttendanceManager();
        boolean running = true;

        System.out.println("Welcome to the Attendance Monitoring System!");

        while (running) {
            System.out.println("\n===== ATTENDANCE MONITORING SYSTEM =====");
            System.out.println("1. Register Student");
            System.out.println("2. View All Students");
            System.out.println("3. Record Daily Attendance");
            System.out.println("4. Record Event Attendance");
            System.out.println("5. Display All Attendance Records");
            System.out.println("6. Search Student");
            System.out.println("7. Calculate Attendance Summaries");
            System.out.println("8. Update or Delete Attendance Record");
            System.out.println("0. Exit");
            System.out.println("========================================");

            int choice = readNumber(scanner, "Choose an option: ");
            System.out.println();

            switch (choice) {
                case 1:
                    registerStudentMenu(scanner, manager);
                    break;
                case 2:
                    viewStudentsMenu(manager);
                    break;
                case 3:
                    recordDailyMenu(scanner, manager);
                    break;
                case 4:
                    recordEventMenu(scanner, manager);
                    break;
                case 5:
                    manager.displayRecords();
                    break;
                case 6:
                    String keyword = readText(scanner, "Enter Student Name or ID to search: ");
                    manager.searchStudents(keyword);
                    break;
                case 7:
                    manager.displayAllSummaries();
                    break;
                case 8:
                    updateOrDeleteMenu(scanner, manager);
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 0 to 8.");
            }
        }
        scanner.close();
    }

    public static void registerStudentMenu(Scanner scanner, AttendanceManager manager) {
        String id = readText(scanner, "Enter Student ID (e.g., 2026-004): ");
        if (manager.findStudentById(id) != null) {
            System.out.println("Student ID already exists!");
            return;
        }
        String name = readText(scanner, "Enter Full Name: ");
        String section = readText(scanner, "Enter Course/Section: ");

        Student newStudent = new Student(id, name, section);
        manager.registerStudent(newStudent);
        System.out.println("Student registered successfully!");
    }

    public static void viewStudentsMenu(AttendanceManager manager) {
        if (manager.getAllStudents().isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        System.out.println("===== REGISTERED STUDENTS =====");
        for (Student student : manager.getAllStudents()) {
            student.displayInfo();
            System.out.println("-------------------------------");
        }
    }

    public static void recordDailyMenu(Scanner scanner, AttendanceManager manager) {
        Student student = pickStudent(scanner, manager);
        if (student == null) {
            return;
        }
        String date = readText(scanner, "Enter Date (e.g., November 14, 2026): ");
        String subject = readText(scanner, "Enter Subject: ");
        String status = readStatus(scanner);

        AttendanceRecord record = new DailyAttendance(student, date, status, subject);
        manager.addRecord(record);
        System.out.println("\nRecorded!");
        record.displayRecord();
    }

    public static void recordEventMenu(Scanner scanner, AttendanceManager manager) {
        Student student = pickStudent(scanner, manager);
        if (student == null) {
            return;
        }
        String date = readText(scanner, "Enter Date (e.g., November 14, 2026): ");
        String eventName = readText(scanner, "Enter Event Name: ");
        String status = readStatus(scanner);

        AttendanceRecord record = new EventAttendance(student, date, status, eventName);
        manager.addRecord(record);
        System.out.println("\nRecorded!");
        record.displayRecord();
    }

    public static void updateOrDeleteMenu(Scanner scanner, AttendanceManager manager) {
        if (manager.getAllRecords().isEmpty()) {
            System.out.println("No attendance records to update or delete.");
            return;
        }
        manager.displayRecords();
        System.out.println("1. Update Record Status");
        System.out.println("2. Delete Record");
        System.out.println("0. Cancel");
        int action = readNumber(scanner, "Choose an action: ");

        if (action == 1) {
            int recordNum = readNumber(scanner, "Enter Record # to update: ");
            String newStatus = readStatus(scanner);
            if (manager.updateRecordStatus(recordNum, newStatus)) {
                System.out.println("Record status updated!");
            } else {
                System.out.println("Invalid record number.");
            }
        } else if (action == 2) {
            int recordNum = readNumber(scanner, "Enter Record # to delete: ");
            if (manager.deleteRecord(recordNum)) {
                System.out.println("Record deleted!");
            } else {
                System.out.println("Invalid record number.");
            }
        }
    }

    public static Student pickStudent(Scanner scanner, AttendanceManager manager) {
        if (manager.getAllStudents().isEmpty()) {
            System.out.println("No students registered yet.");
            return null;
        }
        System.out.println("Registered Students:");
        for (Student student : manager.getAllStudents()) {
            System.out.println("  " + student.getStudentId() + " - " + student.getName());
        }
        while (true) {
            String id = readText(scanner, "Enter Student ID (or 0 to cancel): ");
            if (id.equals("0")) {
                return null;
            }
            Student found = manager.findStudentById(id);
            if (found != null) {
                return found;
            }
            System.out.println("Student not found. Try again.");
        }
    }

    public static int readNumber(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.nextLine();
        }
        int number = scanner.nextInt();
        scanner.nextLine();
        return number;
    }

    public static String readText(Scanner scanner, String prompt) {
        String input = "";
        while (input.isEmpty()) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty.");
            }
        }
        return input;
    }

    public static String readStatus(Scanner scanner) {
        while (true) {
            String status = readText(scanner, "Enter Status (Present / Absent / Late or P/A/L): ");
            if (AttendanceRecord.isValidStatus(status)) {
                return status;
            }
            System.out.println("Invalid status! Please enter Present, Absent, or Late.");
        }
    }
}
