package ca.sait.ems.app;

import ca.sait.ems.exception.EmployeeNotFoundException;
import ca.sait.ems.exception.InvalidInputException;
import ca.sait.ems.model.Department;
import ca.sait.ems.model.Employee;
import ca.sait.ems.model.FullTimeEmployee;
import ca.sait.ems.model.PartTimeEmployee;
import ca.sait.ems.repository.EmployeeRepository;
import ca.sait.ems.repository.EmployeeRepositoryImpl;

import java.util.List;
import java.util.Scanner;

public class EmployeeManagementApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final EmployeeRepository repository = new EmployeeRepositoryImpl();

    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("   EMPLOYEE MANAGEMENT SYSTEM (CLI)   ");
        System.out.println("======================================");

        boolean running = true;

        while (running) {
            try {
                printMenu();
                int choice = readInt("Enter your choice: ");

                switch (choice) {
                    case 1:
                        addEmployeeMenu();
                        break;
                    case 2:
                        getEmployeeByIdMenu();
                        break;
                    case 3:
                        listAllEmployeesMenu();
                        break;
                    case 4:
                        updateEmployeeMenu();
                        break;
                    case 5:
                        deleteEmployeeMenu();
                        break;
                    case 0:
                        System.out.println("Exiting application. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid menu option. Please try again.");
                }
            } catch (InvalidInputException e) {
                System.out.println("Invalid input: " + e.getMessage());
                // scanner buffer clear
                scanner.nextLine();
            } catch (RuntimeException e) {
                System.out.println("Unexpected error: " + e.getMessage());
                e.printStackTrace();
            }
            System.out.println(); // blank line between loops
        }

        scanner.close();
    }

    // ---------------- MENU DISPLAY ----------------

    private static void printMenu() {
        System.out.println("\n------------ MAIN MENU ------------");
        System.out.println("1 - Add Employee");
        System.out.println("2 - Get Employee by ID");
        System.out.println("3 - List All Employees");
        System.out.println("4 - Update Employee");
        System.out.println("5 - Delete Employee");
        System.out.println("0 - Exit");
        System.out.println("-----------------------------------");
    }

    // ---------------- MENU HANDLERS ----------------

    private static void addEmployeeMenu() throws InvalidInputException {
        System.out.println("\n--- ADD EMPLOYEE ---");
        System.out.println("1 - Full-Time Employee");
        System.out.println("2 - Part-Time Employee");
        int typeChoice = readInt("Choose employee type: ");

        Employee employee;

        // Common fields
        int employeeId = readInt("Employee ID (e.g. 1001): ");
        String firstName = readString("First name: ");
        String lastName = readString("Last name: ");
        String email = readString("Email: ");
        String phone = readString("Phone number: ");

        int departmentId = readInt("Department ID (1=HR, 2=IT, 3=Finance): ");
        Department department = new Department();
        department.setId(departmentId);

        if (typeChoice == 1) {
            // Full time
            double baseSalary = readDouble("Base salary: ");
            double bonus = readDouble("Annual bonus: ");

            FullTimeEmployee ft = new FullTimeEmployee();
            ft.setEmployeeId(employeeId);
            ft.setFirstName(firstName);
            ft.setLastName(lastName);
            ft.setEmail(email);
            ft.setPhoneNumber(phone);
            ft.setBaseSalary(baseSalary);
            ft.setAnnualBonus(bonus);
            ft.setDepartment(department);

            employee = ft;
        } else if (typeChoice == 2) {
            // Part time
            double hourlyRate = readDouble("Hourly rate: ");
            int hoursPerWeek = readInt("Hours per week: ");

            PartTimeEmployee pt = new PartTimeEmployee();
            pt.setEmployeeId(employeeId);
            pt.setFirstName(firstName);
            pt.setLastName(lastName);
            pt.setEmail(email);
            pt.setPhoneNumber(phone);

            // approximate yearly salary for reporting
            double estimatedSalary = hourlyRate * hoursPerWeek * 52;
            pt.setBaseSalary(estimatedSalary);
            pt.setHourlyRate(hourlyRate);
            pt.setHoursPerWeek(hoursPerWeek);
            pt.setDepartment(department);

            employee = pt;
        } else {
            throw new InvalidInputException("You must choose 1 (Full-Time) or 2 (Part-Time).");
        }

        repository.addEmployee(employee);
        System.out.println("Employee added successfully!");
    }

    private static void getEmployeeByIdMenu() throws InvalidInputException {
        System.out.println("\n--- GET EMPLOYEE BY ID ---");
        int id = readInt("Enter employee ID: ");

        try {
            Employee employee = repository.getEmployeeById(id);
            System.out.println("Employee found:");
            System.out.println(employee);
        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void listAllEmployeesMenu() {
        System.out.println("\n--- LIST ALL EMPLOYEES ---");
        List<Employee> employees = repository.getAllEmployees();

        if (employees.isEmpty()) {
            System.out.println("No employees in the system.");
        } else {
            for (Employee e : employees) {
                System.out.println(e);
            }
        }
    }

    private static void updateEmployeeMenu() throws InvalidInputException {
        System.out.println("\n--- UPDATE EMPLOYEE ---");
        int id = readInt("Enter existing employee ID to update: ");

        try {
            Employee employee = repository.getEmployeeById(id);
            System.out.println("Current data: " + employee);

            String newEmail = readString("New email (leave blank to keep current): ");
            if (!newEmail.trim().isEmpty()) {
                employee.setEmail(newEmail);
            }

            String newPhone = readString("New phone (leave blank to keep current): ");
            if (!newPhone.trim().isEmpty()) {
                employee.setPhoneNumber(newPhone);
            }

            double newSalary = readDouble("New base salary (enter 0 to keep current): ");
            if (newSalary > 0) {
                employee.setBaseSalary(newSalary);
            }

            int newDeptId = readInt("New department ID (0 to keep current): ");
            if (newDeptId > 0) {
                Department dept = new Department();
                dept.setId(newDeptId);
                employee.setDepartment(dept);
            }

            repository.updateEmployee(employee);
            System.out.println("Employee updated successfully.");

        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void deleteEmployeeMenu() throws InvalidInputException {
        System.out.println("\n--- DELETE EMPLOYEE ---");
        int id = readInt("Enter employee ID to delete: ");

        try {
            repository.deleteEmployee(id);
            System.out.println("Employee deleted successfully.");
        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // ---------------- INPUT HELPERS + VALIDATION ----------------

    private static int readInt(String prompt) throws InvalidInputException {
        System.out.print(prompt);
        if (!scanner.hasNextInt()) {
            throw new InvalidInputException("Expected a whole number.");
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume end of line
        return value;
    }

    private static double readDouble(String prompt) throws InvalidInputException {
        System.out.print(prompt);
        if (!scanner.hasNextDouble()) {
            throw new InvalidInputException("Expected a decimal number.");
        }
        double value = scanner.nextDouble();
        scanner.nextLine(); // consume end of line
        if (value < 0) {
            throw new InvalidInputException("Value cannot be negative.");
        }
        return value;
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}
