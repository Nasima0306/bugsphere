package com.bugsphere.bugsphere_backend.service;

import com.bugsphere.bugsphere_backend.dto.BugHistoryResponse;
import com.bugsphere.bugsphere_backend.entity.Bug;
import com.bugsphere.bugsphere_backend.enums.BugStatus;

import java.util.List;

public interface BugHistoryService {

    void saveHistory(Bug bug,
                     BugStatus oldStatus,
                     BugStatus newStatus);

    List<BugHistoryResponse> getHistoryByBugId(Long bugId);
}