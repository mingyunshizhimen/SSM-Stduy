package org.example.spring02aop;

import org.example.spring02aop.动态代理基础.BigStar;
import org.example.spring02aop.静态代理.calculator.MathCalculator;
import org.example.spring02aop.静态代理.impl.MathCalculatorImpl;
import org.example.spring02aop.静态代理.proxy.CalculatorStaticProxy;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootTest

class Spring02AopApplicationTests {
    //设计模式，依赖倒置，依赖接口而不是依赖实现，实现可能经常变
    @Autowired
    MathCalculator mathCalculator;
    @Autowired
    BigStar bigStar;
    @Test
    void contextLoads() {
        int add=mathCalculator.add(1,2);
        System.out.println(add);
    }
    //JDK动态代理
    @Test
    void test01(){
     int add=mathCalculator.add(1,2);
        System.out.println(add);
    }
    @Test
    //切面动态代理
    void test02(){
        bigStar.sing("基尼太美");
    }

}
