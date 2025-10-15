package org.example.springmvc01.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//精确路径必须全局唯一，如果有两个/hello，则会报错
@Controller//告诉程序员这是一个控制器（处理请求的组件）
//路径位置通配符
//*匹配任意多个字符（0-无穷多个），**匹配任意多个路径段，？匹配任意一个字符
//若多个都能匹配上，则精度优先，例如/hello和/hell？，如果在浏览器输入 /hello，则会调用hello方法
//优先级：完全匹配>?>*>**
//后面写代码的时候可能会标多个ResponseBody注解，比较麻烦，所以可以直接表在类上
//用RestController代替Controller，RestController注解会把返回值放到响应体中，并且不需要@ResponseBody注解
@RestController//前后分离开发就用这个
public class HelloController {
//    @ResponseBody//把返回值放到响应体中，每次请求进来都执行目标方法
    @RequestMapping("/hello")//在网页输入http://localhost:8080/hello，就会调用这个方法
    public String hello(){
        System.out.println("hello方法被调用");
        return "helloMVC";
    }
}
