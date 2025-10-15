package org.example.springmvc2test.Controller;

import jakarta.validation.Valid;

import org.example.springmvc2test.Entity.Employee;
import org.example.springmvc2test.Entity.EmployeeAddVo;
import org.example.springmvc2test.Service.EmployeeService;
import org.example.springmvc2test.common通用格式.R;
import org.example.springmvc2test.vo对接前端用的Entity存在数据检验.req从前端接受.EmployeeUpdateVo;
import org.example.springmvc2test.vo对接前端用的Entity存在数据检验.resp返回给前端.EmployeeRespVo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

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
        System.out.println("查询用户，目标方法执行----");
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
    //如果校验出错，返回给前端：{"code":400,"message":"校验失败"，"data":{"name":"姓名不能为空","age":"年龄不能小于18超过150"}}
    //目的是让前端知道哪些输入框错了，怎么错的，要显示提示
    @PostMapping(value = "/employee")//添加员工
    public R add(@Valid @RequestBody EmployeeAddVo vo) {//获取请求体中的json，并且开始校验，查看employee的数据是否合法
        Employee employee = new Employee();
        //属性对拷，把vo中的属性复制给employee
        //这么做的目的是前端和数据库分离，前端传来的数据vo去校验，如果通过了则拷贝到根据数据库对接的Employee实体类中然后去操作数据库
        BeanUtils.copyProperties(vo, employee);
        employeeService.addEmployeeFromService(employee);
        return R.success();
    }

    //修改员工, 要求前端发送请求把员工的json放在请求体中
    @PutMapping(value="/employee")
    public R update(@RequestBody EmployeeUpdateVo vo){
        Employee employee = new Employee();
        BeanUtils.copyProperties(vo, employee);
        employeeService.updateEmployeeFromService( employee);
        return R.success();
    }
    //查询所有员工
    @GetMapping(value = "/employees")
    public R getAll(){
        List<Employee> allEmployeesFromService = employeeService.getAllEmployeesFromService();
        return R.success(allEmployeesFromService);

    }
    //查询所有员工，返回内容不包括年龄，因为在EmployeeRespVo中脱敏了年龄
    //下面的方法具体实现为获取所有员工，然后把所有员工转换成EmployeeRespVo，然后返回给前端
    @GetMapping(value = "/employeess")
    public R getAll2(){
        List<Employee> allEmployeesFromService = employeeService.getAllEmployeesFromService();
        List<EmployeeRespVo> collect = allEmployeesFromService.stream()
                .map(employee -> {
                    EmployeeRespVo vo = new EmployeeRespVo();
                    BeanUtils.copyProperties(employee, vo);
                    return vo;
                }).collect(Collectors.toList());
        return R.success(collect);
    }
    }


