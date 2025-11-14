package com.alga.postservice.postservice.api.model;

import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Getter
@Builder
public class PostProcessingInput {
    UUID postId;
    String postBody;
}
