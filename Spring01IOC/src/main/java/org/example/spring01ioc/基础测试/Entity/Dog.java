package org.example.spring01ioc.基础测试.Entity;

import lombok.Data;

@Data
public class Dog {
    private String name;
    private int age;
    private String color;
    public Dog(){
        System.out.println("Dog无参构造方法");
    }
}
