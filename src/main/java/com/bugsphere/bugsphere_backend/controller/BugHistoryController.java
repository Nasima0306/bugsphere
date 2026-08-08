package com.bugsphere.bugsphere_backend.controller;

import com.bugsphere.bugsphere_backend.dto.BugHistoryResponse;
import com.bugsphere.bugsphere_backend.service.BugHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/history")
@RequiredArgsConstructor
public class BugHistoryController {

    private final BugHistoryService bugHistoryService;

    @GetMapping("/{bugId}")
    public List<BugHistoryResponse> getHistory(@PathVariable Long bugId) {

        return bugHistoryService.getHistoryByBugId(bugId);
    }
}