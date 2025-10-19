package org.example.springbootblack.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.springbootblack.Entity.Article;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {
}
