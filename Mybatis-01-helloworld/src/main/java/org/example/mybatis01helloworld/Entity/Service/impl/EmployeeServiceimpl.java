package org.example.mybatis01helloworld.Entity.Service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.mybatis01helloworld.Entity.Mapper.EmployeeMapper;
import org.example.mybatis01helloworld.Entity.Employee;
import org.example.mybatis01helloworld.Entity.Service.IEmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

//继承ServiceImpl类，实现IEmployeeService接口，传入的泛型为EmployeeMapper和Employee
@Service
public class EmployeeServiceimpl  extends ServiceImpl<EmployeeMapper,Employee> implements IEmployeeService {
    @Autowired
    EmployeeMapper employeeMapper;

    public void updateSalaryById(List<Integer> list, int amount) {//要修改的id的集合，要修改的金额
        LambdaQueryWrapper<Employee> wrapper = new LambdaQueryWrapper<Employee>().in(Employee::getId, list);
        employeeMapper.updateSalary(wrapper, amount);
    }
    public List<Employee> QueryUserByLambda(String name,Integer age,Double salary) {
        return lambdaQuery()
                .like(name!=null,Employee::getEmpName, "张")
                .eq(age!=null,Employee::getAge, 20)
                .gt(salary!=null,Employee::getEmpSalary, 10000)
                .list();

    }
    public List<Employee> getAll() {
        return employeeMapper.getAll();
    }
}
