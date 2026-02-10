package com.ems.main;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

import com.ems.exception.DataFoundException;
import com.ems.exception.DataNotFoundException;
import com.ems.model.Role;
import com.ems.service.EmployeeService;
import com.ems.model.Employee;
import com.ems.util.LoginManager;

public class EMSApplication {

    private static Scanner scanner = new Scanner(System.in);
    private static EmployeeService employeeService=new EmployeeService();
    private static LoginManager loginManager = new LoginManager();

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("  EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("========================================\n");

        if (!login()) {
            System.out.println("❌ Too many failed attempts. Exiting...");
            return;
        }

        boolean running = true;
        while (running) {
            running = showMainMenu();
        }

        System.out.println("🚪 Application Closed");
    }

    // ================= LOGIN =================
    private static boolean login() {
        while (!loginManager.isMaximumAttemptsReached()) {

            System.out.print("Username: ");
            String username = scanner.nextLine();

            System.out.print("Password: ");
            String password = scanner.nextLine();

            if (loginManager.authentication(username, password)) {
                System.out.println("✅ Login Successful");
                System.out.println("Role: " + loginManager.getLogeedInRole());
                return true;
            }

            System.out.println(" Invalid Credentials");
            System.out.println("Remaining Attempts: "
                    + loginManager.getRemainingAttemps());
        }
        return false;
    }

    // ================= MENU =================
    private static boolean showMainMenu() {

        Role role = loginManager.getLogeedInRole();

        System.out.println("\n----- MENU (" + role + ") -----");

        if (role == Role.ADMIN) {
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Logout");
            System.out.println("7. Exit");
        }
        else { // EMPLOYEE
            System.out.println("2. View All Employees");
            System.out.println("6. Logout");
            System.out.println("7. Exit");
        }

        System.out.print("Enter choice: ");
        int choice = getValidNumber();

        // ================= ADMIN =================
        if (role == Role.ADMIN) {
            switch (choice) {
                case 1: addEmployee(); break;
                case 2: viewAllEmployees(); break;
                case 3: searchEmployee(); break;
                case 4: updateEmployee(); break;
                case 5: deleteEmployee(); break;
                case 6: logout(); return login();
                case 7: return false;
                default: System.out.println(" Invalid Choice");
            }
        }

        // ================= EMPLOYEE =================
        else {
            switch (choice) {
                case 2: viewAllEmployees(); break;
                case 6: logout(); return login();
                case 7: return false;
                default:
                    System.out.println("❌ Access Denied");
            }
        }

        return true;
    }



// ADDING EMPLOYEE
    private static void addEmployee() {
        System.out.println("\n===== Add Employee =====");

        try {
            // Employee ID
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            if (id <= 0) {
                System.out.println("✗ Employee ID must be positive!");
                return;
            }

            // Name
            System.out.print("Enter Name: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("✗ Name cannot be empty!");
                return;
            }

            // Department
            System.out.print("Enter Department: ");
            String department = scanner.nextLine().trim();

            // Salary
            System.out.print("Enter Salary: ");
            double salary = Double.parseDouble(scanner.nextLine());
            if (salary <= 0) {
                System.out.println("✗ Salary must be positive!");
                return;
            }

            // Email
            System.out.print("Enter Email: ");
            String email = scanner.nextLine().trim();
            if (!email.contains("@")) {
                System.out.println("✗ Email must contain '@'!");
                return;
            }

            // Create and add employee
            Employee employee = new Employee(id, name, department, salary, email);
            employeeService.addEmployee(employee);
            System.out.println("✓ Employee added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input! Please enter valid numeric values.");
        } catch (DataFoundException e) {
            System.out.println("✗ " + e.getMessage());
        }
    }

 //VIEW ALL EMPLOYEE

    private static void viewAllEmployees() {
        System.out.println("\n===== All Employees =====");

        if (employeeService.isEmpty()) {
            System.out.println("No employees found in the system.");
            return;
        }

        printTableHeader();
        Map<Integer, Employee> employees = employeeService.getAllEmployees();
        for (Employee emp : employees.values()) {
            System.out.println(emp);
        }
        printTableFooter();
    }

     // SEARCH
    private static void searchEmployee() {
        System.out.println("\n===== Search Employee =====");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.println("3. Search by Department");
        System.out.print("Enter search type: ");

        int searchType = 0;
        try {
            searchType = getValidNumber();
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input!");
            return;
        }

        switch (searchType) {
            case 1:
                searchById();
                break;
            case 2:
                searchByName();
                break;
            case 3:
                searchByDepartment();
                break;
            default:
                System.out.println("Invalid search type!");
        }
    }




    //SEARCHING BY ID


    private static void searchById() {
        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            Employee emp = employeeService.searchEmployeeById(id);
            printTableHeader();
            System.out.println(emp);
            printTableFooter();

        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input! Please enter a valid ID.");
        } catch (DataNotFoundException e) {
            System.out.println("✗ " + e.getMessage());
        }
    }

    // SEARCH EMPLOYEE BY NAME
    private static void searchByName() {
        System.out.print("Enter Name to search: ");
        String name = scanner.nextLine().trim();

        List<Employee> results = employeeService.searchEmployeeByName(name);

        if (results.isEmpty()) {
            System.out.println("No employees found with name containing: " + name);
            return;
        }

        printTableHeader();
        for (Employee emp : results) {
            System.out.println(emp);
        }
        printTableFooter();
    }

    /**
     * Search employees by department
     */
    private static void searchByDepartment() {
        System.out.print("Enter Department: ");
        String department = scanner.nextLine().trim();

        List<Employee> results = employeeService.searchEmployeeByDepartment(department);

        if (results.isEmpty()) {
            System.out.println("No employees found in department: " + department);
            return;
        }

        printTableHeader();
        for (Employee emp : results) {
            System.out.println(emp);
        }
        printTableFooter();
    }

    /**
     * Update employee information
     */
    private static void updateEmployee() {
        System.out.println("\n===== Update Employee =====");

        try {
            System.out.print("Enter Employee ID to update: ");
            int id = Integer.parseInt(scanner.nextLine());

            // Validate employee exists
            Employee existing = employeeService.searchEmployeeById(id);
            System.out.println("\nCurrent Details:");
            printTableHeader();
            System.out.println(existing);
            printTableFooter();

            // Get new details
            System.out.print("\nEnter New Name: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("✗ Name cannot be empty!");
                return;
            }

            System.out.print("Enter New Department: ");
            String department = scanner.nextLine().trim();

            System.out.print("Enter New Salary: ");
            double salary = Double.parseDouble(scanner.nextLine());
            if (salary <= 0) {
                System.out.println("✗ Salary must be positive!");
                return;
            }

            System.out.print("Enter New Email: ");
            String email = scanner.nextLine().trim();
            if (!email.contains("@")) {
                System.out.println("✗ Email must contain '@'!");
                return;
            }

            // Update employee
            employeeService.updateEmployee(id, name, department, salary, email);
            System.out.println("✓ Employee updated successfully!");

        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input! Please enter valid values.");
        } catch (DataNotFoundException e) {
            System.out.println("✗ " + e.getMessage());
        }
    }

    /**
     * Delete employee with confirmation
     */
    private static void deleteEmployee() {
        System.out.println("\n===== Delete Employee =====");

        try {
            System.out.print("Enter Employee ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine());

            // Show employee details before deletion
            Employee emp = employeeService.searchEmployeeById(id);
            printTableHeader();
            System.out.println(emp);
            printTableFooter();

            // Confirm deletion
            System.out.print("\nAre you sure you want to delete this employee? (yes/no): ");
            String confirm = scanner.nextLine().trim();

            if (confirm.equalsIgnoreCase("yes")) {
                employeeService.deleteEmployee(id);
                System.out.println("✓ Employee deleted successfully!");
            } else {
                System.out.println("Deletion cancelled.");
            }

        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input! Please enter a valid ID.");
        } catch (DataNotFoundException e) {
            System.out.println("✗ " + e.getMessage());
        }
    }

    /**
     * Logout current user
     */
    private static void logout() {
        System.out.println("\nLogging out...");
        loginManager.resetAttempts();
    }

    /**
     * Print table header for employee display
     */
    private static void printTableHeader() {
        System.out.println("+" + "-".repeat(12) + "+" + "-".repeat(22) + "+"
                + "-".repeat(17) + "+" + "-".repeat(12) + "+" + "-".repeat(27) + "+");
        System.out.println("| " + padRight("ID", 10) + " | " + padRight("Name", 20) + " | "
                + padRight("Department", 15) + " | " + padRight("Salary", 10) + " | "
                + padRight("Email", 25) + " |");
        System.out.println("+" + "-".repeat(12) + "+" + "-".repeat(22) + "+"
                + "-".repeat(17) + "+" + "-".repeat(12) + "+" + "-".repeat(27) + "+");
    }

    /**
     * Print table footer
     */
    private static void printTableFooter() {
        System.out.println("+" + "-".repeat(12) + "+" + "-".repeat(22) + "+"
                + "-".repeat(17) + "+" + "-".repeat(12) + "+" + "-".repeat(27) + "+");
    }

    /**
     * Utility method to pad string to right
     */
    private static String padRight(String s, int n) {
        return String.format("%-" + n + "s", s);
    }

    private static int getValidNumber() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("❌ Invalid input. Enter number only: ");
            }
        }
    }

}
