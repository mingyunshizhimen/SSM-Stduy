package org.example.spring02aop.静态代理.proxy;

import lombok.Data;
import org.example.spring02aop.日志.LogUtils;
import org.example.spring02aop.静态代理.calculator.MathCalculator;

//静态代理

@Data
public class CalculatorStaticProxy implements MathCalculator {
    private MathCalculator target;//最终要被代理的对象
    public CalculatorStaticProxy(MathCalculator mc){
        this.target = mc;//被代理的对象mc传入进来
    }

    @Override
    public int add(int a, int b) {
        LogUtils.logStart("加法", new Object[]{a, b});
        int result = target.add(a, b);
        LogUtils.logEnd("加法", result);
        return result;
    }

    @Override
    public int sub(int a, int b) {
        int result = target.sub(a,b);
        return result;
    }

    @Override
    public int mul(int a, int b) {
        int result = target.mul(a,b);
        return result;
    }

    @Override
    public int div(int a, int b) {
        int result = target.div(a,b);
        return result;
    }
}
