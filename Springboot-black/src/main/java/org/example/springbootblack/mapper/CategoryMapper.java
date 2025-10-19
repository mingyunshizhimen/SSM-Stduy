package org.example.springbootblack.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.springbootblack.Entity.Category;

@Mapper
public interface CategoryMapper extends BaseMapper<Category> {
}
