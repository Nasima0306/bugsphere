package com.bugsphere.bugsphere_backend.mapper;

import com.bugsphere.bugsphere_backend.dto.BugHistoryResponse;
import com.bugsphere.bugsphere_backend.entity.BugHistory;

public class BugHistoryMapper {

    private BugHistoryMapper() {
    }

    public static BugHistoryResponse toResponse(BugHistory history) {

        return BugHistoryResponse.builder()
                .id(history.getId())
                .oldStatus(history.getOldStatus())
                .newStatus(history.getNewStatus())
                .changedBy(
                        history.getChangedBy() != null
                                ? history.getChangedBy().getName()
                                : "SYSTEM"
                )
                .changedAt(history.getChangedAt())
                .build();
    }
}