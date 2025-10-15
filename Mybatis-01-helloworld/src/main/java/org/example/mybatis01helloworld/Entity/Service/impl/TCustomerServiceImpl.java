package org.example.mybatis01helloworld.Entity.Service.impl;

import org.example.mybatis01helloworld.Entity.TCustomer;
import org.example.mybatis01helloworld.Entity.Mapper.TCustomerMapper;
import org.example.mybatis01helloworld.Entity.Service.ITCustomerService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author author
 * @since 2025-10-10
 */
@Service
public class TCustomerServiceImpl extends ServiceImpl<TCustomerMapper, TCustomer> implements ITCustomerService {

}
