package org.example.spring02aop;

import org.example.spring02aop.动态代理基础.BigStar;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
public class Spring02AopApplication {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(Spring02AopApplication.class, args);
        BigStar bigStar2 = context.getBean(BigStar.class);  // 获取的是Spring创建的代理对象
        bigStar2.sing("歌曲");  // 触发AOP切面
    }

}
