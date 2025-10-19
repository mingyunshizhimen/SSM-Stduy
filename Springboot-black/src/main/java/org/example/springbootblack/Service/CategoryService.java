package org.example.springbootblack.Service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.springbootblack.Entity.Category;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface CategoryService extends IService<Category> {
    void insertCategory(Category category);

    List<Category> getAllCategoryListFromCurrentLoginUser();

     Category getDetailOfCategoryById(Integer id);
}
