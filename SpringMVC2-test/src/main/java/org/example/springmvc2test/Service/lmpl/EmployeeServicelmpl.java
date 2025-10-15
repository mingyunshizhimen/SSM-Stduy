package org.example.springmvc2test.Service.lmpl;

import org.example.springmvc2test.DAO.EmployeeDao;
import org.example.springmvc2test.Entity.Employee;
import org.example.springmvc2test.Service.EmployeeService;
import org.example.springmvc2test.exception自定义异常处理.BizException;
import org.example.springmvc2test.exception自定义异常处理.BizExceptionEunme;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

//对dao层的封装，类似于dao层的动态代理
@Service
public class EmployeeServicelmpl implements EmployeeService {
    @Autowired
    EmployeeDao employeeDao;
    @Autowired
    JdbcTemplate jdbcTemplate;


    public Employee getEmployeeByIdFromService(int id) {
        Employee employeeById = employeeDao.getEmployeeById(id);
        return employeeById;
    }


    public void addEmployeeFromService(Employee employee) {
        employeeDao.addEmployee(employee);
    }


    public void updateEmployeeFromService(Employee employee) {
        //防null处理，因为从前端填写的数据可能为空，就是没填
        //因为service是被controller层调用的，它传过来的某些属性可能是空
        Integer id = employee.getId();
        if(id==null){//页面没带id
            throw new BizException(BizExceptionEunme.User_NOT_EXIST);//假设是用户不存在，实际不一定
        }
        //1.去数据库查询employee原来的值
        Employee employeeById = employeeDao.getEmployeeById(id);
        //页面传来的name如果有值（非空或者空白字符）的话
        if (StringUtils.hasText(employee.getName()))
        {
            //2.把页面带来的值覆盖原来的值，
            employeeById.setName(employee.getName());
        }
        if (employee.getAge()!=null){
            employeeById.setAge(employee.getAge());
        }
        if (StringUtils.hasText(employee.getEmail())){
            employeeById.setEmail(employee.getEmail());
        }
        if (StringUtils.hasText(employee.getGender())){
            employeeById.setGender(employee.getGender());
        }
        if (StringUtils.hasText(employee.getAddress())){
            employeeById.setAddress(employee.getAddress());
        }
        if (employee.getSalary()!=null){
            employeeById.setSalary(employee.getSalary());
        }
        //以上判断把页面提交的值赋值给employeeById，然后再把employeeById存入数据库
        employeeDao.updateEmployee(employeeById);

    }


    public void deleteEmployeeFromService(int id) {
        employeeDao.deleteEmployee(id);
    }

    @Override
    public List<Employee> getAllEmployeesFromService() {
        List<Employee> allEmployees = employeeDao.getAllEmployees();
        return allEmployees;
    }
}
