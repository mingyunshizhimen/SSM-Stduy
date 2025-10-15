package org.example.spring01ioc.基础测试.Entity;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;

import java.util.UUID;
//@Value
// 1.@Value("字面值")直接赋值
// 2.@Value("${属性名}")可以动态从配置文件中获取属性值，
// 例如配置文件中有dog.age=10，则可以通过@Value("${dog.age}")获取10
//3.@Value("#{表达式}")可以执行表达式，例如@Value("#{1+1}")可以获取2，除此之外可以干很多事，可以去spring官网查看

@Data
public class Cat {
//    private String name="mimi";
    @Value("mimi")
    private String name;
    @Value("${cat.age}")//如果配置文件中没有cat.age属性，则使用默认值
    private int age;
    @Value("#{20+10}")
    private String color;
    @Value("#{T(java.util.UUID).randomUUID().toString()}")
    private String id;
    @Value("#{'hello world'.toUpperCase()}")
    private String msg;
    @Value("#{1>2? '柯基':'拉布拉多'}")//如果1>2则返回柯基，否则返回拉布拉多
    private String type;
    public Cat(){
        System.out.println("Cat无参构造方法");
    }
}
