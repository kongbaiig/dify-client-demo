package com.example.difyclientdemo.service;

import com.example.difyclientdemo.entity.AuditConclusion;
import com.example.difyclientdemo.repository.AuditConclusionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class AuditConclusionService {

    @Autowired
    private AuditConclusionRepository repository;

    /**
     * 保存结论记录
     */
    public AuditConclusion saveConclusion(String taskId, Map<String, Object> responseData) {
        AuditConclusion conclusion = new AuditConclusion();
        conclusion.setTaskId(taskId);
        conclusion.setResponseData(responseData);

        // 从 responseData 中提取 status 和 score
        if (responseData.containsKey("conclusion")) {
            Map<String, Object> conclusionData = (Map<String, Object>) responseData.get("conclusion");
            if (conclusionData != null && conclusionData.containsKey("audit_result")) {
                Map<String, Object> auditResult = (Map<String, Object>) conclusionData.get("audit_result");
                if (auditResult != null) {
                    conclusion.setStatus((String) auditResult.get("status"));
                    Object scoreObj = auditResult.get("score");
                    if (scoreObj instanceof Number) {
                        conclusion.setScore(((Number) scoreObj).intValue());
                    }
                }
            }
        }

        return repository.save(conclusion);
    }

    /**
     * 根据ID查询
     */
    public Optional<AuditConclusion> findById(Long id) {
        return repository.findById(id);
    }

    /**
     * 根据任务ID查询
     */
    public List<AuditConclusion> findByTaskId(String taskId) {
        return repository.findByTaskId(taskId);
    }

    /**
     * 根据状态查询
     */
    public List<AuditConclusion> findByStatus(String status) {
        return repository.findByStatus(status);
    }

    /**
     * 查询所有记录
     */
    public List<AuditConclusion> findAll() {
        return repository.findAll();
    }
}
