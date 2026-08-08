package com.bugsphere.bugsphere_backend.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class CommentResponse {

    private Long id;
    private String comment;
    private String commentedBy;
    private LocalDateTime createdAt;
}