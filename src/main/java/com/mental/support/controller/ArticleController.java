package com.mental.support.controller;

import com.mental.support.entity.Article;
import com.mental.support.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/article")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @GetMapping("/recommend")
    public Map<String, Object> getRecommendations(@RequestParam String moodTag) {
        return articleService.getRecommendations(moodTag);
    }

    @GetMapping("/{id}")
    public Article getArticleDetail(@PathVariable Long id) {
        return articleService.getArticleDetail(id);
    }
}