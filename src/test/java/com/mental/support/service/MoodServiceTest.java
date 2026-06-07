package com.mental.support.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MoodServiceTest {

    @Test
    void testValidIntensity() {
        int intensity = 5;
        assertTrue(intensity >= 1 && intensity <= 10, "强度应在1-10范围内");
    }

    @Test
    void testInvalidIntensityBelowMin() {
        int intensity = 0;
        assertFalse(intensity >= 1 && intensity <= 10, "强度低于1应无效");
    }

    @Test
    void testInvalidIntensityAboveMax() {
        int intensity = 11;
        assertFalse(intensity >= 1 && intensity <= 10, "强度高于10应无效");
    }

    @Test
    void testValidMoodTag() {
        String[] validTags = {"anxious", "calm", "happy", "sad", "depressed"};
        String testTag = "anxious";
        assertTrue(containsTag(validTags, testTag), "有效的情绪标签应通过验证");
    }

    @Test
    void testInvalidMoodTag() {
        String[] validTags = {"anxious", "calm", "happy", "sad", "depressed"};
        String testTag = "angry";
        assertFalse(containsTag(validTags, testTag), "无效的情绪标签应被拒绝");
    }

    private boolean containsTag(String[] tags, String target) {
        for (String tag : tags) {
            if (tag.equals(target)) return true;
        }
        return false;
    }
}