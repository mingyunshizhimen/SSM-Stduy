package org.example.mybatis01helloworld.Entity.Service.impl;

import org.example.mybatis01helloworld.Entity.TOrder;
import org.example.mybatis01helloworld.Entity.Mapper.TOrderMapper;
import org.example.mybatis01helloworld.Entity.Service.ITOrderService;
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
public class TOrderServiceImpl extends ServiceImpl<TOrderMapper, TOrder> implements ITOrderService {

}
