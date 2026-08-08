package com.bugsphere.bugsphere_backend.dto;

import com.bugsphere.bugsphere_backend.enums.Priority;
import com.bugsphere.bugsphere_backend.enums.Severity;
import lombok.Data;

@Data
public class UpdateBugRequest {

    private String title;

    private String description;

    private Priority priority;

    private Severity severity;

    private Long projectId;

}