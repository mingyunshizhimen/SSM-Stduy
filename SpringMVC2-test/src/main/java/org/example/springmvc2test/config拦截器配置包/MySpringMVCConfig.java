package org.example.springmvc2test.config拦截器配置包;

import org.example.springmvc2test.interceptor拦截器.MyHandlerinterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
//对springmvc进行配置
//容器中要放入一个组件WebMvcConfigurerfigure方法
public class MySpringMVCConfig implements WebMvcConfigurer{
    @Autowired
    MyHandlerinterceptor myHandlerinterceptor;
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(myHandlerinterceptor)
                .addPathPatterns("/**");//拦截所有请求
    }
//    @Bean
//    WebMvcConfigurer webMvcConfigurer(){
//        return new WebMvcConfigurer(){
//            public void addInterceptors(InterceptorRegistry registry){
//
//            }
//        };
//    }
}
