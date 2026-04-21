package com.example.difyclientdemo.repository;

import com.example.difyclientdemo.entity.AuditConclusion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AuditConclusionRepository extends JpaRepository<AuditConclusion, Long> {

    List<AuditConclusion> findByStatus(String status);

    List<AuditConclusion> findByScoreGreaterThan(Integer score);

    List<AuditConclusion> findByTaskId(String taskId);
}
