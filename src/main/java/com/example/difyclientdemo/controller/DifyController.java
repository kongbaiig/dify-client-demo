package com.example.difyclientdemo.controller;

import com.example.difyclientdemo.dto.ConclusionResponse;
import com.example.difyclientdemo.entity.AuditConclusion;
import com.example.difyclientdemo.service.AuditConclusionService;
import com.example.difyclientdemo.service.DifyService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class DifyController {

    @Autowired
    private DifyService difyService;

    @Autowired
    private AuditConclusionService auditConclusionService;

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

    // ==================== 审计结论数据库操作 ====================

    /**
     * 保存审计结论到数据库
     */
    @PostMapping("/conclusion/save")
    public AuditConclusion saveConclusion(@RequestBody Map<String, Object> request) {
        String taskId = (String) request.get("taskId");
        Map<String, Object> responseData = (Map<String, Object>) request.get("responseData");
        return auditConclusionService.saveConclusion(taskId, responseData);
    }

    /**
     * 根据ID查询审计结论
     */
    @GetMapping("/conclusion/{id}")
    public AuditConclusion getConclusionById(@PathVariable Long id) {
        return auditConclusionService.findById(id).orElse(null);
    }

    /**
     * 根据任务ID查询审计结论
     */
    @GetMapping("/conclusion/task/{taskId}")
    public List<AuditConclusion> getConclusionByTaskId(@PathVariable String taskId) {
        return auditConclusionService.findByTaskId(taskId);
    }

    /**
     * 根据状态查询审计结论
     */
    @GetMapping("/conclusion/status/{status}")
    public List<AuditConclusion> getConclusionByStatus(@PathVariable String status) {
        return auditConclusionService.findByStatus(status);
    }

    /**
     * 查询所有审计结论
     */
    @GetMapping("/conclusion/list")
    public List<AuditConclusion> getAllConclusions() {
        return auditConclusionService.findAll();
    }
}