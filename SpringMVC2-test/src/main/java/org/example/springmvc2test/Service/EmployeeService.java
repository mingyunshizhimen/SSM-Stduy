package org.example.springmvc2test.Service;


import org.example.springmvc2test.Entity.Employee;

import java.util.List;


public interface EmployeeService {
    Employee getEmployeeByIdFromService(int id);
    void addEmployeeFromService(Employee employee);
    void updateEmployeeFromService(Employee employee);
    void deleteEmployeeFromService(int id);

    List<Employee> getAllEmployeesFromService();
}
