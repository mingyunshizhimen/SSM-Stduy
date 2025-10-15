package org.example.spring02aop.切面;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Arrays;

//环绕通知
//环绕通知固定写法如下
//Object：返回值，ProceedingJoinPoint：可以继续推进的连接点，可以获取方法名，参数等信息
@Aspect
@Component
public class AroundAspect {
    @Around("execution(String sing(String))")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        Object[] args = pjp.getArgs(); //获取方法参数
        //环绕前置
        System.out.println("【环绕前置】开始执行方法：" + pjp.getSignature().getName() + "，参数：" + Arrays.toString(args));
        Object result = null;
        try {
            //接受传入的参数，实现修改目标方法执行用的参数
            result = pjp.proceed(args);//继续推进连接点，执行方法，使用反射的method.invoke()方法
            //环绕返回
            System.out.println("【环绕返回】方法" + pjp.getSignature().getName() + "执行完毕，结果：" + result);
        } catch (Throwable e) {
            System.out.println("【环绕异常】方法" + pjp.getSignature().getName() + "执行异常，异常信息：" + e.getMessage());
            throw e;//主动抛出异常，必须要写不然如果他外层还有切面，那该切面就不会感知到异常则正常走返回路线，
            //此例子倒是没什么问题
            //但如果例子为事务的话，因为无法感知异常所以无法回滚那就完了
            //所以即便catch了异常，也要主动抛出让外层切面感知到异常从而回滚事务
        }finally {
            //环绕后置
            System.out.println("【环绕后置】方法" + pjp.getSignature().getName() + "执行结束");
        }
               //修改返回值
        return result;
    }
}
