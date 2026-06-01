package com.mental.support.service;

import java.util.Map;

public interface MoodService {
    Map<String, Object> submitMood(String sessionId, String moodTag, Integer intensity);
}
