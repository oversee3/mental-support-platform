package com.mental.support.service;

import com.mental.support.entity.Article;
import java.util.List;
import java.util.Map;

public interface ArticleService {
    Map<String, Object> getRecommendations(String moodTag);
    Article getArticleDetail(Long id);
}