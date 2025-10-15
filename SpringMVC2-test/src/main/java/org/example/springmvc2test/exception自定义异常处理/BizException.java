package org.example.springmvc2test.exception自定义异常处理;

import lombok.Data;

//例子在EmployeeServiceImpl.java第39行
@Data
public class BizException extends RuntimeException {
    private Integer code;
    private String msg;
    public BizException(Integer code, String message) {
        super(message);
        this.code = code;
         this.msg = message;
    }
    public BizException(BizExceptionEunme exceptionEunme) {
        super(exceptionEunme.getMsg());
        this.code = exceptionEunme.getCode();
        this.msg = exceptionEunme.getMsg();
    }
    }


