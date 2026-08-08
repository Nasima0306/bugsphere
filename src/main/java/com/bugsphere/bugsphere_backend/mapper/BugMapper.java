package com.bugsphere.bugsphere_backend.mapper;

import com.bugsphere.bugsphere_backend.dto.BugResponse;
import com.bugsphere.bugsphere_backend.entity.Bug;

public class BugMapper {

    private BugMapper() {
    }

    public static BugResponse toResponse(Bug bug) {

        return BugResponse.builder()
                .id(bug.getId())
                .title(bug.getTitle())
                .description(bug.getDescription())
                .priority(bug.getPriority())
                .severity(bug.getSeverity())
                .status(bug.getStatus())
                .projectName(bug.getProject().getProjectName())
                .reportedBy(
                        bug.getReportedBy() != null ?
                                bug.getReportedBy().getName() : null
                )
                .assignedTo(
                        bug.getAssignedTo() != null ?
                                bug.getAssignedTo().getName() : null
                )
                .attachment(bug.getAttachment())
                .build();
    }

}