package com.bugsphere.bugsphere_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddCommentRequest {

    private Long userId;
    private String comment;
}