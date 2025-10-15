package org.example.springmvcrestfulcrud.DAO.lmpl;

import org.example.springmvcrestfulcrud.DAO.EmployeeDao;
import org.example.springmvcrestfulcrud.Entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EmployeeDaolmpl implements EmployeeDao {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public Employee getEmployeeById(int id) {
        String sql="select * from employee where id=?";
        Employee employee = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Employee.class), id);
        return employee;
    }


    public void addEmployee(Employee employee) {
        String sql="insert into employee( name, age, email, gender, address, salary) values(?,?,?,?,?,?)";
        int update = jdbcTemplate.update(sql, employee.getName(), employee.getAge(), employee.getEmail(), employee.getGender(), employee.getAddress(), employee.getSalary());
        System.out.println("添加成功,影响"+update+"行");
    }

    public void updateEmployee(Employee employee) {
        String sql="update employee set name=?, age=?, email=?, gender=?, address=?, salary=? where id=?";
        int update = jdbcTemplate.update(sql, employee.getName(), employee.getAge(), employee.getEmail(), employee.getGender(), employee.getAddress(), employee.getSalary(),employee.getId());
        System.out.println("修改成功,影响"+update+"行");

    }


    public void deleteEmployee(int id) {
        String sql="delete from employee where id=?";
        int update = jdbcTemplate.update(sql, id);
        System.out.println("删除成功,影响"+update+"行");
    }

    @Override
    public List<Employee> getAllEmployees() {
        String sql="select * from employee";
        List<Employee> query = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Employee.class));
        return query;
    }
}

