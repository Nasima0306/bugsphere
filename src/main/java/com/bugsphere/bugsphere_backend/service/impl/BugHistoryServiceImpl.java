package com.bugsphere.bugsphere_backend.service.impl;

import com.bugsphere.bugsphere_backend.dto.BugHistoryResponse;
import com.bugsphere.bugsphere_backend.entity.Bug;
import com.bugsphere.bugsphere_backend.entity.BugHistory;
import com.bugsphere.bugsphere_backend.enums.BugStatus;
import com.bugsphere.bugsphere_backend.exception.ResourceNotFoundException;
import com.bugsphere.bugsphere_backend.mapper.BugHistoryMapper;
import com.bugsphere.bugsphere_backend.repository.BugHistoryRepository;
import com.bugsphere.bugsphere_backend.service.BugHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BugHistoryServiceImpl implements BugHistoryService {

    private final BugHistoryRepository bugHistoryRepository;



    @Override
    public void saveHistory(Bug bug,
                            BugStatus oldStatus,
                            BugStatus newStatus) {

        System.out.println("===== saveHistory() called =====");

        BugHistory history = BugHistory.builder()
                .bug(bug)
                .oldStatus(oldStatus)
                .newStatus(newStatus)
                .changedBy(null)
                .changedAt(LocalDateTime.now())
                .build();

        bugHistoryRepository.save(history);

        System.out.println("===== History Saved =====");
    }
    @Override
    public List<BugHistoryResponse> getHistoryByBugId(Long bugId) {

        return bugHistoryRepository
                .findByBug_IdOrderByChangedAtAsc(bugId)
                .stream()
                .map(BugHistoryMapper::toResponse)
                .toList();
    }

}