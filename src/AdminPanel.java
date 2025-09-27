import java.util.Scanner;
import java.util.Optional;

public class AdminPanel {
    private EmployeeService service;
    private Scanner scanner;

    public AdminPanel(EmployeeService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void showMenu() {
        int choice;
        do {
            System.out.println("\n--- 👨‍💼 Admin Panel ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Remove Employee");
            System.out.println("3. View All Employees");
            System.out.println("4. Update Employee");
            System.out.println("5. Search Employee by Name");
            System.out.println("6. View Employees by Department");
            System.out.println("7. Sort by Name");
            System.out.println("8. Sort by Salary");
            System.out.println("9. View Leave Requests");
            System.out.println("10. Approve Leave");
            System.out.println("11. Reject Leave");
            System.out.println("12. Generate Payslip");
            System.out.println("13. Rate Employee");
            System.out.println("14. Promote Employee");
            System.out.println("0. Logout");
            System.out.print("Choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> removeEmployee();
                case 3 -> service.viewAllEmployees();
                case 4 -> updateEmployee();
                case 5 -> {
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    service.searchByName(name);
                }
                case 6 -> {
                    System.out.print("Enter department: ");
                    String dept = scanner.nextLine();
                    service.viewByDepartment(dept);
                }
                case 7 -> service.sortByName();
                case 8 -> service.sortBySalary();
                case 9 -> {
                    System.out.print("View for (0 = all, or enter employee id): ");
                    String t = scanner.nextLine();
                    if (t.trim().equals("0")) service.viewLeaves(Optional.empty());
                    else service.viewLeaves(Optional.of(Integer.parseInt(t.trim())));
                }
                case 10 -> {
                    System.out.print("Enter Leave Request ID to approve: ");
                    int rid = Integer.parseInt(scanner.nextLine());
                    service.approveLeave(rid);
                }
                case 11 -> {
                    System.out.print("Enter Leave Request ID to reject: ");
                    int rid = Integer.parseInt(scanner.nextLine());
                    service.rejectLeave(rid);
                }
                case 12 -> {
                    System.out.print("Enter Employee ID for payslip: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    service.generatePayslip(id);
                }
                case 13 -> {
                    System.out.print("Enter Employee ID to rate: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter rating (0-5): ");
                    double r = Double.parseDouble(scanner.nextLine());
                    service.rateEmployee(id, r);
                }
                case 14 -> {
                    System.out.print("Enter Employee ID to promote: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    System.out.print("New Designation: ");
                    String nd = scanner.nextLine();
                    System.out.print("Salary increase percent (e.g., 10): ");
                    double pct = Double.parseDouble(scanner.nextLine());
                    System.out.print("Note: ");
                    String note = scanner.nextLine();
                    service.promoteEmployee(id, nd, pct, note);
                }
                case 0 -> System.out.println("Logging out...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }


    private void addEmployee() {
        System.out.print("Enter ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Department: ");
        String dept = scanner.nextLine();
        System.out.print("Enter Designation: ");
        String designation = scanner.nextLine();
        System.out.print("Enter Salary: ");
        double salary = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine();
        System.out.print("Enter Address: ");
        String address = scanner.nextLine();
        System.out.print("Enter Gender: ");
        String gender = scanner.nextLine();
        System.out.print("Enter Age: ");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Date of Joining (YYYY-MM-DD): ");
        String doj = scanner.nextLine();

        Employee emp = new Employee(id, name, dept, salary, email, phone, designation, doj, address, gender, age);
        service.addEmployee(emp);
    }

    private void removeEmployee() {
        System.out.print("Enter ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        service.removeEmployee(id);
    }

    private void updateEmployee() {
        System.out.print("Enter ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("New Name (or press Enter to skip): ");
        String name = scanner.nextLine();
        System.out.print("New Department (or press Enter to skip): ");
        String dept = scanner.nextLine();
        System.out.print("New Salary (-1 to skip): ");
        double salary = Double.parseDouble(scanner.nextLine());

        service.updateEmployee(id,
                name.isEmpty() ? null : name,
                dept.isEmpty() ? null : dept,
                salary < 0 ? null : salary);
    }
}
