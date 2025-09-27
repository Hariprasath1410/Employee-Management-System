import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeService service = new EmployeeService();
        AdminPanel adminPanel = new AdminPanel(service, scanner);
        ClientPanel clientPanel = new ClientPanel(service, scanner);

        int choice;
        do {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Admin Login");
            System.out.println("2. Client Login");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();


            switch (choice) {
                case 1 -> {
                    scanner.nextLine();
                    System.out.print("Username: ");
                    String user = scanner.nextLine();
                    System.out.print("Password: ");
                    String pass = scanner.nextLine();

                    if (user.equals("admin") && pass.equals("1234")) {
                        adminPanel.showMenu();
                    } else {
                        System.out.println("Invalid admin credentials.");
                    }
                }
                case 2 -> clientPanel.showMenu();
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        scanner.close();
    }
}
