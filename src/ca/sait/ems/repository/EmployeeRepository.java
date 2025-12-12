package ca.sait.ems.repository;

import ca.sait.ems.exception.EmployeeNotFoundException;
import ca.sait.ems.model.Employee;

import java.util.List;

public interface EmployeeRepository {
    void addEmployee(Employee employee);
    Employee getEmployeeById(int id) throws EmployeeNotFoundException;
    List<Employee> getAllEmployees();
    void updateEmployee(Employee employee) throws EmployeeNotFoundException;
    void deleteEmployee(int id) throws EmployeeNotFoundException;
}
