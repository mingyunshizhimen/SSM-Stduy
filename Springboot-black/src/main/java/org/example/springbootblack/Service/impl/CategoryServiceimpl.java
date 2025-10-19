package org.example.springbootblack.Service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.springbootblack.Entity.Category;
import org.example.springbootblack.Service.CategoryService;
import org.example.springbootblack.mapper.CategoryMapper;
import org.example.springbootblack.utils.ThreadLocalUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class CategoryServiceimpl extends ServiceImpl<CategoryMapper, Category> implements CategoryService {
    @Override
    public void insertCategory(Category category) {
        category.setCreateTime( LocalDateTime.now());
        category.setUpdateTime(LocalDateTime.now());
        Map<String, Object> claims = ThreadLocalUtil.get();
        Integer userId = (Integer) claims.get("id");
        category.setCreateUser(userId);
        save(category);
    }

    @Override
    public  List<Category> getAllCategoryListFromCurrentLoginUser() {
        Map<String, Object> claims = ThreadLocalUtil.get();
        Integer userId = (Integer) claims.get("id");
        LambdaQueryWrapper<Category> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Category::getCreateUser, userId);
        return list(wrapper);//list() 是 ServiceImpl 继承自 BaseMapper 的方法，内部会执行 SQL 并将结果映射为 List<Category>。
    }

    @Override
    public Category getDetailOfCategoryById(Integer id) {
        return getById(id);
    }
}
