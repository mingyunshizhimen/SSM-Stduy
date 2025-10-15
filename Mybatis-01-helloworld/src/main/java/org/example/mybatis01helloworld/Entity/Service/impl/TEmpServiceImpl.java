package org.example.mybatis01helloworld.Entity.Service.impl;

import org.example.mybatis01helloworld.Entity.TEmp;
import org.example.mybatis01helloworld.Entity.Mapper.TEmpMapper;
import org.example.mybatis01helloworld.Entity.Service.ITEmpService;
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
public class TEmpServiceImpl extends ServiceImpl<TEmpMapper, TEmp> implements ITEmpService {

}
