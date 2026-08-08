package com.bugsphere.bugsphere_backend.controller;

import com.bugsphere.bugsphere_backend.dto.*;
import com.bugsphere.bugsphere_backend.service.BugService;
import com.bugsphere.bugsphere_backend.service.FileUploadService;
import org.springframework.core.io.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("/api/bugs")
@RequiredArgsConstructor
public class BugController {

    private final BugService bugService;
    private final FileUploadService fileUploadService;

    @PostMapping
    public BugResponse createBug(@RequestBody CreateBugRequest request) {
        return bugService.createBug(request);
    }

    @GetMapping
    public List<BugResponse> getAllBugs() {
        return bugService.getAllBugs();
    }

    @GetMapping("/{id}")
    public BugResponse getBugById(@PathVariable Long id) {
        return bugService.getBugById(id);
    }
    @PutMapping("/{bugId}/assign")
    public BugResponse assignBug(@PathVariable Long bugId,
                                 @RequestBody AssignBugRequest request) {

        return bugService.assignBug(bugId, request);
    }
    @PutMapping("/{bugId}/status")
    public BugResponse updateBugStatus(
            @PathVariable Long bugId,
            @RequestBody UpdateBugStatusRequest request) {

        return bugService.updateBugStatus(bugId, request);
    }
    @PostMapping("/{bugId}/upload")
    public String uploadAttachment(
            @PathVariable Long bugId,
            @RequestParam("file") MultipartFile file) throws Exception {

        return bugService.uploadAttachment(bugId, file);
    }
    @PutMapping("/{bugId}")
    public BugResponse updateBug(
            @PathVariable Long bugId,
            @RequestBody UpdateBugRequest request) {

        return bugService.updateBug(bugId, request);

    }
    @DeleteMapping("/{bugId}")
    public String deleteBug(@PathVariable Long bugId) {

        bugService.deleteBug(bugId);

        return "Bug deleted successfully";

    }

    @GetMapping("/attachments/{fileName:.+}")
    public ResponseEntity<Resource> viewAttachment(
            @PathVariable String fileName) throws Exception {

        Resource resource = fileUploadService.loadFile(fileName);

        String contentType = Files.probeContentType(
                Paths.get("uploads").resolve(fileName));

        if (contentType == null) {
            contentType = "application/octet-stream";
        }

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .body(resource);
    }
}