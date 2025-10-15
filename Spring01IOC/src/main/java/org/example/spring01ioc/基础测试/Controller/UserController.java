package org.example.spring01ioc.基础测试.Controller;

import lombok.Data;
import lombok.ToString;
import org.example.spring01ioc.基础测试.Entity.Person;
import org.example.spring01ioc.基础测试.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Map;

@Data
@ToString
@Controller
public class UserController {
    @Autowired//自动装配，自动从IOC容器中获取对象,自动通过getBean方法获取对象
            //自动装配流程：优先按照类型匹配（UserService），如果找到多个，再按照名称匹配（userService）
            //如果类型有且只有一个，那名字无所谓，直接按照类型匹配
            //如果此类型有多个，那按照名称匹配
    UserService userService;
    @Autowired
    Person lisi1;//因为Person有很多个，所以只能按名字匹配，否则报错，
    // 例如如果写为Person person，那么就会报错
    //如果按照名字也找不到那就报错


    //如果有多个Person并且想要全部注入进去的话,可以使用List
    @Autowired
    List<Person> personList;

    //以名字为key，Person为value的Map
    @Autowired
    Map<String,Person> personMap;

    //还可以拿整个容器
    @Autowired
    ApplicationContext applicationContext;
}
