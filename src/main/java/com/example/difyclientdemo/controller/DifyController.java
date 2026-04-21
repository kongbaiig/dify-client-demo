package com.example.difyclientdemo.controller;

import com.example.difyclientdemo.dto.ConclusionResponse;
import com.example.difyclientdemo.service.DifyService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class DifyController {

    @Autowired
    private DifyService difyService;

    @Autowired
    private ObjectMapper objectMapper;

    @PostMapping("/extract")
    public Map<String, Object> extractInfo(@RequestBody Map<String, String> request) {
        String userInput = request.get("user_input"); // 前端传来的文本

        // 调用 Dify，传入前端定义的 key 和 value
        return difyService.sendToDify("user_input", userInput);
    }

    @PostMapping("/questionAndAnswer")
    public ConclusionResponse questionAndAnswer(@RequestBody Map<String, String> request) {
        String userQuery = request.get("user_query"); // 前端传来的文本

        // 调用 Dify，传入前端定义的 key 和 value，并转换为 DTO
        return objectMapper.convertValue(difyService.sendToDify("user_query", userQuery), ConclusionResponse.class);
    }
}