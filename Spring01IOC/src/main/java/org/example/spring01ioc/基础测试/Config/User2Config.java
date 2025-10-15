package org.example.spring01ioc.基础测试.Config;

import org.example.spring01ioc.基础测试.Entity.User2;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//测试生命周期例子
@Configuration
public class User2Config {
    @Bean(initMethod = "initUser2",destroyMethod = "destroyUser2")
    public User2 user2(){
        return new User2();
    }
}
