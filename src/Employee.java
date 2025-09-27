import java.util.ArrayList;
import java.util.List;

public class Employee {
    private final int id;
    private String name;
    private String department;
    private double salary;

    private String email;
    private String phoneNumber;
    private String designation;
    private String dateOfJoining; // keep string for compatibility
    private String address;
    private String gender;
    private int age;


    private int leaveBalance = 18; // default annual leaves
    private double performanceRating = 0.0; // average rating 0..5
    private List<String> promotionHistory = new ArrayList<>();

    public Employee(int id, String name, String department, double salary,
                    String email, String phoneNumber, String designation,
                    String dateOfJoining, String address, String gender, int age) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.designation = designation;
        this.dateOfJoining = dateOfJoining;
        this.address = address;
        this.gender = gender;
        this.age = age;
    }


    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getDesignation() { return designation; }
    public String getDateOfJoining() { return dateOfJoining; }
    public String getAddress() { return address; }
    public String getGender() { return gender; }
    public int getAge() { return age; }


    public int getLeaveBalance() { return leaveBalance; }
    public double getPerformanceRating() { return performanceRating; }
    public List<String> getPromotionHistory() { return promotionHistory; }


    public void setName(String name) { this.name = name; }
    public void setDepartment(String department) { this.department = department; }
    public void setSalary(double salary) { this.salary = salary; }
    public void setEmail(String email) { this.email = email; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setDesignation(String designation) { this.designation = designation; }
    public void setAddress(String address) { this.address = address; }

    // New mutators
    public void deductLeaves(int days) { this.leaveBalance = Math.max(0, this.leaveBalance - days); }
    public void addLeaves(int days) { this.leaveBalance += days; }
    public void setPerformanceRating(double rating) { this.performanceRating = rating; }
    public void addPromotionRecord(String record) { this.promotionHistory.add(record); }

    public void displayDetails() {
        System.out.println("=====================================");
        System.out.println("ID                 : " + id);
        System.out.println("Name               : " + name);
        System.out.println("Department         : " + department);
        System.out.println("Designation        : " + designation);
        System.out.println("Salary             : $" + salary);
        System.out.println("Email              : " + email);
        System.out.println("Phone              : " + phoneNumber);
        System.out.println("Address            : " + address);
        System.out.println("Gender             : " + gender);
        System.out.println("Age                : " + age);
        System.out.println("Date of Joining    : " + dateOfJoining);
        System.out.println("Leave Balance      : " + leaveBalance + " days");
        System.out.println("Performance Rating : " + String.format("%.2f", performanceRating));
        if (!promotionHistory.isEmpty()) {
            System.out.println("Promotions:");
            promotionHistory.forEach(p -> System.out.println(" - " + p));
        }
        System.out.println("=====================================");
    }
}
