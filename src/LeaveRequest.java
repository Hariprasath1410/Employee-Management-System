import java.time.LocalDate;

public class LeaveRequest {
    public enum Status { PENDING, APPROVED, REJECTED }

    private final int requestId;
    private final int employeeId;
    private final LocalDate from;
    private final LocalDate to;
    private final String reason;
    private Status status;
    private final int days;

    public LeaveRequest(int requestId, int employeeId, LocalDate from, LocalDate to, String reason) {
        this.requestId = requestId;
        this.employeeId = employeeId;
        this.from = from;
        this.to = to;
        this.reason = reason;
        this.status = Status.PENDING;
        this.days = (int) (to.toEpochDay() - from.toEpochDay()) + 1;
    }

    public int getRequestId() { return requestId; }
    public int getEmployeeId() { return employeeId; }
    public Status getStatus() { return status; }
    public int getDays() { return days; }

    public void approve() { this.status = Status.APPROVED; }
    public void reject() { this.status = Status.REJECTED; }

    public void display() {
        System.out.println("---- Leave Request #" + requestId + " ----");
        System.out.println("Employee ID : " + employeeId);
        System.out.println("From        : " + from + " To: " + to + " (" + days + " days)");
        System.out.println("Reason      : " + reason);
        System.out.println("Status      : " + status);
        System.out.println("------------------------------");
    }
}
