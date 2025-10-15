package org.example.springmvcrestfulcrud.DAO;

import org.example.springmvcrestfulcrud.Entity.Employee;

import java.util.List;

public interface EmployeeDao {
    Employee getEmployeeById(int id);
    void addEmployee(Employee employee);
    void updateEmployee(Employee employee);
    void deleteEmployee(int id);

    List<Employee> getAllEmployees();
}
