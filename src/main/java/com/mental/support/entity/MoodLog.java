package com.mental.support.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class MoodLog {
    private Long id;
    private String sessionId;
    private String moodTag;
    private Integer intensity;
    private LocalDateTime createdAt;
}