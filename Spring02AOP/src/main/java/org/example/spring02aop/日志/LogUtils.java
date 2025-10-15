package org.example.spring02aop.日志;

import java.util.Arrays;

public class LogUtils {
    public static void logStart(String name, Object[] args){
        System.out.println("开始执行方法：" + name + "，参数：" + Arrays.toString(args));
    }
    public static void logEnd(String name, Object result){
        System.out.println("方法" + name + "执行完毕，结果：" + result);
    }
    public static void logException(String name, Throwable e){
        System.out.println("方法" + name + "执行异常，异常信息：" + e.getMessage());
    }
    public static void logReturn(String name, Object result){
        System.out.println("方法" + name + "开始执行，参数：" +result);
    }
}
