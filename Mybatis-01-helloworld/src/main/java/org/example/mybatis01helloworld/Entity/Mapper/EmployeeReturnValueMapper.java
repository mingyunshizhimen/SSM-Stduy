package org.example.mybatis01helloworld.Entity.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.mybatis01helloworld.Entity.Employee;

@Mapper
public interface EmployeeReturnValueMapper extends BaseMapper {
    Employee getEmployeeById(Integer id, String name);
}
