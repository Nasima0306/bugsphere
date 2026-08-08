package com.bugsphere.bugsphere_backend.dto;

import com.bugsphere.bugsphere_backend.enums.Priority;
import com.bugsphere.bugsphere_backend.enums.Severity;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateBugRequest {

    private String title;

    private String description;

    private Priority priority;

    private Severity severity;

    private Long projectId;
}