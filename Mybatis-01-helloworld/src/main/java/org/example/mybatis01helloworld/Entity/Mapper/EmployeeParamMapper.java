package org.example.mybatis01helloworld.Entity.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.mybatis01helloworld.Entity.Employee;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmployeeParamMapper extends BaseMapper {

   //如果只有一个参数，可以省略@Param注解
    Employee getEmployeeByIdAndName(@Param("id") Integer id, @Param("empName") String name);
    //ctrl+左键方法名选择带Param那个可以快速标注解
    Employee getEmployTest(@Param("id") Integer id, @Param("map") Map<String, Object> map, @Param("ids") List<Integer> ids, @Param("emp") Employee emp);

}
