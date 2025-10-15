package org.example.springmvc2test.advice异常处理器;

import org.example.springmvc2test.common通用格式.R;
import org.springframework.web.bind.annotation.*;

//如果不使用@ControllerAdvice，只用@ExceptionHandler，那就只能处理本类的异常
//当本类异常处理和全局异常处理都能处理一个异常的时候，以本类的异常处理优先
@RestController
public class ErrorTest {
    //地址一定不要用/error，否则会被springmvc的默认error处理器拦截
    @GetMapping("/cuowu")
    public R error(){
        int i = 1/0;
        return R.error(500,"服务器异常");
    }

    @ExceptionHandler(ArithmeticException.class)
    public R handleArithmeticException(ArithmeticException ex){
        return R.error(500, "计算异常：" + ex.getMessage());
    }
}


