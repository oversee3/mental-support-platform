package com.mental.support.service.impl;

import com.mental.support.dao.SessionMapper;
import com.mental.support.entity.Session;
import com.mental.support.service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class SessionServiceImpl implements SessionService {

    @Autowired
    private SessionMapper sessionMapper;

    @Override
    public Map<String, Object> createSession() {
        Map<String, Object> result = new HashMap<>();

        try {
            // 生成唯一的 sessionId 和 openId
            // 改成固定16位
            String sessionId = UUID.randomUUID().toString().replace("-", "").substring(0, 16);
            String openId = "user_" + UUID.randomUUID().toString().replace("-", "").substring(0, 8);

            // 创建会话对象
            // 在 createSession 方法中
            Session session = new Session();
            session.setSessionId(sessionId);
            session.setOpenId(openId);
            session.setIsActive(true);  // 明确设置为 true，不要省略
            session.setCreatedAt(LocalDateTime.now());

            // 保存到数据库
            int rows = sessionMapper.insert(session);

            if (rows > 0) {
                result.put("code", 200);
                result.put("message", "会话创建成功");
                result.put("data", Map.of(
                        "sessionId", sessionId,
                        "openId", openId,
                        "createdAt", LocalDateTime.now()
                ));
            } else {
                result.put("code", 500);
                result.put("message", "会话创建失败");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "系统错误：" + e.getMessage());
        }

        return result;
    }

    @Override
    public Session getSession(String sessionId) {
        return sessionMapper.findBySessionId(sessionId);
    }

    @Override
    public boolean endSession(String sessionId) {
        try {
            Session session = sessionMapper.findBySessionId(sessionId);
            // 增加空值判断：如果 session 存在且 (isActive 为 null 或 isActive 为 true)
            if (session != null && (session.getIsActive() == null || session.getIsActive())) {
                session.setIsActive(false);
                session.setEndedAt(LocalDateTime.now());
                int rows = sessionMapper.updateStatus(session);
                return rows > 0;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


}