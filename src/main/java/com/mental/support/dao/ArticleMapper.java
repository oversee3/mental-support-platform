package com.mental.support.dao;

import com.mental.support.entity.Article;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ArticleMapper {

    @Select("SELECT * FROM article WHERE mood_tag = #{moodTag} ORDER BY view_count DESC LIMIT 3")
    List<Article> findByMoodTag(String moodTag);

    @Select("SELECT * FROM article ORDER BY view_count DESC LIMIT 6")
    List<Article> findAll();

    @Select("SELECT * FROM article WHERE id = #{id}")
    Article findById(Long id);

    @Update("UPDATE article SET view_count = view_count + 1 WHERE id = #{id}")
    int incrementViewCount(Long id);
}