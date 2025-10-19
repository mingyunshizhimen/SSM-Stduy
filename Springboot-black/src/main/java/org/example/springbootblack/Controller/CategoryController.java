package org.example.springbootblack.Controller;

import org.example.springbootblack.Entity.Category;
import org.example.springbootblack.Entity.Result;
import org.example.springbootblack.Service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
//记得先登录拿token
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
//添加分类
    @PostMapping("/add")
    public Result addArticleCategory(@RequestBody @Validated Category category){
        categoryService.insertCategory(category);
        return Result.success();
    }
    //获取当前登录用户的所有分类
    @GetMapping("/list")
    public Result<List<Category>> getAllCategoryListFromCurrentLoginUser(){
        return Result.success(categoryService.getAllCategoryListFromCurrentLoginUser());
    }
    //获取分类id为*的分类详情
    @GetMapping("/detail")
    public Result<Category> getDetailOfCategoryById(Integer id){
        return Result.success(categoryService.getDetailOfCategoryById(id));
    }
    //更新文章分类
    @PutMapping("/update")
    public Result updateArticleCategory(@RequestBody @Validated (Category.Update.class)Category category){
        return Result.success(categoryService.updateById(category));
    }
    //删除文章分类
    @DeleteMapping("/delete")
    public Result deleteArticleCategory(@Validated(Category.Update.class) Integer id){
        return Result.success(categoryService.removeById(id));
    }
}
