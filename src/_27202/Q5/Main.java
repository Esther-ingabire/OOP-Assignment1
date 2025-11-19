package _27202.Q5;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("27202 - Attendance Tracking System - Enter All Data:");

        // Entity data
        int id = 0;
        do {
            System.out.print("Enter ID (must be > 0): ");
            try {
                id = scanner.nextInt();
                if (id <= 0) System.out.println("27202 - Error: ID must be > 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                id = 0;
            }
        } while (id <= 0);
        scanner.nextLine();

        LocalDate createdDate = null;
        do {
            System.out.print("Enter created date (YYYY-MM-DD): ");
            try {
                String createdDateStr = scanner.nextLine();
                createdDate = LocalDate.parse(createdDateStr);
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                createdDate = null;
            }
        } while (createdDate == null);

        LocalDate updatedDate = null;
        do {
            System.out.print("Enter updated date (YYYY-MM-DD): ");
            try {
                String updatedDateStr = scanner.nextLine();
                updatedDate = LocalDate.parse(updatedDateStr);
                if (updatedDate.isBefore(createdDate)) {
                    System.out.println("27202 - Error: Updated date cannot be before created date");
                    updatedDate = null;
                }
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                updatedDate = null;
            }
        } while (updatedDate == null);

        // Institution data
        System.out.print("Enter institution name: ");
        String institutionName = scanner.nextLine();

        String code;
        do {
            System.out.print("Enter institution code (>= 3 chars): ");
            code = scanner.nextLine();
            if (code.length() < 3) System.out.println("27202 - Error: Code must be >= 3 chars");
        } while (code.length() < 3);

        System.out.print("Enter address: ");
        String address = scanner.nextLine();

        // Department data
        String departmentName;
        do {
            System.out.print("Enter department name (cannot be empty): ");
            departmentName = scanner.nextLine();
            if (departmentName == null || departmentName.trim().isEmpty())
                System.out.println("27202 - Error: Department name cannot be empty");
        } while (departmentName == null || departmentName.trim().isEmpty());

        String departmentHead;
        do {
            System.out.print("Enter department head (cannot be empty): ");
            departmentHead = scanner.nextLine();
            if (departmentHead == null || departmentHead.trim().isEmpty())
                System.out.println("27202 - Error: Department head cannot be empty");
        } while (departmentHead == null || departmentHead.trim().isEmpty());

        // Course data
        System.out.print("Enter course name: ");
        String courseName = scanner.nextLine();
        System.out.print("Enter course code: ");
        String courseCode = scanner.nextLine();

        int credits = 0;
        do {
            System.out.print("Enter credits (must be > 0): ");
            try {
                credits = scanner.nextInt();
                if (credits <= 0) System.out.println("27202 - Error: Credits must be > 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                credits = 0;
            }
        } while (credits <= 0);
        scanner.nextLine();

        // Instructor data
        System.out.print("Enter instructor name: ");
        String instructorName = scanner.nextLine();

        String email;
        do {
            System.out.print("Enter email: ");
            email = scanner.nextLine();
            if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
                System.out.println("27202 - Error: Invalid email format");
        } while (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"));

        String phone;
        do {
            System.out.print("Enter phone (exactly 10 digits): ");
            phone = scanner.nextLine();
            if (!phone.matches("\\d{10}"))
                System.out.println("27202 - Error: Phone must be exactly 10 digits");
        } while (!phone.matches("\\d{10}"));

        // Student data
        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();
        System.out.print("Enter student ID: ");
        String studentID = scanner.nextLine();

        int age = 0;
        do {
            System.out.print("Enter age (must be > 0): ");
            try {
                age = scanner.nextInt();
                if (age <= 0) System.out.println("27202 - Error: Age must be > 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                age = 0;
            }
        } while (age <= 0);
        scanner.nextLine();

        // ClassSession data
        LocalDate sessionDate = null;
        do {
            System.out.print("Enter session date (YYYY-MM-DD): ");
            try {
                String sessionDateStr = scanner.nextLine();
                sessionDate = LocalDate.parse(sessionDateStr);
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                sessionDate = null;
            }
        } while (sessionDate == null);
        System.out.print("Enter topic: ");
        String topic = scanner.nextLine();

        // AttendanceRecord data
        System.out.print("Enter record student ID: ");
        String recordStudentID = scanner.nextLine();
        System.out.print("Enter session ID: ");
        String sessionID = scanner.nextLine();

        String status;
        do {
            System.out.print("Enter status (Present/Absent): ");
            status = scanner.nextLine();
            if (!status.equals("Present") && !status.equals("Absent"))
                System.out.println("27202 - Error: Status must be Present or Absent");
        } while (!status.equals("Present") && !status.equals("Absent"));

        // LeaveRequest data
        LocalDate requestDate = null;
        do {
            System.out.print("Enter request date (YYYY-MM-DD): ");
            try {
                String requestDateStr = scanner.nextLine();
                requestDate = LocalDate.parse(requestDateStr);
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                requestDate = null;
            }
        } while (requestDate == null);

        String reason;
        do {
            System.out.print("Enter reason (cannot be empty): ");
            reason = scanner.nextLine();
            if (reason == null || reason.trim().isEmpty())
                System.out.println("27202 - Error: Reason cannot be empty");
        } while (reason == null || reason.trim().isEmpty());

        boolean approved = false;
        do {
            System.out.print("Enter approved (true/false): ");
            try {
                approved = scanner.nextBoolean();
                break;
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter true or false");
                scanner.nextLine();
            }
        } while (true);
        scanner.nextLine();

        // AttendanceSummary data
        LocalDate reportDate = null;
        do {
            System.out.print("Enter report date (YYYY-MM-DD): ");
            try {
                String reportDateStr = scanner.nextLine();
                reportDate = LocalDate.parse(reportDateStr);
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                reportDate = null;
            }
        } while (reportDate == null);

        int totalPresent = -1;
        do {
            System.out.print("Enter total present (must be >= 0): ");
            try {
                totalPresent = scanner.nextInt();
                if (totalPresent < 0) System.out.println("27202 - Error: Total present must be >= 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                totalPresent = -1;
            }
        } while (totalPresent < 0);

        int totalAbsent = -1;
        do {
            System.out.print("Enter total absent (must be >= 0): ");
            try {
                totalAbsent = scanner.nextInt();
                if (totalAbsent < 0) System.out.println("27202 - Error: Total absent must be >= 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                totalAbsent = -1;
            }
        } while (totalAbsent < 0);

        AttendanceSummary summary = new AttendanceSummary(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits, instructorName, email, phone,
                studentName, studentID, age, sessionDate, topic, recordStudentID, sessionID, status,
                requestDate, reason, approved, reportDate, totalPresent, totalAbsent);

        // Display ALL inserted data
        System.out.println("\n27202 - ALL INSERTED DATA:");
        System.out.println("27202 - Entity: ID=" + id + ", Created=" + createdDate + ", Updated=" + updatedDate);
        System.out.println("27202 - Institution: " + institutionName + ", Code=" + code + ", Address=" + address);
        System.out.println("27202 - Department: " + departmentName + ", Head=" + departmentHead);
        System.out.println("27202 - Course: " + courseName + ", Code=" + courseCode + ", Credits=" + credits);
        System.out.println("27202 - Instructor: " + instructorName + ", Email=" + email + ", Phone=" + phone);
        System.out.println("27202 - Student: " + studentName + ", ID=" + studentID + ", Age=" + age);
        System.out.println("27202 - Session: Date=" + sessionDate + ", Topic=" + topic);
        System.out.println("27202 - Record: StudentID=" + recordStudentID + ", SessionID=" + sessionID + ", Status=" + status);
        System.out.println("27202 - Leave: Date=" + requestDate + ", Reason=" + reason + ", Approved=" + approved);
        System.out.println("27202 - Summary: Date=" + reportDate + ", Present=" + totalPresent + ", Absent=" + totalAbsent);

        double attendancePercentage = summary.generateSummary();
        System.out.println("\n27202 - ATTENDANCE SUMMARY");
        System.out.println("27202 - Report Date: " + reportDate);
        System.out.println("27202 - Total Present: " + totalPresent);
        System.out.println("27202 - Total Absent: " + totalAbsent);
        System.out.println("27202 - Attendance Percentage: " + String.format("%.2f", attendancePercentage) + "%");

        scanner.close();
    }
}