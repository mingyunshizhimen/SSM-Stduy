package org.example.mybatis01helloworld;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.example.mybatis01helloworld.Entity.Mapper.*;
import org.example.mybatis01helloworld.Entity.Employee;
import org.example.mybatis01helloworld.Entity.Service.impl.EmployeeServiceimpl;
import org.example.mybatis01helloworld.Entity.TCustomer;
import org.example.mybatis01helloworld.Entity.TOrder;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SpringBootTest
class Mybatis01HelloworldApplicationTests {
@Autowired
private EmployeeMapper employeeMapper;
@Autowired
private TCustomerMapper tcustomerMapper;
@Autowired
private EmployeeServiceimpl employeeService;
@Autowired
private EmployeeParamMapper employeeParamMapper;
@Autowired
private TOrderMapper tOrderMapper;
@Autowired
private TOrderTCustomerStepMapper tOrderTCustomerStepMapper;

	@Test
	void quertyEmployeeById() {
		employeeMapper.selectById(1);
		System.out.println(employeeMapper.selectById(1));
	}
	@Test
	void addEmployee() {
		Employee employee = new Employee();
		employee.setEmpName("张三");
		employee.setAge(25);
		employee.setEmpSalary(5000.0);
		employeeMapper.insert( employee);
		Integer id = employee.getId();
		System.out.println("上次自增id为：" + id);
	}
	@Test
	void updateEmployee() {
		Employee employee = new Employee();
		employee.setId(3);
		employee.setEmpName("张si");
		employee.setAge(20);
		employee.setEmpSalary(50100.0);
		employeeMapper.updateById(employee);
	}
	@Test
	void deleteEmployee() {
		employeeMapper.deleteById(4);
	}
	@Test
	void test() {
		Map<String, Object> params=new HashMap<>();
		params.put("name","bbbb");
		Employee employee=new Employee();
		employee.setEmpSalary(10000.0D);

		Employee employTest = employeeParamMapper.getEmployTest(1, params, Arrays.asList(10, 20, 30), employee);
		System.out.println(employTest);
	}
	@Test
	void testupdate(){
		List<Integer> ids = Arrays.asList(1, 2, 3);
		UpdateWrapper<Employee> Wrapper = new UpdateWrapper<Employee>().setSql("emp_salary=emp_salary+100").in("id",ids);
		employeeMapper.update(null,Wrapper);

	}
	@Test
	void test2updateManySalaryById(){
		List<Integer> ids = Arrays.asList(1, 2, 3);
		int amount = 1000;
		employeeService.updateSalaryById(ids,amount);
	}
	@Test
	void testLambdaQuery(){
				System.out.println(employeeService.QueryUserByLambda("张三",25,5000.0D));
	}
	@Test
	void testgetOrderById(){
		TOrder orderById = tOrderMapper.getOrderById(1);
		System.out.println(orderById);
	}
	@Test
	void testgetCustomerByIdWithOrders(){
		TCustomer customerByIdWithOrders = tcustomerMapper.getCustomerByIdWithOrders(1);
		System.out.println(customerByIdWithOrders);

	}
	@Test
	void TOrderTCustomerStepMapper(){
		TCustomer tCustomerByIdAndTOrdersStep = tOrderTCustomerStepMapper.getTCustomerByIdAndTOrdersStep(1);
		System.out.println(tCustomerByIdAndTOrdersStep);
	}

	//分页查询
	@Test
	void testFenYeQuery() {
		PageHelper.startPage(1, 2);
		List<Employee> all = employeeService.getAll(); // 此处 SQL 不应含 LIMIT
		PageInfo<Employee> pageInfo = new PageInfo<>(all);
		System.out.println("当前页码"+pageInfo.getPageNum());
		System.out.println( "总页码"+pageInfo.getPages());
		System.out.println("总记录数"+pageInfo.getTotal());
		System.out.println("是否有上一页"+pageInfo.isHasPreviousPage());
		System.out.println("是否有下一页"+pageInfo.isHasNextPage());
		System.out.println("本页数据"+pageInfo.getList());
	}



}
