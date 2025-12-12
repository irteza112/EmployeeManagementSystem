package ca.sait.ems.model;

public class PartTimeEmployee extends Employee {

    private double hourlyRate;
    private int hoursPerWeek;

    public PartTimeEmployee() {
        super();
    }

    public PartTimeEmployee(int employeeId,
                            String firstName,
                            String lastName,
                            String email,
                            String phoneNumber,
                            double baseSalary,
                            double hourlyRate,
                            int hoursPerWeek,
                            Department department) {
        super(employeeId, firstName, lastName, email, phoneNumber, baseSalary, department);
        this.hourlyRate = hourlyRate;
        this.hoursPerWeek = hoursPerWeek;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public int getHoursPerWeek() {
        return hoursPerWeek;
    }

    public void setHoursPerWeek(int hoursPerWeek) {
        this.hoursPerWeek = hoursPerWeek;
    }

    @Override
    public double calculatePay() {
        // simple monthly pay: hourlyRate * hoursPerWeek * 4 weeks
        return hourlyRate * hoursPerWeek * 4;
    }

    @Override
    public String toString() {
        String dept = (getDepartment() == null) ? "null" : String.valueOf(getDepartment().getId());
        return "Employee{employeeId=" + getEmployeeId() +
                ", name=" + getFirstName() + " " + getLastName() +
                ", department=" + dept +
                ", type=PART_TIME" +
                ", baseSalary=" + getBaseSalary() +
                ", hourlyRate=" + hourlyRate +
                ", hoursPerWeek=" + hoursPerWeek + "}";
    }
}
