package com.bugsphere.bugsphere_backend.dto;

import com.bugsphere.bugsphere_backend.enums.BugStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BugHistoryResponse {

    private Long id;

    private BugStatus oldStatus;

    private BugStatus newStatus;

    private String changedBy;

    private LocalDateTime changedAt;
}