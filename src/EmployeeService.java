import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class   EmployeeService {
    private Map<Integer, Employee> employeeMap = new HashMap<>();
    private Map<Integer, LeaveRequest> leaveMap = new HashMap<>();
    private int nextLeaveRequestId = 1;

    // existing CRUD
    public void addEmployee(Employee emp) {
        if (employeeMap.containsKey(emp.getId())) {
            System.out.println("Employee with this ID already exists!");
            return;
        }
        employeeMap.put(emp.getId(), emp);
        System.out.println("Employee added.");
    }

    public void removeEmployee(int id) {
        if (employeeMap.remove(id) != null)
            System.out.println("Employee removed.");
        else
            System.out.println("Employee not found.");
    }

    public void viewAllEmployees() {
        if (employeeMap.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        employeeMap.values().forEach(Employee::displayDetails);
    }

    public Employee getEmployee(int id) { return employeeMap.get(id); }

    public void updateEmployee(int id, String newName, String newDept, Double newSalary) {
        Employee emp = employeeMap.get(id);
        if (emp != null) {
            if (newName != null) emp.setName(newName);
            if (newDept != null) emp.setDepartment(newDept);
            if (newSalary != null) emp.setSalary(newSalary);
            System.out.println("Employee updated.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    // ================= Leave Management =================
    public void applyLeave(int empId, LocalDate from, LocalDate to, String reason) {
        Employee emp = employeeMap.get(empId);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }
        int days = (int)(to.toEpochDay() - from.toEpochDay()) + 1;
        if (days <= 0) {
            System.out.println("Invalid date range.");
            return;
        }
        LeaveRequest lr = new LeaveRequest(nextLeaveRequestId++, empId, from, to, reason);
        leaveMap.put(lr.getRequestId(), lr);
        System.out.println("Leave applied. Request ID: " + lr.getRequestId() + " (Pending approval)");
    }

    public void approveLeave(int requestId) {
        LeaveRequest lr = leaveMap.get(requestId);
        if (lr == null) {
            System.out.println("Leave request not found.");
            return;
        }
        if (lr.getStatus() != LeaveRequest.Status.PENDING) {
            System.out.println("Request already processed.");
            return;        }
        Employee emp = employeeMap.get(lr.getEmployeeId());
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }
        if (emp.getLeaveBalance() < lr.getDays()) {
            System.out.println("Not enough leave balance.");
            lr.reject();
            System.out.println("Request automatically rejected due to insufficient leaves.");
            return;
        }
        lr.approve();
        emp.deductLeaves(lr.getDays());
        System.out.println("Leave approved. " + lr.getDays() + " days deducted from employee #" + emp.getId());
    }

    public void rejectLeave(int requestId) {
        LeaveRequest lr = leaveMap.get(requestId);
        if (lr == null) {
            System.out.println("Leave request not found.");
            return;
        }
        if (lr.getStatus() != LeaveRequest.Status.PENDING) {
            System.out.println("Request already processed.");
            return;
        }
        lr.reject();
        System.out.println("Leave rejected.");
    }

    public void viewLeaves(Optional<Integer> maybeEmpId) {
        List<LeaveRequest> list = new ArrayList<>(leaveMap.values());
        if (maybeEmpId.isPresent()) {
            int empId = maybeEmpId.get();
            list = list.stream().filter(l -> l.getEmployeeId() == empId).collect(Collectors.toList());
        }
        if (list.isEmpty()) {
            System.out.println("No leave requests found.");
            return;
        }
        list.forEach(LeaveRequest::display);
    }

    // ================= Payroll =================
    public PayrollSlip generatePayslip(int empId) {
        Employee emp = employeeMap.get(empId);
        if (emp == null) {
            System.out.println("Employee not found.");
            return null;
        }
        double gross = emp.getSalary();
        double basic = gross * 0.70;
        double hra = gross * 0.20;
        double other = gross * 0.10;
        double deductions = gross * 0.10;
        PayrollSlip slip = new PayrollSlip(empId, gross, basic, hra, other, deductions);
        System.out.println(slip.toString());
        return slip;
    }

    // ================= Performance =================
    public void rateEmployee(int empId, double rating) {
        Employee emp = employeeMap.get(empId);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }
        // Simple: set rating (could be averaged over time)
        if (rating < 0 || rating > 5) {
            System.out.println("Rating must be between 0 and 5.");
            return;
        }
        emp.setPerformanceRating(rating);
        System.out.println("Employee rated " + rating + " / 5.0");
    }

    public void promoteEmployee(int empId, String newDesignation, double salaryIncreasePercent, String note) {
        Employee emp = employeeMap.get(empId);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }
        double oldSalary = emp.getSalary();
        double newSalary = oldSalary * (1 + salaryIncreasePercent / 100.0);
        emp.setDesignation(newDesignation);
        emp.setSalary(newSalary);
        String record = LocalDate.now() + ": Promoted to " + newDesignation + " (+"
                + salaryIncreasePercent + "%) Note: " + note;
        emp.addPromotionRecord(record);
        System.out.println("Employee promoted. New salary: $" + String.format("%.2f", newSalary));
    }

    public void viewPerformance(int empId) {
        Employee emp = employeeMap.get(empId);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }
        System.out.println("---- Performance for Employee #" + empId + " ----");
        System.out.println("Rating: " + String.format("%.2f", emp.getPerformanceRating()));
        if (emp.getPromotionHistory().isEmpty()) System.out.println("No promotion records.");
        else emp.getPromotionHistory().forEach(p -> System.out.println(" - " + p));
        System.out.println("--------------------------------------------");
    }

    // --- existing search/sort utilities (unchanged)
    public void searchByName(String name) {
        boolean found = false;
        for (Employee emp : employeeMap.values()) {
            if (emp.getName().equalsIgnoreCase(name)) {
                emp.displayDetails();
                found = true;
            }
        }
        if (!found) System.out.println("No employee with that name.");
    }

    public void viewByDepartment(String dept) {
        boolean found = false;
        for (Employee emp : employeeMap.values()) {
            if (emp.getDepartment().equalsIgnoreCase(dept)) {
                emp.displayDetails();
                found = true;
            }
        }
        if (!found) System.out.println("No employees in this department.");
    }

    public void sortByName() {
        List<Employee> list = new ArrayList<>(employeeMap.values());
        list.sort(Comparator.comparing(Employee::getName));
        list.forEach(Employee::displayDetails);
    }

    public void sortBySalary() {
        List<Employee> list = new ArrayList<>(employeeMap.values());
        list.sort(Comparator.comparingDouble(Employee::getSalary).reversed());
        list.forEach(Employee::displayDetails);
    }
}
