package ca.sait.ems.repository;

import ca.sait.ems.db.DBConnectionUtil;
import ca.sait.ems.exception.EmployeeNotFoundException;
import ca.sait.ems.model.Department;
import ca.sait.ems.model.Employee;
import ca.sait.ems.model.FullTimeEmployee;
import ca.sait.ems.model.PartTimeEmployee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepositoryImpl implements EmployeeRepository {

    private static final String INSERT_SQL =
            "INSERT INTO employees (employee_id, first_name, last_name, email, phone_number, " +
                    "employment_type, base_salary, annual_bonus, hourly_rate, hours_per_week, department_id) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SELECT_BY_ID_SQL =
            "SELECT * FROM employees WHERE employee_id = ?";

    private static final String SELECT_ALL_SQL =
            "SELECT * FROM employees";

    private static final String UPDATE_SQL =
            "UPDATE employees SET first_name = ?, last_name = ?, email = ?, phone_number = ?, " +
                    "employment_type = ?, base_salary = ?, annual_bonus = ?, hourly_rate = ?, " +
                    "hours_per_week = ?, department_id = ? WHERE employee_id = ?";

    private static final String DELETE_SQL =
            "DELETE FROM employees WHERE employee_id = ?";

    // --------------------------------------------------------------------
    //  CRUD METHODS
    // --------------------------------------------------------------------

    @Override
    public void addEmployee(Employee employee) {
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(INSERT_SQL)) {

            fillStatementWithEmployee(stmt, employee);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error inserting employee", e);
        }
    }

    @Override
    public Employee getEmployeeById(int employeeId) throws EmployeeNotFoundException {
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_BY_ID_SQL)) {

            stmt.setInt(1, employeeId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToEmployee(rs);
                } else {
                    throw new EmployeeNotFoundException(
                            "Employee with id " + employeeId + " not found.");
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching employee", e);
        }
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();

        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                employees.add(mapRowToEmployee(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching employees", e);
        }

        return employees;
    }

    @Override
    public void updateEmployee(Employee employee) throws EmployeeNotFoundException {
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(UPDATE_SQL)) {

            fillStatementWithEmployeeForUpdate(stmt, employee);
            int rows = stmt.executeUpdate();

            if (rows == 0) {
                throw new EmployeeNotFoundException(
                        "Employee with id " + employee.getEmployeeId() + " not found.");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error updating employee", e);
        }
    }

    @Override
    public void deleteEmployee(int employeeId) throws EmployeeNotFoundException {
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(DELETE_SQL)) {

            stmt.setInt(1, employeeId);
            int rows = stmt.executeUpdate();

            if (rows == 0) {
                throw new EmployeeNotFoundException(
                        "Employee with id " + employeeId + " not found.");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting employee", e);
        }
    }

    // --------------------------------------------------------------------
    //  HELPER METHODS – INSERT/UPDATE PARAMS
    // --------------------------------------------------------------------

    private void fillStatementWithEmployee(PreparedStatement stmt, Employee employee) throws SQLException {
        stmt.setInt(1, employee.getEmployeeId());
        stmt.setString(2, employee.getFirstName());
        stmt.setString(3, employee.getLastName());
        stmt.setString(4, employee.getEmail());
        stmt.setString(5, employee.getPhoneNumber());

        String type;
        Double annualBonus = null;
        Double hourlyRate = null;
        Integer hoursPerWeek = null;

        if (employee instanceof FullTimeEmployee) {
            type = "FULL_TIME";
            annualBonus = ((FullTimeEmployee) employee).getAnnualBonus();
        } else if (employee instanceof PartTimeEmployee) {
            type = "PART_TIME";
            hourlyRate = ((PartTimeEmployee) employee).getHourlyRate();
            hoursPerWeek = ((PartTimeEmployee) employee).getHoursPerWeek();
        } else {
            type = "EMPLOYEE";
        }

        stmt.setString(6, type);
        stmt.setDouble(7, employee.getBaseSalary());

        if (annualBonus != null) {
            stmt.setDouble(8, annualBonus);
        } else {
            stmt.setNull(8, Types.DOUBLE);
        }

        if (hourlyRate != null) {
            stmt.setDouble(9, hourlyRate);
        } else {
            stmt.setNull(9, Types.DOUBLE);
        }

        if (hoursPerWeek != null) {
            stmt.setInt(10, hoursPerWeek);
        } else {
            stmt.setNull(10, Types.INTEGER);
        }

        if (employee.getDepartment() != null) {
            stmt.setInt(11, employee.getDepartment().getId());
        } else {
            stmt.setNull(11, Types.INTEGER);
        }
    }

    private void fillStatementWithEmployeeForUpdate(PreparedStatement stmt, Employee employee) throws SQLException {

        stmt.setString(1, employee.getFirstName());
        stmt.setString(2, employee.getLastName());
        stmt.setString(3, employee.getEmail());
        stmt.setString(4, employee.getPhoneNumber());

        String type;
        Double annualBonus = null;
        Double hourlyRate = null;
        Integer hoursPerWeek = null;

        if (employee instanceof FullTimeEmployee) {
            type = "FULL_TIME";
            annualBonus = ((FullTimeEmployee) employee).getAnnualBonus();
        } else if (employee instanceof PartTimeEmployee) {
            type = "PART_TIME";
            hourlyRate = ((PartTimeEmployee) employee).getHourlyRate();
            hoursPerWeek = ((PartTimeEmployee) employee).getHoursPerWeek();
        } else {
            type = "EMPLOYEE";
        }

        stmt.setString(5, type);
        stmt.setDouble(6, employee.getBaseSalary());

        if (annualBonus != null) {
            stmt.setDouble(7, annualBonus);
        } else {
            stmt.setNull(7, Types.DOUBLE);
        }

        if (hourlyRate != null) {
            stmt.setDouble(8, hourlyRate);
        } else {
            stmt.setNull(8, Types.DOUBLE);
        }

        if (hoursPerWeek != null) {
            stmt.setInt(9, hoursPerWeek);
        } else {
            stmt.setNull(9, Types.INTEGER);
        }

        if (employee.getDepartment() != null) {
            stmt.setInt(10, employee.getDepartment().getId());
        } else {
            stmt.setNull(10, Types.INTEGER);
        }

        stmt.setInt(11, employee.getEmployeeId());
    }

    // --------------------------------------------------------------------
    //  HELPER METHOD – RESULTSET → EMPLOYEE OBJECT
    // --------------------------------------------------------------------

    private Employee mapRowToEmployee(ResultSet rs) throws SQLException {

        int employeeId      = rs.getInt("employee_id");
        String firstName    = rs.getString("first_name");
        String lastName     = rs.getString("last_name");
        String email        = rs.getString("email");
        String phone        = rs.getString("phone_number");
        String type         = rs.getString("employment_type");
        double baseSalary   = rs.getDouble("base_salary");

        Double annualBonus = rs.getObject("annual_bonus") != null
                ? rs.getDouble("annual_bonus") : null;

        Double hourlyRate = rs.getObject("hourly_rate") != null
                ? rs.getDouble("hourly_rate") : null;

        Integer hoursPerWeek = rs.getObject("hours_per_week") != null
                ? rs.getInt("hours_per_week") : null;

        Integer departmentId = rs.getObject("department_id") != null
                ? rs.getInt("department_id") : null;

        Employee employee;
        if ("FULL_TIME".equalsIgnoreCase(type)) {
            FullTimeEmployee f = new FullTimeEmployee();
            if (annualBonus != null) {
                f.setAnnualBonus(annualBonus);
            }
            employee = f;
        } else if ("PART_TIME".equalsIgnoreCase(type)) {
            PartTimeEmployee p = new PartTimeEmployee();
            if (hourlyRate != null) {
                p.setHourlyRate(hourlyRate);
            }
            if (hoursPerWeek != null) {
                p.setHoursPerWeek(hoursPerWeek);
            }
            employee = p;
        } else {
            employee = new FullTimeEmployee();
        }

        employee.setEmployeeId(employeeId);
        employee.setFirstName(firstName);
        employee.setLastName(lastName);
        employee.setEmail(email);
        employee.setPhoneNumber(phone);
        employee.setBaseSalary(baseSalary);

       
        try {
            employee.getClass()
                    .getMethod("setEmploymentType", String.class)
                    .invoke(employee, type);
        } catch (Exception ignore) {
            
        }

        if (departmentId != null) {
            Department department = new Department();
            department.setId(departmentId);

            // simple mapping for assignment:
            switch (departmentId) {
                case 1:
                    department.setName("HR");
                    break;
                case 2:
                    department.setName("IT");
                    break;
                case 3:
                    department.setName("Finance");
                    break;
                default:
                    department.setName("Department " + departmentId);
                    break;
            }

            employee.setDepartment(department);
        }

        return employee;
    }
}
