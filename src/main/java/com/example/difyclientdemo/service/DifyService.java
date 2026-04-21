package com.example.difyclientdemo.service;

import com.example.difyclientdemo.dto.DifyResponse;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class DifyService {

    private final WebClient webClient;

    // 注入配置
    @Value("${spring.ai.openai.base-url}")
    private String baseUrl;

    @Value("${spring.ai.openai.api-key}")
    private String apiKey;

    // 这里的 URL 取决于你用的是哪种 Dify 接口 (Workflow Run 或 Chat Message)
    // 假设你用的是工作流运行接口
    private static final String WORKFLOW_RUN_URL = "/workflows/61796d3f-ce21-4124-8a0a-88b03cc3daab/run";
//    private static final String WORKFLOW_RUN_URL = "/workflows/cbaac096-d9a8-48f9-8882-ea75b5643d99/run";

    public DifyService() {
        // 初始化 WebClient
        this.webClient = WebClient.builder().build();
    }

    public Map<String,Object> sendToDify(String inputKey, String inputValue) {
        // 构造请求体 (Dify 工作流运行接口通常需要 inputs 字段)
        Map<String, Object> requestBody = Map.of(
                "inputs", Map.of(inputKey, inputValue),
                "response_mode", "blocking",// 同步模式，等待结果
                "user", "postman_test_user" // 同步模式，等待结果
        );


        DifyResponse response = webClient.post()
                .uri(baseUrl + WORKFLOW_RUN_URL)
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(DifyResponse.class)
                .block(); // 阻塞式调用，简单演示用

        if (response != null && "succeeded".equals(response.getData().getStatus())) {
            // 返回 outputs 里的内容
            return response.getData().getOutputs();
        } else {
            throw new RuntimeException("Dify 调用失败: " + (response != null ? response.getData().getStatus() : "未知错误"));
        }
    }
}