package org.example.springmvcrestfulcrud.Service;

import org.example.springmvcrestfulcrud.Entity.Employee;
import org.springframework.stereotype.Service;

import java.util.List;


public interface EmployeeService {
    Employee getEmployeeByIdFromService(int id);
    void addEmployeeFromService(Employee employee);
    void updateEmployeeFromService(Employee employee);
    void deleteEmployeeFromService(int id);

    List<Employee> getAllEmployeesFromService();
}
