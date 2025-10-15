package org.example.springmvc2test.interceptor拦截器;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
//拦截器，拦截器需要配置，告诉springMVC此拦截器主要拦截什么请求
public class MyHandlerinterceptor implements HandlerInterceptor {
    //preHandle：在业务处理器处理请求之前被调用。预处理，可以进行编码、安全控制、权限校验等处理；
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        System.out.println("preHandle");
        //放行，等价于chain.doFilter(request, response);
        return true;//放行，如果是false，则请求被拦截，不会执行下一个拦截器，也不会执行处理器，但会执行afterCompletion。
    }
//postHandle：在业务处理器处理请求执行完成后，生成视图之前执行。后处理（调用了
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        System.out.println("postHandle");
    }
//afterCompletion：在DispatcherServlet 完全处理完请求后被调用，可用于清理资源等。多用于页面跳转。
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        System.out.println("afterCompletion");
    }
}
