package org.example.springmvc2test.advice异常处理器;

import org.example.springmvc2test.common通用格式.R;
import org.example.springmvc2test.exception自定义异常处理.BizException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

//全局异常处理器
//会优先匹配最精准的，其次才是父类
@RestController
@RestControllerAdvice//此组件专门负责处理全局异常，加上了Rest就是合并了ResponseBody和ControllerAdvice的功能
public class GlobalExceptionHandle {
    //测试
    @GetMapping("/abc")
    public R error(){
        int i = 1/0;
        return R.error(500,"服务器异常");
    }
    @ExceptionHandler(Exception.class)
    public R error(Exception e) {
        System.out.println("[全局]异常处理器捕获异常,Exception信息:");
        return R.error(500, e.getMessage());
    }
    @ExceptionHandler(ArithmeticException.class)
    public R error(ArithmeticException e){
        System.out.println("[全局]异常处理器捕获异常,ArithmeticException信息:");
        return R.error(500, e.getMessage());
    }
    @ExceptionHandler(BizException.class)
    public R handleBizException(BizException e) {
        System.out.println("[全局]业务异常处理器捕获异常,BizException处理信息:");
        Integer code = e.getCode();
        String message = e.getMessage();
        return R.error(code, message);
    }
    //校验出错的异常，固定的
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public R methodArgumentNotValid(MethodArgumentNotValidException e) {
        BindingResult bindingResult = e.getBindingResult();
        //校验出错，拿到所有属性错误的信息
        List<FieldError> fieldErrors = bindingResult.getFieldErrors();
        Map<String, String> errorMap = new HashMap<>();
        for (FieldError fieldError : fieldErrors) {
            //获取属性名
            String field = fieldError.getField();
            //获取错误信息
            String defaultMessage = fieldError.getDefaultMessage();
            errorMap.put(field, defaultMessage);
        }
        return R.error(400, "校验失败", errorMap);
    }

}
