import java.time.LocalDate;
import java.util.Scanner;

public class ClientPanel {
    private EmployeeService service;
    private Scanner scanner;

    public ClientPanel(EmployeeService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void showMenu() {
        System.out.print("Enter your Employee ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        Employee emp = service.getEmployee(id);

        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        int choice;
        do {
            System.out.println("\n--- 👤 Client Panel ---");
            System.out.println("1. View My Details");
            System.out.println("2. Update My Name");
            System.out.println("3. Update My Department");
            System.out.println("4. View Salary");
            System.out.println("5. Update Contact Info");
            System.out.println("6. Apply for Leave");
            System.out.println("7. View My Leave Requests");
            System.out.println("8. View Payslip");
            System.out.println("9. View Performance");
            System.out.println("0. Logout");
            System.out.print("Choice: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> emp.displayDetails();
                case 2 -> {
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    emp.setName(newName);
                    System.out.println("Name updated.");
                }
                case 3 -> {
                    System.out.print("Enter new department: ");
                    String newDept = scanner.nextLine();
                    emp.setDepartment(newDept);
                    System.out.println("Department updated.");
                }
                case 4 -> System.out.println("Salary: $" + emp.getSalary());
                case 5 -> {
                    System.out.print("New Email: ");
                    String newEmail = scanner.nextLine();
                    System.out.print("New Phone: ");
                    String newPhone = scanner.nextLine();
                    emp.setEmail(newEmail);
                    emp.setPhoneNumber(newPhone);
                    System.out.println("Contact updated.");
                }
                case 6 -> {
                    System.out.print("From (YYYY-MM-DD): ");
                    LocalDate from = LocalDate.parse(scanner.nextLine());
                    System.out.print("To (YYYY-MM-DD): ");
                    LocalDate to = LocalDate.parse(scanner.nextLine());
                    System.out.print("Reason: ");
                    String reason = scanner.nextLine();
                    service.applyLeave(id, from, to, reason);
                }
                case 7 -> service.viewLeaves(java.util.Optional.of(id));
                case 8 -> service.generatePayslip(id);
                case 9 -> service.viewPerformance(id);
                case 0 -> System.out.println("Logging out...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
}
