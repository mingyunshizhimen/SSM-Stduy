package org.example.springmvc01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//不用整合tomcat
//servlet开发变得简单不需实现任何接口
//自动解决乱码问题
//具体例子看spring笔记MVC部分
@SpringBootApplication
public class SpringMvc01Application {

    public static void main(String[] args) {
        SpringApplication.run(SpringMvc01Application.class, args);
    }

}
