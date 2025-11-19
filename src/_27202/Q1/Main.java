package _27202.Q1;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("27202 - Stock Management System - Enter All Data:");

        // Entity data with validation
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

        // Warehouse data with validation
        System.out.print("Enter warehouse name: ");
        String warehouseName = scanner.nextLine();
        System.out.print("Enter location: ");
        String location = scanner.nextLine();

        String contactNumber;
        do {
            System.out.print("Enter contact number (exactly 10 digits): ");
            contactNumber = scanner.nextLine();
            if (!contactNumber.matches("\\d{10}"))
                System.out.println("27202 - Error: Phone must be exactly 10 digits");
        } while (!contactNumber.matches("\\d{10}"));

        // Category data with validation
        System.out.print("Enter category name: ");
        String categoryName = scanner.nextLine();

        String categoryCode;
        do {
            System.out.print("Enter category code (alphanumeric, >=3 chars): ");
            categoryCode = scanner.nextLine();
            if (!categoryCode.matches("[a-zA-Z0-9]{3,}"))
                System.out.println("27202 - Error: Code must be alphanumeric and >= 3 chars");
        } while (!categoryCode.matches("[a-zA-Z0-9]{3,}"));

        // Supplier data with validation
        System.out.print("Enter supplier name: ");
        String supplierName = scanner.nextLine();

        String supplierEmail;
        do {
            System.out.print("Enter supplier email: ");
            supplierEmail = scanner.nextLine();
            if (!supplierEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
                System.out.println("27202 - Error: Invalid email format");
        } while (!supplierEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"));

        String supplierPhone;
        do {
            System.out.print("Enter supplier phone (exactly 10 digits): ");
            supplierPhone = scanner.nextLine();
            if (!supplierPhone.matches("\\d{10}"))
                System.out.println("27202 - Error: Phone must be exactly 10 digits");
        } while (!supplierPhone.matches("\\d{10}"));

        // Product data with validation
        System.out.print("Enter product name: ");
        String productName = scanner.nextLine();

        double unitPrice = 0;
        do {
            System.out.print("Enter unit price (must be > 0): ");
            try {
                unitPrice = scanner.nextDouble();
                if (unitPrice <= 0)
                    System.out.println("27202 - Error: Unit price must be > 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                unitPrice = 0;
            }
        } while (unitPrice <= 0);

        int stockLimit = -1;
        do {
            System.out.print("Enter stock limit (must be >= 0): ");
            try {
                stockLimit = scanner.nextInt();
                if (stockLimit < 0)
                    System.out.println("27202 - Error: Stock limit must be >= 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                stockLimit = -1;
            }
        } while (stockLimit < 0);

        // StockItem data with validation
        int quantityAvailable = -1;
        do {
            System.out.print("Enter quantity available (must be >= 0): ");
            try {
                quantityAvailable = scanner.nextInt();
                if (quantityAvailable < 0)
                    System.out.println("27202 - Error: Quantity must be >= 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                quantityAvailable = -1;
            }
        } while (quantityAvailable < 0);

        int reorderLevel = -1;
        do {
            System.out.print("Enter reorder level (must be >= 0): ");
            try {
                reorderLevel = scanner.nextInt();
                if (reorderLevel < 0)
                    System.out.println("27202 - Error: Reorder level must be >= 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                reorderLevel = -1;
            }
        } while (reorderLevel < 0);
        scanner.nextLine();

        // Purchase data with validation
        LocalDate purchaseDate;
        do {
            System.out.print("Enter purchase date (YYYY-MM-DD): ");
            try {
                purchaseDate = LocalDate.parse(scanner.next());
                break;
            } catch (Exception e) {
                System.out.println("27202 - Error: Invalid date format. Use YYYY-MM-DD with zero-padded months/days");
                purchaseDate = null;
            }
        } while (purchaseDate == null);

        int purchasedQuantity = 0;
        do {
            System.out.print("Enter purchased quantity (must be > 0): ");
            try {
                purchasedQuantity = scanner.nextInt();
                if (purchasedQuantity <= 0)
                    System.out.println("27202 - Error: Purchased quantity must be > 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                purchasedQuantity = 0;
            }
        } while (purchasedQuantity <= 0);
        scanner.nextLine();

        System.out.print("Enter purchase supplier name: ");
        String supplierNamePurchase = scanner.nextLine();

        // Sale data with validation
        LocalDate saleDate;
        do {
            System.out.print("Enter sale date (YYYY-MM-DD): ");
            try {
                saleDate = LocalDate.parse(scanner.next());
                break;
            } catch (Exception e) {
                System.out.println("27202 - Error: Invalid date format. Use YYYY-MM-DD with zero-padded months/days");
                saleDate = null;
            }
        } while (saleDate == null);

        int soldQuantity = 0;
        do {
            System.out.print("Enter sold quantity (must be > 0): ");
            try {
                soldQuantity = scanner.nextInt();
                if (soldQuantity <= 0)
                    System.out.println("27202 - Error: Sold quantity must be > 0");
            } catch (Exception e) {
                System.out.println("27202 - Error: Please enter a valid number");
                scanner.nextLine();
                soldQuantity = 0;
            }
        } while (soldQuantity <= 0);
        scanner.nextLine();

        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();

        // Auto-calculate inventory totals
        int totalItems = quantityAvailable;
        double stockValue = quantityAvailable * unitPrice;
        System.out.println("27202 - Auto-calculated: Total Items = " + totalItems);
        System.out.println("27202 - Auto-calculated: Stock Value = $" + stockValue);

        // StockReport data
        LocalDate reportDate;
        do {
            System.out.print("Enter report date (YYYY-MM-DD): ");
            try {
                reportDate = LocalDate.parse(scanner.next());
                break;
            } catch (Exception e) {
                System.out.println("27202 - Error: Invalid date format. Use YYYY-MM-DD with zero-padded months/days");
                reportDate = null;
            }
        } while (reportDate == null);
        scanner.nextLine();
        System.out.print("Enter remarks: ");
        String remarks = scanner.nextLine();

        StockReport report = new StockReport(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone, productName, unitPrice,
                stockLimit, quantityAvailable, reorderLevel, purchaseDate, purchasedQuantity, supplierNamePurchase,
                saleDate, soldQuantity, customerName, totalItems, stockValue, reportDate, remarks);

        // Display ALL inserted data
        System.out.println("\n27202 - ALL INSERTED DATA:");
        System.out.println("27202 - Entity: ID=" + id + ", Created=" + createdDate + ", Updated=" + updatedDate);
        System.out.println(
                "27202 - Warehouse: " + warehouseName + ", Location=" + location + ", Contact=" + contactNumber);
        System.out.println("27202 - Category: " + categoryName + ", Code=" + categoryCode);
        System.out
                .println("27202 - Supplier: " + supplierName + ", Email=" + supplierEmail + ", Phone=" + supplierPhone);
        System.out.println("27202 - Product: " + productName + ", Price=$" + unitPrice + ", Limit=" + stockLimit);
        System.out.println("27202 - Stock: Available=" + quantityAvailable + ", Reorder=" + reorderLevel);
        System.out.println("27202 - Purchase: Date=" + purchaseDate + ", Qty=" + purchasedQuantity + ", Supplier="
                + supplierNamePurchase);
        System.out.println("27202 - Sale: Date=" + saleDate + ", Qty=" + soldQuantity + ", Customer=" + customerName);
        System.out.println("27202 - Inventory: Items=" + totalItems + ", Value=$" + stockValue);
        System.out.println("27202 - Report: Date=" + reportDate + ", Remarks=" + remarks);

        System.out.println();
        report.generateReport();
        
        scanner.close();
    }
}