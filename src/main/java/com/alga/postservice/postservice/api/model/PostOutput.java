package com.alga.postservice.postservice.api.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
public class PostOutput {
    private UUID id;
    private String title;
    private String body;
    private String author;
    private Long wordCount;
    private BigDecimal calculatedValue;
}
