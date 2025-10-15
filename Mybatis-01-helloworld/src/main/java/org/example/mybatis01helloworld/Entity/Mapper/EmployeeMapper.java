
package org.example.mybatis01helloworld.Entity.Mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;
import org.example.mybatis01helloworld.Entity.Employee;

import java.util.List;


public interface EmployeeMapper extends BaseMapper<Employee> {
    @Update("update t_emp set emp_salary=emp_salary+ #{amount} ${ew.customSqlSegment}")
    void updateSalary(@Param("ew") LambdaQueryWrapper<Employee> wrapper, @Param("amount") int amount);

    List<Employee> getAll();
    // 比较简单的操作不需要写任何实现，不要写default方法
    //    Employee getEmployeeById(Integer id);
//    void addEmployee(Employee employee);
//    void updateEmployee(Employee employee);
//
}
