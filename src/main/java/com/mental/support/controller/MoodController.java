package com.mental.support.controller;

import com.mental.support.service.MoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/mood")
public class MoodController {

    @Autowired
    private MoodService moodService;

    @PostMapping("/submit")
    public Map<String, Object> submitMood(@RequestParam String sessionId,
                                          @RequestParam String moodTag,
                                          @RequestParam Integer intensity) {
        return moodService.submitMood(sessionId, moodTag, intensity);
    }
}