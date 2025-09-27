public class PayrollSlip {
    private final int empId;
    private final double gross;
    private final double basic;
    private final double hra;
    private final double otherAllowance;
    private final double deductions;
    private final double netPay;

    public PayrollSlip(int empId, double gross, double basic, double hra, double otherAllowance, double deductions) {
        this.empId = empId;
        this.gross = gross;
        this.basic = basic;
        this.hra = hra;
        this.otherAllowance = otherAllowance;
        this.deductions = deductions;
        this.netPay = gross - deductions;
    }

    @Override
    public String toString() {
        return "---- Payslip for Employee #" + empId + " ----\n" +
                "Gross Salary    : $" + String.format("%.2f", gross) + "\n" +
                "Basic           : $" + String.format("%.2f", basic) + "\n" +
                "HRA             : $" + String.format("%.2f", hra) + "\n" +
                "Other Allowances: $" + String.format("%.2f", otherAllowance) + "\n" +
                "Deductions      : $" + String.format("%.2f", deductions) + "\n" +
                "Net Pay         : $" + String.format("%.2f", netPay) + "\n" +
                "------------------------------";
    }
}
