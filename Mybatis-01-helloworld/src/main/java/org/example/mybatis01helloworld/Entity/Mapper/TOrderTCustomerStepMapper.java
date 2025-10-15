package org.example.mybatis01helloworld.Entity.Mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.mybatis01helloworld.Entity.TCustomer;
import org.example.mybatis01helloworld.Entity.TOrder;

import java.util.List;
//太麻烦了，建议多表连携查询还是老实写sql语句吧，在xml写或者用@select之类的的注解写
@Mapper
//分布步查询
public interface TOrderTCustomerStepMapper {
    TCustomer getTCustomerById(Integer id);
    List<TOrder> getTOrdersByCustomerId(Integer customerId);
    //分布查询，自动做两步=查询用户+查询客户下的订单
    TCustomer getTCustomerByIdAndTOrdersStep(Integer id);
}
