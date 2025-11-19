package _27202.Q4;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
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

        // Organization data
        System.out.print("Enter organization name: ");
        String orgName = scanner.nextLine();
        System.out.print("Enter address: ");
        String address = scanner.nextLine();

        String contactEmail;
        do {
            System.out.print("Enter contact email: ");
            contactEmail = scanner.nextLine();
            if (!contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
                System.out.println("27202 - Error: Invalid email format");
        } while (!contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"));

        // Department data
        System.out.print("Enter department name: ");
        String deptName = scanner.nextLine();

        String deptCode;
        do {
            System.out.print("Enter department code (alphanumeric, >= 3 chars): ");
            deptCode = scanner.nextLine();
            if (!deptCode.matches("[a-zA-Z0-9]{3,}"))
                System.out.println("27202 - Error: Code must be alphanumeric and >= 3 chars");
        } while (!deptCode.matches("[a-zA-Z0-9]{3,}"));

        // Supplier data
        System.out.print("Enter supplier name: ");
        String supplierName = scanner.nextLine();

        String supplierTIN;
        do {
            System.out.print("Enter supplier TIN (exactly 9 digits): ");
            supplierTIN = scanner.nextLine();
            if (!supplierTIN.matches("\\d{9}"))
                System.out.println("27202 - Error: TIN must be exactly 9 digits");
        } while (!supplierTIN.matches("\\d{9}"));

        String contact;
        do {
            System.out.print("Enter contact (exactly 10 digits): ");
            contact = scanner.nextLine();
            if (!contact.matches("\\d{10}"))
                System.out.println("27202 - Error: Contact must be exactly 10 digits");
        } while (!contact.matches("\\d{10}"));

        // Product data
        System.out.print("Enter product name: ");
        String productName = scanner.nextLine();

        double unitPrice = 0;
        do {
            System.out.print("Enter unit price (must be > 0): ");
            try {
                unitPrice = scanner.nextDouble();
                if (unitPrice <= 0) System.out.println("27202 - Error: Unit price must be > 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                unitPrice = 0;
            }
        } while (unitPrice <= 0);

        int quantity = -1;
        do {
            System.out.print("Enter quantity (must be >= 0): ");
            try {
                quantity = scanner.nextInt();
                if (quantity < 0) System.out.println("27202 - Error: Quantity must be >= 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                quantity = -1;
            }
        } while (quantity < 0);
        scanner.nextLine();

        // PurchaseOrder data
        System.out.print("Enter PO number: ");
        String poNumber = scanner.nextLine();

        LocalDate orderDate = null;
        do {
            System.out.print("Enter order date (YYYY-MM-DD): ");
            try {
                String orderDateStr = scanner.nextLine();
                orderDate = LocalDate.parse(orderDateStr);
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                orderDate = null;
            }
        } while (orderDate == null);

        double totalAmount = 0;
        do {
            System.out.print("Enter total amount (must be > 0): ");
            try {
                totalAmount = scanner.nextDouble();
                if (totalAmount <= 0) System.out.println("27202 - Error: Total amount must be > 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                totalAmount = 0;
            }
        } while (totalAmount <= 0);
        scanner.nextLine();

        // Delivery data
        LocalDate deliveryDate = null;
        do {
            System.out.print("Enter delivery date (YYYY-MM-DD): ");
            try {
                String deliveryDateStr = scanner.nextLine();
                deliveryDate = LocalDate.parse(deliveryDateStr);
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter date in YYYY-MM-DD format");
                deliveryDate = null;
            }
        } while (deliveryDate == null);
        System.out.print("Enter delivered by: ");
        String deliveredBy = scanner.nextLine();

        // Inspection data
        System.out.print("Enter inspector name: ");
        String inspectorName = scanner.nextLine();

        String status;
        do {
            System.out.print("Enter status (Passed/Failed): ");
            status = scanner.nextLine();
            if (!status.equals("Passed") && !status.equals("Failed"))
                System.out.println("27202 - Error: Status must be Passed or Failed");
        } while (!status.equals("Passed") && !status.equals("Failed"));

        System.out.print("Enter remarks: ");
        String remarks = scanner.nextLine();

        // Invoice data
        System.out.print("Enter invoice number: ");
        String invoiceNo = scanner.nextLine();

        double invoiceAmount = 0;
        do {
            System.out.print("Enter invoice amount (must be > 0): ");
            try {
                invoiceAmount = scanner.nextDouble();
                if (invoiceAmount <= 0) System.out.println("27202 - Error: Invoice amount must be > 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                invoiceAmount = 0;
            }
        } while (invoiceAmount <= 0);
        scanner.nextLine();

        // ProcurementReport data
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
        System.out.print("Enter summary: ");
        String summary = scanner.nextLine();

        ProcurementReport report = new ProcurementReport(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount, deliveryDate, deliveredBy, inspectorName, status, remarks,
                invoiceNo, invoiceAmount, reportDate, summary);

        // Display ALL inserted data
        System.out.println("\n27202 - ALL INSERTED DATA:");
        System.out.println("27202 - Entity: ID=" + id + ", Created=" + createdDate + ", Updated=" + updatedDate);
        System.out.println("27202 - Organization: " + orgName + ", Address=" + address + ", Email=" + contactEmail);
        System.out.println("27202 - Department: " + deptName + ", Code=" + deptCode);
        System.out.println("27202 - Supplier: " + supplierName + ", TIN=" + supplierTIN + ", Contact=" + contact);
        System.out.println("27202 - Product: " + productName + ", Price=$" + unitPrice + ", Qty=" + quantity);
        System.out.println("27202 - PO: Number=" + poNumber + ", Date=" + orderDate + ", Amount=$" + totalAmount);
        System.out.println("27202 - Delivery: Date=" + deliveryDate + ", By=" + deliveredBy);
        System.out.println("27202 - Inspection: Inspector=" + inspectorName + ", Status=" + status + ", Remarks=" + remarks);
        System.out.println("27202 - Invoice: Number=" + invoiceNo + ", Amount=$" + invoiceAmount);
        System.out.println("27202 - Report: Date=" + reportDate + ", Summary=" + summary);

        double calculatedTotal = report.calculateTotal();
        System.out.println("\n27202 - PROCUREMENT REPORT");
        System.out.println("27202 - Report Date: " + reportDate);
        System.out.println("27202 - Summary: " + summary);
        System.out.println("27202 - Calculated Total: $" + String.format("%.2f", calculatedTotal));

        scanner.close();
    }
}