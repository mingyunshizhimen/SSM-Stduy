package org.example.mybatis01helloworld.Entity.Mapper;

import org.example.mybatis01helloworld.Entity.TOrder;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author author
 * @since 2025-10-10
 */
public interface TOrderMapper extends BaseMapper<TOrder> {
    TOrder getOrderById(Integer id);

}
