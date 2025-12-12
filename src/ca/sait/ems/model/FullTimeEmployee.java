package ca.sait.ems.model;

public class FullTimeEmployee extends Employee {

    private double annualBonus;

    public FullTimeEmployee() {
        super();
    }

    public FullTimeEmployee(int employeeId,
                            String firstName,
                            String lastName,
                            String email,
                            String phoneNumber,
                            double baseSalary,
                            double annualBonus,
                            Department department) {
        super(employeeId, firstName, lastName, email, phoneNumber, baseSalary, department);
        this.annualBonus = annualBonus;
    }

    public double getAnnualBonus() {
        return annualBonus;
    }

    public void setAnnualBonus(double annualBonus) {
        this.annualBonus = annualBonus;
    }

    @Override
    public double calculatePay() {
        // base salary + bonus
        return getBaseSalary() + annualBonus;
    }

    @Override
    public String toString() {
        String dept = (getDepartment() == null) ? "null" : String.valueOf(getDepartment().getId());
        return "Employee{employeeId=" + getEmployeeId() +
                ", name=" + getFirstName() + " " + getLastName() +
                ", department=" + dept +
                ", type=FULL_TIME" +
                ", baseSalary=" + getBaseSalary() +
                ", annualBonus=" + annualBonus + "}";
    }
}
