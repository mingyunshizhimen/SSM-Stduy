package org.example.spring02aop.动态代理基础;

public interface Star {
    //所有想要被代理的方法定义在接口当中
    public String sing(String name);
    public void dance();
}
