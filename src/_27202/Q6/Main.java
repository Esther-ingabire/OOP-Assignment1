package _27202.Q6;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("27202 - Payroll Management System - Enter All Data:");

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
        scanner.nextLine(); // Consume leftover newline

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

        // Organization data
        System.out.print("Enter organization name: ");
        String orgName = scanner.nextLine();

        String orgCode;
        do {
            System.out.print("Enter org code (>= 3 chars): ");
            orgCode = scanner.nextLine();
            if (orgCode.length() < 3) System.out.println("27202 - Error: Org code must be >= 3 chars");
        } while (orgCode.length() < 3);

        String rssbNumber;
        do {
            System.out.print("Enter RSSB number (exactly 8 digits): ");
            rssbNumber = scanner.nextLine();
            if (!rssbNumber.matches("\\d{8}"))
                System.out.println("27202 - Error: RSSB number must be exactly 8 digits");
        } while (!rssbNumber.matches("\\d{8}"));

        String contactEmail;
        do {
            System.out.print("Enter contact email: ");
            contactEmail = scanner.nextLine();
            if (!contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
                System.out.println("27202 - Error: Invalid email format");
        } while (!contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"));

        // Department data
        String deptName;
        do {
            System.out.print("Enter department name (cannot be empty): ");
            deptName = scanner.nextLine();
            if (deptName == null || deptName.trim().isEmpty())
                System.out.println("27202 - Error: Department name cannot be empty");
        } while (deptName == null || deptName.trim().isEmpty());

        String deptCode;
        do {
            System.out.print("Enter dept code (>= 3 chars): ");
            deptCode = scanner.nextLine();
            if (deptCode.length() < 3) System.out.println("27202 - Error: Dept code must be >= 3 chars");
        } while (deptCode.length() < 3);

        String managerName;
        do {
            System.out.print("Enter manager name (cannot be empty): ");
            managerName = scanner.nextLine();
            if (managerName == null || managerName.trim().isEmpty())
                System.out.println("27202 - Error: Manager name cannot be empty");
        } while (managerName == null || managerName.trim().isEmpty());

        // Employee data
        int employeeID = 0;
        do {
            System.out.print("Enter employee ID (must be >= 1000): ");
            try {
                employeeID = scanner.nextInt();
                if (employeeID < 1000) System.out.println("27202 - Error: Employee ID must be >= 1000");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                employeeID = 0;
            }
        } while (employeeID < 1000);
        scanner.nextLine();

        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine();
        System.out.print("Enter position: ");
        String position = scanner.nextLine();

        double baseSalary = 0;
        do {
            System.out.print("Enter base salary (must be > 0): ");
            try {
                baseSalary = scanner.nextDouble();
                if (baseSalary <= 0) System.out.println("27202 - Error: Base salary must be > 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                baseSalary = 0;
            }
        } while (baseSalary <= 0);

        boolean rssbRegistered = false;
        do {
            System.out.print("Enter RSSB registered (true/false): ");
            try {
                rssbRegistered = scanner.nextBoolean();
                break;
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter true or false");
                scanner.nextLine();
            }
        } while (true);
        scanner.nextLine();

        // PayrollPeriod data
        int month = 0;
        do {
            System.out.print("Enter month (1-12): ");
            try {
                month = scanner.nextInt();
                if (month < 1 || month > 12) System.out.println("27202 - Error: Month must be 1-12");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                month = 0;
            }
        } while (month < 1 || month > 12);

        int year = 0;
        do {
            System.out.print("Enter year (must be >= 2000): ");
            try {
                year = scanner.nextInt();
                if (year < 2000) System.out.println("27202 - Error: Year must be >= 2000");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                year = 0;
            }
        } while (year < 2000);
        scanner.nextLine();

        LocalDate startDate = null;
        do {
            System.out.print("Enter start date (YYYY-MM-DD): ");
            try {
                String startDateStr = scanner.nextLine();
                startDate = LocalDate.parse(startDateStr);
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                startDate = null;
            }
        } while (startDate == null);

        LocalDate endDate = null;
        do {
            System.out.print("Enter end date (YYYY-MM-DD): ");
            try {
                String endDateStr = scanner.nextLine();
                endDate = LocalDate.parse(endDateStr);
                if (endDate.isBefore(startDate)) {
                    System.out.println("27202 - Error: End date cannot be before start date");
                    endDate = null;
                }
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                endDate = null;
            }
        } while (endDate == null);

        // SalaryStructure data
        double basicPay = -1;
        do {
            System.out.print("Enter basic pay (must be >= 0): ");
            try {
                basicPay = scanner.nextDouble();
                if (basicPay < 0) System.out.println("27202 - Error: Basic pay must be >= 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                basicPay = -1;
            }
        } while (basicPay < 0);

        double transportAllowance = -1;
        do {
            System.out.print("Enter transport allowance (must be >= 0): ");
            try {
                transportAllowance = scanner.nextDouble();
                if (transportAllowance < 0) System.out.println("27202 - Error: Transport allowance must be >= 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                transportAllowance = -1;
            }
        } while (transportAllowance < 0);

        double housingAllowance = -1;
        do {
            System.out.print("Enter housing allowance (must be >= 0): ");
            try {
                housingAllowance = scanner.nextDouble();
                if (housingAllowance < 0) System.out.println("27202 - Error: Housing allowance must be >= 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                housingAllowance = -1;
            }
        } while (housingAllowance < 0);

        // Auto-calculate RSSB contribution (5% of basic pay)
        double rssbContribution = basicPay * 0.05;
        System.out.println("27202 - Auto-calculated: RSSB Contribution (5%) = RWF " + String.format("%.2f", rssbContribution));

        double payeTax = -1;
        do {
            System.out.print("Enter PAYE tax (must be >= 0): ");
            try {
                payeTax = scanner.nextDouble();
                if (payeTax < 0) System.out.println("27202 - Error: PAYE tax must be >= 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                payeTax = -1;
            }
        } while (payeTax < 0);

        double loanDeduction = -1;
        do {
            System.out.print("Enter loan deduction (must be >= 0): ");
            try {
                loanDeduction = scanner.nextDouble();
                if (loanDeduction < 0) System.out.println("27202 - Error: Loan deduction must be >= 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                loanDeduction = -1;
            }
        } while (loanDeduction < 0);

        // Allowance data
        double overtimeHours = -1;
        do {
            System.out.print("Enter overtime hours (must be >= 0): ");
            try {
                overtimeHours = scanner.nextDouble();
                if (overtimeHours < 0) System.out.println("27202 - Error: Overtime hours must be >= 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                overtimeHours = -1;
            }
        } while (overtimeHours < 0);

        double overtimeRate = -1;
        do {
            System.out.print("Enter overtime rate (must be >= 0): ");
            try {
                overtimeRate = scanner.nextDouble();
                if (overtimeRate < 0) System.out.println("27202 - Error: Overtime rate must be >= 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                overtimeRate = -1;
            }
        } while (overtimeRate < 0);

        double bonus = -1;
        do {
            System.out.print("Enter bonus (must be >= 0): ");
            try {
                bonus = scanner.nextDouble();
                if (bonus < 0) System.out.println("27202 - Error: Bonus must be >= 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                bonus = -1;
            }
        } while (bonus < 0);
        scanner.nextLine();

        // Auto-calculate payroll values
        double overtimePay = overtimeHours * overtimeRate;
        double grossSalary = basicPay + transportAllowance + housingAllowance + overtimePay + bonus;
        double totalDeductions = rssbContribution + payeTax + loanDeduction;
        double netSalary = grossSalary - totalDeductions;

        System.out.println("27202 - Auto-calculated: Gross Salary = RWF " + String.format("%.2f", grossSalary));
        System.out.println("27202 - Auto-calculated: Total Deductions = RWF " + String.format("%.2f", totalDeductions));
        System.out.println("27202 - Auto-calculated: Net Salary = RWF " + String.format("%.2f", netSalary));

        // Payslip data
        System.out.print("Enter payslip number: ");
        String payslipNumber = scanner.nextLine();
        LocalDate issueDate = null;
        do {
            System.out.print("Enter issue date (YYYY-MM-DD): ");
            try {
                String issueDateStr = scanner.nextLine();
                issueDate = LocalDate.parse(issueDateStr);
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                issueDate = null;
            }
        } while (issueDate == null);

        Payslip payslip = new Payslip(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus,
                grossSalary, totalDeductions, netSalary, payslipNumber, issueDate);

        // Display ALL inserted data
        System.out.println("\n27202 - ALL INSERTED DATA:");
        System.out.println("27202 - Entity: ID=" + id + ", Created=" + createdDate + ", Updated=" + updatedDate);
        System.out.println("27202 - Organization: " + orgName + ", Code=" + orgCode + ", RSSB=" + rssbNumber + ", Email=" + contactEmail);
        System.out.println("27202 - Department: " + deptName + ", Code=" + deptCode + ", Manager=" + managerName);
        System.out.println("27202 - Employee: ID=" + employeeID + ", Name=" + fullName + ", Position=" + position + ", Salary=" + baseSalary + ", RSSB=" + rssbRegistered);
        System.out.println("27202 - Period: Month=" + month + ", Year=" + year + ", Start=" + startDate + ", End=" + endDate);
        System.out.println("27202 - Salary: Basic=" + basicPay + ", Transport=" + transportAllowance + ", Housing=" + housingAllowance);
        System.out.println("27202 - Deductions: RSSB=" + rssbContribution + ", PAYE=" + payeTax + ", Loan=" + loanDeduction);
        System.out.println("27202 - Allowance: OT Hours=" + overtimeHours + ", OT Rate=" + overtimeRate + ", Bonus=" + bonus);
        System.out.println("27202 - Payroll: Gross=" + grossSalary + ", Deductions=" + totalDeductions + ", Net=" + netSalary);
        System.out.println("27202 - Payslip: Number=" + payslipNumber + ", Issue=" + issueDate);

        System.out.println();
        payslip.generatePayslip();
        
        scanner.close();
    }
}