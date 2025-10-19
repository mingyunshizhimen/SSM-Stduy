package org.example.springbootblack.Controller;

import jakarta.servlet.http.HttpServletResponse;
import org.example.springbootblack.Entity.Article;
import org.example.springbootblack.Entity.Result;
import org.example.springbootblack.Service.ArticleService;
import org.example.springbootblack.utils.JwtUtil;
import org.example.springbootblack.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/article")
public class ArticleController {
    @Autowired
    private ArticleService articleService;
    //此例子要求token放在请求头名里并命名为Authorization
    //此方法中的验证已在LoginInterceptor中实现
//    @GetMapping("/list")
//    public Result<String> list(/*@RequestHeader("Authorization") String token, HttpServletResponse response*/){
        //验证token
//        try{
//            Map<String, Object> claims  = JwtUtil.parseToken(token);
//            return Result.success("所有文章的数据");
//        } catch (Exception e) {
//            //要求若失败http响应码为401
//            response.setStatus(401);
//            return Result.error("token验证失败,未登录");
//        }
//        return Result.success("所有文章的数据");
//    }

//添加文章
    @PostMapping("/add")
    public Result<Article> addArticle(@RequestBody @Validated Article article){
        articleService.addArticle(article);
               return Result.success();
    }
    //获取文章列表
    @GetMapping("/list")
    public Result<List<Article>>getAllArticleList(){
        return Result.success(articleService.getAllArticleList());
    }
    //获取文章列表（条件分页）
    @GetMapping("/list/condition")
    public Result<Map<String, Object>> getArticleListByCondition(
            @RequestParam( "pageNum") Integer pageNum,
            @RequestParam( "pageSize") Integer pageSize
            ) {
        Map<String, Object> result = articleService.getArticleListByCondition(pageNum, pageSize);
        return Result.success(result);
    }
    //获取文章详情
    @GetMapping("/detail")
    public Result<Article> getArticleDetailById(Integer id) {

         return Result.success(articleService.getArticleDetailById(id));
    }
    //更新文章
    @PutMapping("/update")
    public Result<Article> updateArticle(@RequestBody Article article){
        articleService.updateArticle(article);
      return Result.success();
           }
    @DeleteMapping("/delete")
    public Result<Article> deleteArticle(Integer id){
        articleService.removeById(id);
        return Result.success();
    }

}
