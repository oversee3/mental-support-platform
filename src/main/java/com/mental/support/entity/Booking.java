package com.mental.support.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Booking {
    private Long id;
    private String bookingId;
    private String sessionId;
    private String listenerId;
    private LocalDateTime slotTime;
    private String status;
    private String moodTag;
    private String message;
    private LocalDateTime createdAt;
}