package org.example.spring01ioc.基础测试.dao;

import org.example.spring01ioc.基础测试.DataSource.MyDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//测试profile注解例子
@Component
public class DeliveryDao {
    @Autowired
    MyDataSource myDataSource;
    public void saveDelivery() {
        System.out.println("数据源保存数据"+myDataSource);
    }
}
