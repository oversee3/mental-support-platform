package com.mental.support.service.impl;

import com.mental.support.dao.ArticleMapper;
import com.mental.support.entity.Article;
import com.mental.support.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleMapper articleMapper;

    @Override
    public Map<String, Object> getRecommendations(String moodTag) {
        Map<String, Object> result = new HashMap<>();
        List<Article> articles = articleMapper.findByMoodTag(moodTag);

        if (articles == null || articles.isEmpty()) {
            articles = articleMapper.findAll();
        }

        result.put("code", 200);
        result.put("message", "获取成功");
        result.put("data", articles);
        return result;
    }

    @Override
    public Article getArticleDetail(Long id) {
        articleMapper.incrementViewCount(id);
        return articleMapper.findById(id);
    }
}