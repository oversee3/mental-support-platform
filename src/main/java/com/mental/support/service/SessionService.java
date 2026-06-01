package com.mental.support.service;

import com.mental.support.entity.Session;
import java.util.Map;

public interface SessionService {

    // 创建新会话
    Map<String, Object> createSession();

    // 获取会话信息
    Session getSession(String sessionId);

    // 结束会话
    boolean endSession(String sessionId);
}