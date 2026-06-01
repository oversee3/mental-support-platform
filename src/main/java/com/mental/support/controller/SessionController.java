package com.mental.support.controller;

import com.mental.support.entity.Session;
import com.mental.support.service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/session")
public class SessionController {

    @Autowired
    private SessionService sessionService;

    // 创建新会话
    @PostMapping("/create")
    public Map<String, Object> createSession() {
        return sessionService.createSession();
    }

    // 获取会话信息
    @GetMapping("/{sessionId}")
    public Session getSession(@PathVariable String sessionId) {
        return sessionService.getSession(sessionId);
    }

    // 结束会话
    @PostMapping("/end/{sessionId}")
    public Map<String, Object> endSession(@PathVariable String sessionId) {
        boolean success = sessionService.endSession(sessionId);
        Map<String, Object> result = new HashMap<>();
        if (success) {
            result.put("code", 200);
            result.put("message", "会话已结束");
        } else {
            result.put("code", 404);
            result.put("message", "会话不存在或已结束");
        }
        return result;
    }

}