package com.example.difyclientdemo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
public class ConclusionResponse {
    private Conclusion conclusion;

    @Data
    public static class Conclusion {
        private Meta meta;

        @JsonProperty("audit_result")
        private AuditResult auditResult;
    }

    @Data
    public static class Meta {
        @JsonProperty("original_query")
        private String originalQuery;

        @JsonProperty("researcher_raw_output")
        private String researcherRawOutput;
    }

    @Data
    public static class AuditResult {
        private String status;
        private Integer score;
        private String verdict;

        @JsonProperty("issues_found")
        private List<String> issuesFound;

        private String suggestions;
    }
}
