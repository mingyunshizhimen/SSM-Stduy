package org.example.springbootblack.Service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.example.springbootblack.Entity.Article;
import org.example.springbootblack.Service.ArticleService;
import org.example.springbootblack.mapper.ArticleMapper;
import org.example.springbootblack.utils.ThreadLocalUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ArticleServiceimpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {


    private final ArticleMapper articleMapper;

    public ArticleServiceimpl(ArticleMapper articleMapper) {
        this.articleMapper = articleMapper;
           }

    @Override
    public void addArticle(Article article) {
        article.setCreateTime(LocalDateTime.now());
        article.setUpdateTime(LocalDateTime.now());
        Map<String, Object> claims = ThreadLocalUtil.get();
        Integer userId = (Integer) claims.get("id");
        article.setCreateUser(userId);
        save(article);
    }

    @Override
    public List<Article> getAllArticleList() {
       return list();
    }

    @Override
    public Map<String, Object> getArticleListByCondition(Integer pageNum, Integer pageSize) {
//        Map<String, Object> claims = ThreadLocalUtil.get();
//        String title = (String) claims.get("title");
//        Integer categoryId = (Integer) claims.get("categoryId");
        // 创建分页对象
        PageHelper.startPage(pageNum, pageSize);
//        // 创建查询条件包装器
//        QueryWrapper<Article> wrapper = new QueryWrapper<>();

//        // 添加查询条件
//        if (title != null && !title.isEmpty()) {
//            wrapper.like("title", title);
//        }
//        if (categoryId != null) {
//            wrapper.eq("category_id", categoryId);
//        }

        // 执行分页查询
        PageInfo<Article> pageResult = new PageInfo<>(articleMapper.selectList(null));
                  // 封装返回结果
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("total", pageResult.getTotal());
        resultMap.put("items", pageResult.getList());

        return resultMap;
    }

    public Article getArticleDetailById(Integer id) {
        return this.getById(id);
    }

    @Override
    public void updateArticle(Article article) {
        Map<String,Object> claims = ThreadLocalUtil.get();
        Integer userId = (Integer) claims.get("id");
        article.setUpdateTime(LocalDateTime.now());
        article.setCreateUser(userId);
        this.updateById(article);

    }

}
