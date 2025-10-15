package org.example.springmvcrestfulcrud.Controller;

import org.example.springmvcrestfulcrud.Entity.Employee;
import org.example.springmvcrestfulcrud.Service.EmployeeService;
import org.example.springmvcrestfulcrud.common.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin//允许跨域请求
@RestController
@RequestMapping("/api")//访问这个接口的url必须以/api开头,起始路径
public class EmployeeController {
    @Autowired
    EmployeeService employeeService;
    //当调用这个方法时，注解中{}里的id会被@PathVariable("id")所接收，并作为参数传入
    //根据id查询员工
    //Restful风格要求查询必须使用get请求
    //@RequestMapping(value = "/employee/{id}", method = RequestMethod.GET)
    @GetMapping(value = "/employee/{id}")//这种写法等价于上面的写法
    public R get(@PathVariable("id") int id){
        Employee employeeById = employeeService.getEmployeeByIdFromService(id);

        return R.success(employeeById);
    }
    //Restful风格要求删除必须使用delete请求
    //@RequestMapping(value = "/employee/{id}", method = RequestMethod.DELETE)
     @DeleteMapping(value = "/employee/{id}")//这种写法等价于上面的写法
    public R delete(@PathVariable("id") int id){
        employeeService.deleteEmployeeFromService(id);
        return R.success();
    }
    //新增员工，要求前端发送请求把员工的json放在请求体中,必须携带id
    @PostMapping(value = "/employee")//添加员工
    public R add(@RequestBody Employee employee){
        employeeService.addEmployeeFromService(employee);
        return R.success();
    }
    //修改员工, 要求前端发送请求把员工的json放在请求体中
    @PutMapping(value="/employee")
    public R update(@RequestBody Employee employee){
        employeeService.updateEmployeeFromService( employee);
        return R.success();
    }
    //查询所有员工
    @GetMapping(value = "/employees")
    public R getAll(){
        List<Employee> allEmployeesFromService = employeeService.getAllEmployeesFromService();
        return R.success(allEmployeesFromService);

    }

    }


