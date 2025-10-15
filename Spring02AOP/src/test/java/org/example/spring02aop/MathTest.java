package org.example.spring02aop;

import org.example.spring02aop.静态代理.calculator.MathCalculator;
import org.example.spring02aop.静态代理.impl.MathCalculatorImpl;
import org.example.spring02aop.静态代理.proxy.CalculatorStaticProxy;
import org.junit.jupiter.api.Test;

public class MathTest {
    @Test
    void test01(){
        //要被代理的目标对象
        MathCalculator target = new MathCalculatorImpl();
        target.add(1, 2);//无日志
        System.out.println("==============");

        //创建静态代理对象
      MathCalculator proxy = new CalculatorStaticProxy(target);//因为代理对象和被代理对象实现同一个接口，所以代理对象可以强转为被代理对象
        int add=proxy.add(1, 2);//有日志
        System.out.println(add);
    }
    void test02(){
        MathCalculator target = new MathCalculatorImpl();
        target.add(1, 2);//无日志

    }
}
