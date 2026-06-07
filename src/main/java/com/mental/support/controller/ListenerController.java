package com.mental.support.controller;

import com.mental.support.dao.ListenerMapper;
import com.mental.support.entity.Listener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/listener")
public class ListenerController {

    @Autowired
    private ListenerMapper listenerMapper;

    @GetMapping("/{listenerId}")
    public Listener getListener(@PathVariable String listenerId) {
        return listenerMapper.findByListenerId(listenerId);
    }
}