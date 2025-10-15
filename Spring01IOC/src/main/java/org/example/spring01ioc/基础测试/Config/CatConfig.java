package org.example.spring01ioc.基础测试.Config;

import org.example.spring01ioc.基础测试.Entity.Cat;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@PropertySource("classpath:cat.properties")//配置路径来源，若不配置则默认配置文件application.properties
//若配置文件中有相同的属性，则以最后一个为准
@Configuration
public class  CatConfig {
    @Bean("cat1")
    public Cat cat(){
        return new Cat();
    }
}
