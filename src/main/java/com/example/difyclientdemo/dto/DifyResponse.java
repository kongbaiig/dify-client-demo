package com.example.difyclientdemo.dto;

import lombok.Data;
import java.util.Map;

@Data
public class DifyResponse {
    private String id;
    private String workflow_run_id;
    private String status;
    private DataWrapper data;

    @Data
    public static class DataWrapper {
        private String id;
        private String workflow_id;
        private String status;
        private Map<String, Object> outputs; // 这里接收 outputs 对象
    }
}