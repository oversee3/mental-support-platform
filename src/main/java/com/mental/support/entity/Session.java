package com.mental.support.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Session {
    private Long id;
    private String sessionId;
    private String openId;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime endedAt;
}