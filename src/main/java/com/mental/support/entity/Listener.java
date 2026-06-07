package com.mental.support.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Listener {
    private Long id;
    private String listenerId;
    private String nickname;
    private String avatar;
    private String introduction;
    private Integer hoursCompleted;
    private Boolean isAvailable;
    private LocalDateTime createdAt;
}