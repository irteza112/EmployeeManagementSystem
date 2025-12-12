package ca.sait.ems.model;

public class Employee implements Payable {

    private int employeeId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private double baseSalary;
    private Department department;

    public Employee() {
        // default constructor
    }

    public Employee(int employeeId,
                    String firstName,
                    String lastName,
                    String email,
                    String phoneNumber,
                    double baseSalary,
                    Department department) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.baseSalary = baseSalary;
        this.department = department;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    @Override
    public double calculatePay() {
        // base employee monthly pay
        return baseSalary;
    }

    @Override
    public String toString() {
        String dept = (department == null) ? "null" : String.valueOf(department.getId());
        return "Employee{employeeId=" + employeeId +
                ", name=" + firstName + " " + lastName +
                ", department=" + dept +
                ", type=EMPLOYEE" +
                ", baseSalary=" + baseSalary + "}";
    }
}
