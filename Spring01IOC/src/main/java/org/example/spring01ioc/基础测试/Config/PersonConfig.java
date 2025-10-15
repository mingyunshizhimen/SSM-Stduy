package org.example.spring01ioc.基础测试.Config;

import org.example.spring01ioc.基础测试.Entity.Person;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//配置类，和主文件的配置文件一样，不过这样写会更简洁，使用配置类分类管理组建的配置
//并且整个Config类也是一个组件
@Configuration//告诉Spring容器这是一个配置类
public class PersonConfig {
    //    创建一个自己的组件并通过Bean注解注册到容器中
    @Bean("zhangsan1")//给组件起个名字
    public Person zhangsan() {
        Person person = new Person();
        person.setName("zhangsan");
        person.setAge(25);
        person.setSex("男");
        return person;
    }

    @Bean("lisi1")//给组件起个名字
    public Person lisi() {
        Person person = new Person();
        person.setName("lisi");
        person.setAge(24);
        person.setSex("男");
        return person;
    }
}
