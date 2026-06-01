package com.mental.support.service.impl;

import com.mental.support.dao.MoodMapper;
import com.mental.support.dao.SessionMapper;
import com.mental.support.entity.MoodLog;
import com.mental.support.entity.Session;
import com.mental.support.service.MoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MoodServiceImpl implements MoodService {

    @Autowired
    private MoodMapper moodMapper;

    @Autowired
    private SessionMapper sessionMapper;

    @Override
    public Map<String, Object> submitMood(String sessionId, String moodTag, Integer intensity) {
        Map<String, Object> result = new HashMap<>();

        // 1. 验证会话是否存在且活跃
        Session session = sessionMapper.findBySessionId(sessionId);
        if (session == null || !session.getIsActive()) {
            result.put("code", 404);
            result.put("message", "会话不存在或已结束");
            return result;
        }

        // 2. 验证情绪标签
        String[] validTags = {"anxious", "calm", "happy", "sad", "depressed"};
        boolean isValid = false;
        for (String tag : validTags) {
            if (tag.equals(moodTag)) {
                isValid = true;
                break;
            }
        }
        if (!isValid) {
            result.put("code", 400);
            result.put("message", "无效的情绪标签");
            return result;
        }

        // 3. 验证强度范围
        if (intensity < 1 || intensity > 10) {
            result.put("code", 400);
            result.put("message", "情绪强度必须在1-10之间");
            return result;
        }

        // 4. 检查今日已记录次数（每天最多3次）
        List<MoodLog> todayLogs = moodMapper.findTodayListBySessionId(sessionId);
        int todayCount = todayLogs != null ? todayLogs.size() : 0;
        int maxCount = 3;

        if (todayCount >= maxCount) {
            result.put("code", 409);
            result.put("message", "今天你已经记录了3次情绪，情绪波动比较大呢。\n记得照顾好自己，如果愿意，可以看看我们推荐的文章，或者找信任的人聊一聊 💙");
            result.put("data", Map.of("todayCount", todayCount, "maxCount", maxCount));
            return result;
        }

        // 5. 保存情绪记录
        MoodLog moodLog = new MoodLog();
        moodLog.setSessionId(sessionId);
        moodLog.setMoodTag(moodTag);
        moodLog.setIntensity(intensity);

        int rows = moodMapper.insert(moodLog);

        if (rows > 0) {
            int newCount = todayCount + 1;
            String message;
            if (newCount <= 2) {
                message = "情绪记录成功！你已经记录了 " + newCount + " 次，继续关注自己的感受吧 💙";
            } else {
                message = "情绪记录成功！今天你已经记录了 " + newCount + " 次，这是今天的最后一次记录机会了，记得多关爱自己 💙";
            }
            result.put("code", 200);
            result.put("message", message);

            Map<String, Object> data = new HashMap<>();
            data.put("logId", moodLog.getId());
            data.put("savedAt", moodLog.getCreatedAt());
            data.put("todayCount", newCount);

            boolean crisisTriggered = intensity >= 8;
            data.put("crisisTriggered", crisisTriggered);
            if (crisisTriggered) {
                data.put("warning", "你的情绪强度较高，记得先深呼吸，照顾好自己 💙");
            }
            result.put("data", data);
        } else {
            result.put("code", 500);
            result.put("message", "保存失败，请重试");
        }
        return result;
    }
}