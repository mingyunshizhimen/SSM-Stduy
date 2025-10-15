package org.example.spring02aop.动态代理基础;

import org.example.spring02aop.日志.LogUtils;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
//动态代理强制要求被代理对象必须有实现的接口，动态代理代理的只能是接口的方法
//创建一个代理
public class ProxyUtil {
    public static Object createProxy(BigStar bigStar){
        //第一个参数为代理类加载器，这里使用ProxyUtil类加载器，其实在哪个类写的就是哪个类加载器，这里就使用这个类加载器
//第二个参数为我们要代理的接口，如下例子可以代理Star接口中的所有方法
//第三个参数为指定生成的代理对象要干什么事情
        Star target=new BigStar();
        Star star = (Star) Proxy.newProxyInstance(
                target.getClass().getClassLoader(),
                target.getClass().getInterfaces(),
                new InvocationHandler() {
                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                        String name = method.getName();
                        //记录开始
                        LogUtils.logStart(name, args);
                        //参数1，代理的对象，参数2，要运行的方法，参数3，调用方法时传递的实参
                        if("sing".equals(method.getName())){
                            System.out.println("准备话筒，收钱");
                        }else if("dance".equals(method.getName())){
                            System.out.println("准备场地，收钱");
                        }
                        //去找大明星开始唱歌or跳舞
                        return method.invoke(bigStar, args);
                    }
                });
        return star;
    }

}
