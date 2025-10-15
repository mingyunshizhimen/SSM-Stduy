package org.example.spring02aop.静态代理.impl;

import lombok.extern.java.Log;
import org.example.spring02aop.切面.LogAscept;
import org.example.spring02aop.静态代理.calculator.MathCalculator;
import org.springframework.stereotype.Component;
@Component
public class MathCalculatorImpl implements MathCalculator {
    @Override
    public int add(int a, int b) {

        int result = a + b;
        return result;
    }

    @Override
    public int sub(int a, int b) {
        int result = a - b;
        return result;
    }

    @Override
    public int mul(int a, int b) {
        int result = a * b;
        return result;
    }

    @Override
    public int div(int a, int b) {
        int result = a / b;
        return result;
    }
}
