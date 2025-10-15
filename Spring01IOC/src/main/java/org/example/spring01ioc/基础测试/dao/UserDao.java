package org.example.spring01ioc.基础测试.dao;

import lombok.Data;
import org.example.spring01ioc.基础测试.Entity.Dog;
import org.springframework.stereotype.Repository;
@Data
@Repository
public class UserDao {
    Dog haha;
    //Spring会去容器中找到构造器所需的所有参数组件
    public UserDao(Dog dog2) {
        System.out.println("UserDao有参构造方法"+dog2);
        this.haha = dog2;
}
}
