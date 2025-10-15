package org.example.spring02aop.动态代理基础;

import org.example.spring02aop.Spring02AopApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class Test {

    public static void main(String[] args) {
        //获取要被代理的明星
        BigStar bigStar = new BigStar("鸡哥");
        //获取明星的代理对象
        Star proxy = (Star)ProxyUtil.createProxy(bigStar);
        //调用唱歌方法
        String result = proxy.sing("基尼太美");
        System.out.println(result);
        //调用跳舞方法
        proxy.dance();
        System.out.println("===================");
        Star test = (Star)rizhidongtaidaili.getProxyInstance(new BigStar("鸡哥"));
        test.sing("基尼太美");
        System.out.println("==================");


    }
}
