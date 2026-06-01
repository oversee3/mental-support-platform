package com.mental.support.controller;

import com.mental.support.dao.SessionMapper;
import com.mental.support.entity.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @Autowired
    private SessionMapper sessionMapper;

    @GetMapping("/hello")
    public Map<String, Object> hello() {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "匿名心理支持平台运行成功！");
        result.put("data", "欢迎使用情绪疏导平台");
        return result;
    }

    @GetMapping("/test-db")
    public List<Session> testDb() {
        return sessionMapper.findAll();
    }
}