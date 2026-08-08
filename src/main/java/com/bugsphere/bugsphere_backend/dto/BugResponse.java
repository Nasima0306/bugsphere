package com.bugsphere.bugsphere_backend.dto;

import com.bugsphere.bugsphere_backend.enums.BugStatus;
import com.bugsphere.bugsphere_backend.enums.Priority;
import com.bugsphere.bugsphere_backend.enums.Severity;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BugResponse {

    private Long id;

    private String title;

    private String description;

    private Priority priority;

    private Severity severity;

    private BugStatus status;

    private String projectName;

    private String reportedBy;

    private String assignedTo;
    private String attachment;
}