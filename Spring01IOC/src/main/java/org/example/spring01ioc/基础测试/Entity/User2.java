package org.example.spring01ioc.基础测试.Entity;

import lombok.Data;

//测试生命周期例子
@Data
public class User2 {
    private String name;
    private String password;
    //无参构造比初始化更先执行
    public User2() {
        System.out.println("User2无参构造方法");
    }
    public void initUser2(){
        System.out.println("User2 init");
    }
    public void destroyUser2(){
        System.out.println("User2 destroy");
    }
}
