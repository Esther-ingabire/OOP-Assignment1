package _27202.Q3;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("27202 - Tax Management System - Enter All Data:");

            // Entity data
            int id = 0;
            do {
                System.out.print("Enter ID (must be > 0): ");
                try {
                    id = scanner.nextInt();
                    if (id <= 0)
                        System.out.println("27202 - Error: ID must be > 0");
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

            // TaxAuthority data
            System.out.print("Enter authority name: ");
            String authorityName = scanner.nextLine();
            System.out.print("Enter region: ");
            String region = scanner.nextLine();

            String email;
            do {
                System.out.print("Enter email: ");
                email = scanner.nextLine();
                if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
                    System.out.println("27202 - Error: Invalid email format");
            } while (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"));

            // TaxCategory data
            System.out.print("Enter category name: ");
            String categoryName = scanner.nextLine();

            double rate = 0;
            do {
                System.out.print("Enter tax rate (must be > 0): ");
                try {
                    rate = scanner.nextDouble();
                    if (rate <= 0)
                        System.out.println("27202 - Error: Rate must be > 0");
                } catch (Exception e) {
                    System.out.println("27202 - Error: Please enter a valid number");
                    scanner.nextLine();
                    rate = 0;
                }
            } while (rate <= 0);
            scanner.nextLine();

            String code;
            do {
                System.out.print("Enter category code (>= 3 chars): ");
                code = scanner.nextLine();
                if (code.length() < 3)
                    System.out.println("27202 - Error: Code must be >= 3 characters");
            } while (code.length() < 3);

            // Taxpayer data
            String tin;
            do {
                System.out.print("Enter TIN (exactly 9 digits): ");
                tin = scanner.nextLine();
                if (!tin.matches("\\d{9}"))
                    System.out.println("27202 - Error: TIN must be exactly 9 digits");
            } while (!tin.matches("\\d{9}"));

            String taxpayerName;
            do {
                System.out.print("Enter taxpayer name (cannot be empty): ");
                taxpayerName = scanner.nextLine();
                if (taxpayerName == null || taxpayerName.trim().isEmpty())
                    System.out.println("27202 - Error: Taxpayer name cannot be empty");
            } while (taxpayerName == null || taxpayerName.trim().isEmpty());

            String address;
            do {
                System.out.print("Enter address (cannot be empty): ");
                address = scanner.nextLine();
                if (address == null || address.trim().isEmpty())
                    System.out.println("27202 - Error: Address cannot be empty");
            } while (address == null || address.trim().isEmpty());

            // Employer data
            System.out.print("Enter employer name: ");
            String employerName = scanner.nextLine();

            String employerTIN;
            do {
                System.out.print("Enter employer TIN (exactly 9 digits): ");
                employerTIN = scanner.nextLine();
                if (!employerTIN.matches("\\d{9}"))
                    System.out.println("27202 - Error: Employer TIN must be exactly 9 digits");
            } while (!employerTIN.matches("\\d{9}"));

            String contact;
            do {
                System.out.print("Enter contact (exactly 10 digits): ");
                contact = scanner.nextLine();
                if (!contact.matches("\\d{10}"))
                    System.out.println("27202 - Error: Contact must be exactly 10 digits");
            } while (!contact.matches("\\d{10}"));

            // Employee data
            System.out.print("Enter employee name: ");
            String employeeName = scanner.nextLine();

            double salary = 0;
            do {
                System.out.print("Enter salary (must be > 0): ");
                try {
                    salary = scanner.nextDouble();
                    if (salary <= 0)
                        System.out.println("27202 - Error: Salary must be > 0");
                } catch (Exception e) {
                    System.out.println("27202 - Error: Please enter a valid number");
                    scanner.nextLine();
                    salary = 0;
                }
            } while (salary <= 0);
            scanner.nextLine();

            String employeeTIN;
            do {
                System.out.print("Enter employee TIN (exactly 9 digits): ");
                employeeTIN = scanner.nextLine();
                if (!employeeTIN.matches("\\d{9}"))
                    System.out.println("27202 - Error: Employee TIN must be exactly 9 digits");
            } while (!employeeTIN.matches("\\d{9}"));

            // TaxDeclaration data
            System.out.print("Enter declaration month: ");
            String declarationMonth = scanner.nextLine();

            double totalIncome = -1;
            do {
                System.out.print("Enter total income (must be >= 0): ");
                try {
                    totalIncome = scanner.nextDouble();
                    if (totalIncome < 0)
                        System.out.println("27202 - Error: Total income must be >= 0");
                } catch (Exception e) {
                    System.out.println("27202 - Error: Please enter a valid number");
                    scanner.nextLine();
                    totalIncome = -1;
                }
            } while (totalIncome < 0);
            scanner.nextLine();

            // TaxAssessment data
            LocalDate assessmentDate = null;
            do {
                System.out.print("Enter assessment date (YYYY-MM-DD): ");
                try {
                    String assessmentDateStr = scanner.nextLine();
                    assessmentDate = LocalDate.parse(assessmentDateStr);
                } catch (Exception e) {
                    System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                    assessmentDate = null;
                }
            } while (assessmentDate == null);

            double assessedTax = -1;
            do {
                System.out.print("Enter assessed tax (must be >= 0): ");
                try {
                    assessedTax = scanner.nextDouble();
                    if (assessedTax < 0)
                        System.out.println("27202 - Error: Assessed tax must be >= 0");
                } catch (Exception e) {
                    System.out.println("27202 - Error: Please enter a valid number");
                    scanner.nextLine();
                    assessedTax = -1;
                }
            } while (assessedTax < 0);
            scanner.nextLine();

            // Payment data
            LocalDate paymentDate = null;
            do {
                System.out.print("Enter payment date (YYYY-MM-DD): ");
                try {
                    String paymentDateStr = scanner.nextLine();
                    paymentDate = LocalDate.parse(paymentDateStr);
                } catch (Exception e) {
                    System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                    paymentDate = null;
                }
            } while (paymentDate == null);

            double paymentAmount = 0;
            do {
                System.out.print("Enter payment amount (must be > 0): ");
                try {
                    paymentAmount = scanner.nextDouble();
                    if (paymentAmount <= 0)
                        System.out.println("27202 - Error: Payment amount must be > 0");
                } catch (Exception e) {
                    System.out.println("27202 - Error: Please enter a valid number");
                    scanner.nextLine();
                    paymentAmount = 0;
                }
            } while (paymentAmount <= 0);
            scanner.nextLine();

            // TaxRecord data
            System.out.print("Enter receipt number: ");
            String receiptNo = scanner.nextLine();

            double totalTax = salary * rate; // Auto-calculate
            System.out.println("27202 - Auto-calculated: Total Tax = " + totalTax);

            TaxRecord taxRecord = new TaxRecord(id, createdDate, updatedDate, authorityName, region, email,
                    categoryName, rate, code, tin, taxpayerName, address, employerName, employerTIN, contact,
                    employeeName, salary, employeeTIN, declarationMonth, totalIncome, assessmentDate, assessedTax,
                    paymentDate, paymentAmount, receiptNo, totalTax);

            // Display ALL inserted data
            System.out.println("\n27202 - ALL INSERTED DATA:");
            System.out.println("27202 - Entity: ID=" + id + ", Created=" + createdDate + ", Updated=" + updatedDate);
            System.out.println("27202 - Authority: " + authorityName + ", Region=" + region + ", Email=" + email);
            System.out.println("27202 - Category: " + categoryName + ", Rate=" + rate + ", Code=" + code);
            System.out.println("27202 - Taxpayer: " + taxpayerName + ", TIN=" + tin + ", Address=" + address);
            System.out.println("27202 - Employer: " + employerName + ", TIN=" + employerTIN + ", Contact=" + contact);
            System.out.println("27202 - Employee: " + employeeName + ", Salary=$" + salary + ", TIN=" + employeeTIN);
            System.out.println("27202 - Declaration: Month=" + declarationMonth + ", Income=$" + totalIncome);
            System.out.println("27202 - Assessment: Date=" + assessmentDate + ", Tax=$" + assessedTax);
            System.out.println("27202 - Payment: Date=" + paymentDate + ", Amount=$" + paymentAmount);
            System.out.println("27202 - Record: Receipt=" + receiptNo + ", Total=$" + totalTax);

            double computedTax = taxRecord.computeTax();
            System.out.println("\n27202 - TAX RECORD");
            System.out.println("27202 - Receipt No: " + receiptNo);
            System.out.println("27202 - Total Tax: $" + totalTax);
            System.out.println("27202 - Computed Tax: $" + String.format("%.2f", computedTax));

        } catch (TaxDataException e) {
            System.out.println("27202 - Tax Data Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}