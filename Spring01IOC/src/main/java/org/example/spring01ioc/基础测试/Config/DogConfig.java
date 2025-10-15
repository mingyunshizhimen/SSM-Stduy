package org.example.spring01ioc.基础测试.Config;

import org.example.spring01ioc.基础测试.Entity.Dog;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DogConfig {
    @ConditionalOnMissingBean(name="dog")//ctrl+左键可看其他判断
    //上面的注解意为容器如果有了dog组件则不会创建下面的dog2，否则创建
    @Bean("dog2")
    public Dog dog2(){
        return new Dog();
    }
    @ConditionalOnBean(name="dog2")//如果有dog2组件则创建dog3，否则不创建
    @Bean("dog3")
    public Dog dog3(){
        return new Dog();
    }
}
