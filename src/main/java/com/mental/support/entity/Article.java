package com.mental.support.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Article {
    private Long id;
    private String title;
    private String content;
    private String category;
    private String moodTag;
    private Integer viewCount;
    private LocalDateTime createdAt;
}