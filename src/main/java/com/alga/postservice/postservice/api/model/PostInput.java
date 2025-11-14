package com.alga.postservice.postservice.api.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PostInput {
    @NotNull
    private String title;
    @NotBlank
    private String body;
    @NotNull
    private String author;
}
