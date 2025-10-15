package org.example.spring02aop.动态代理基础;

import org.example.spring02aop.日志.LogUtils;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
//通用的日志动态代理
public class rizhidongtaidaili {
    public static Object getProxyInstance(Object target) {
        return Proxy.newProxyInstance(target.getClass().getClassLoader(), target.getClass().getInterfaces(), new InvocationHandler() {
            @Override
            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                LogUtils.logStart(method.getName(), args);
                Object result = method.invoke(target, args);
                LogUtils.logEnd(method.getName(), result);
                return result;
            }
        });
    }
}
