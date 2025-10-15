package org.example.mybatis01helloworld.Entity.Service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.mybatis01helloworld.Entity.Employee;
//继承IService接口，IService接口中定义了常用的增删改查方法，但需要实现
//mybatisplus已经帮我们实现好了所有方法，所以只需要在此接口的实现类里继承已经写好的类就可以了
public interface IEmployeeService extends IService<Employee> {
}
