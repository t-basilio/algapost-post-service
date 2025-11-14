package com.alga.postservice.postservice.api.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
public class PostProcessingData {
    UUID postId;
    Long wordCount;
    BigDecimal calculatedValue;
}
