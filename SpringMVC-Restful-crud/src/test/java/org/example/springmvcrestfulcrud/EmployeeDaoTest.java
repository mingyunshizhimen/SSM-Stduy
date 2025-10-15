package org.example.springmvcrestfulcrud;

import org.example.springmvcrestfulcrud.DAO.EmployeeDao;
import org.example.springmvcrestfulcrud.Entity.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

@SpringBootTest
public class EmployeeDaoTest {
    @Autowired
    EmployeeDao employeeDao;
    @Test
    void getEmployeeByIdTest(){
        Employee employeeById = employeeDao.getEmployeeById(3);
        System.out.println(employeeById);
    }

    @Test
     void addEmployeeTest() {
        Employee employee1 = new Employee();
        employee1.setName("02");
        employee1.setAge(18);
        employee1.setEmail("11111");
        employee1.setGender("女");
        employee1.setAddress("shenyang");
        employee1.setSalary(new BigDecimal("100000"));
        employeeDao.addEmployee(employee1);
        System.out.println("添加成功");
    }
    @Test
     void updateEmployee() {
        Employee employee1 = new Employee();
        employee1.setId(5);
        employee1.setName("十香");
        employee1.setAge(18);
        employee1.setEmail("11111");
        employee1.setGender("女");
        employee1.setAddress("shenyang");
        employee1.setSalary(new BigDecimal("100000"));
        employeeDao.updateEmployee(employee1);
        System.out.println("修改成功");
    }

    @Test
     void deleteEmployee() {
        employeeDao.deleteEmployee(5);
        System.out.println("删除成功");
                  }
}
