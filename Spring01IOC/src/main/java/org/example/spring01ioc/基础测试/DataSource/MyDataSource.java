package org.example.spring01ioc.基础测试.DataSource;

import lombok.Data;
import org.springframework.stereotype.Component;

//测试@profile注解例子
@Data
public class MyDataSource {
    private String url;
    private String username;
    private String password;
}
