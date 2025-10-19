package org.example.springbootblack.Service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.springbootblack.Entity.Article;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface ArticleService extends IService<Article> {
    void addArticle(Article article);

    List<Article> getAllArticleList();

    Map<String, Object> getArticleListByCondition(Integer pageNum, Integer pageSize);

    Article getArticleDetailById(Integer id);

    void updateArticle(Article article);

}
