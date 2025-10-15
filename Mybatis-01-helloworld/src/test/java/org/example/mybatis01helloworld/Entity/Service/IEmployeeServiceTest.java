package org.example.mybatis01helloworld.Entity.Service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class IEmployeeServiceTest {
    @Autowired
    private IEmployeeService employeeService;
    @Test
    void quertyEmployeeById() {
        employeeService.getById(1);
        System.out.println(employeeService.getById(1));
    }

}