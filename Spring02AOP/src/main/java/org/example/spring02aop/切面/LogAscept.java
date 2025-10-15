package org.example.spring02aop.切面;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Aspect//告诉spring这个组件是一个切面
public class LogAscept {
    //告诉spring以下方法何时何地运行
    //何时：
      // @Before，方法运行之前运行
      // @After，不管是否正常返回都在方法之后运行
      // @AfterReturning，方法正常返回之后运行
      // @AfterThrowing 方法抛出异常之后运行
    //何地：
      //切入点表达式：
         //execution(访问修饰符（可省略） 返回类型 方法名(参数类型) 异常（可省略）)
         //允许使用通配符：
            // * 代表任意返回类型
            // .. 代表任意参数类型

    //JoinPoint包装了当前目标方法的所有信息
    @Before("execution(int *(int,int))")
//execution(int *(int,int))*代表执行全部方法
    public void logStart(){
        System.out.println("【日志】开始执行方法");
    }
    @After("execution(int *(int,int))")//int add(int a,int b)为当调用add方法时，执行此方法
    public void logEnd(){
        System.out.println("【日志】方法执行完毕");
    }
    @AfterThrowing(value = "execution(int *(int,int))", throwing = "e")
    public void logException(Throwable e){
        System.out.println("【日志】方法执行异常，异常信息：" + e.getMessage());
    }
    @AfterReturning(value = "execution(int *(int,int))", returning = "result")
    public void logReturn(Object result){
        System.out.println("【日志】方法开始执行，参数：" +result);
    }


    @Before("execution(String sing(String))")
    public void logBeforeToBigStarSing(JoinPoint jp){
        //获取方法全签名
        MethodSignature signature = (MethodSignature) jp.getSignature();
        //获得方法名
        String name = signature.getName();
        //获得参数
        Object[] args = jp.getArgs();
        System.out.println("【日志】开始执行方法，正在执行大明星的唱歌方法"+name+"，参数为："+ Arrays.toString(args));
    }

    @After("execution(String sing(String))")
    public void logAfterToBigStarSing(JoinPoint jp){
        MethodSignature signature = (MethodSignature) jp.getSignature();
        String name = signature.getName();
        System.out.println("【日志】方法执行完毕，大明星的唱歌方法"+name+"执行完毕");
    }
}
