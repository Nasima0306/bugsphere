package com.bugsphere.bugsphere_backend.service.impl;

import com.bugsphere.bugsphere_backend.dto.*;
import com.bugsphere.bugsphere_backend.entity.Bug;
import com.bugsphere.bugsphere_backend.entity.Project;
import com.bugsphere.bugsphere_backend.entity.User;
import com.bugsphere.bugsphere_backend.enums.BugStatus;
import com.bugsphere.bugsphere_backend.exception.ResourceNotFoundException;
import com.bugsphere.bugsphere_backend.mapper.BugMapper;
import com.bugsphere.bugsphere_backend.repository.BugHistoryRepository;
import com.bugsphere.bugsphere_backend.repository.BugRepository;
import com.bugsphere.bugsphere_backend.repository.ProjectRepository;
import com.bugsphere.bugsphere_backend.repository.UserRepository;
import com.bugsphere.bugsphere_backend.service.BugHistoryService;
import com.bugsphere.bugsphere_backend.service.BugService;
import com.bugsphere.bugsphere_backend.service.EmailService;
import com.bugsphere.bugsphere_backend.service.FileUploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BugServiceImpl implements BugService {

    private final BugRepository bugRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final BugHistoryService bugHistoryService;
    private final EmailService emailService;
    private final FileUploadService fileUploadService;
    private final BugHistoryRepository bugHistoryRepository;

    @Override
    public BugResponse createBug(CreateBugRequest request) {

        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        Bug bug = Bug.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .priority(request.getPriority())
                .severity(request.getSeverity())
                .status(BugStatus.OPEN)
                .project(project)
                .createdAt(LocalDateTime.now())
                .build();

        Bug savedBug = bugRepository.save(bug);

        return BugMapper.toResponse(savedBug);
    }

    @Override
    public List<BugResponse> getAllBugs() {

        return bugRepository.findAll()
                .stream()
                .map(BugMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public BugResponse getBugById(Long id) {

        Bug bug = bugRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bug not found"));

        return BugMapper.toResponse(bug);
    }

    @Override
    public BugResponse assignBug(Long bugId, AssignBugRequest request) {

        Bug bug = bugRepository.findById(bugId)
                .orElseThrow(() -> new ResourceNotFoundException("Bug not found"));

        User developer = userRepository.findById(request.getDeveloperId())
                .orElseThrow(() -> new ResourceNotFoundException("Developer not found"));

        BugStatus oldStatus = bug.getStatus();

        bug.setAssignedTo(developer);
        bug.setStatus(BugStatus.ASSIGNED);

        Bug savedBug = bugRepository.save(bug);

        bugHistoryService.saveHistory(
                savedBug,
                oldStatus,
                BugStatus.ASSIGNED
        );

        // Send Email Notification
        emailService.sendBugAssignedEmail(
                developer.getEmail(),
                developer.getName(),
                savedBug.getTitle(),
                savedBug.getProject().getProjectName(),
                savedBug.getPriority().name(),
                savedBug.getSeverity().name()
        );

        return BugMapper.toResponse(savedBug);
    }

    @Override
    public BugResponse updateBugStatus(Long bugId,
                                       UpdateBugStatusRequest request) {

        Bug bug = bugRepository.findById(bugId)
                .orElseThrow(() -> new ResourceNotFoundException("Bug not found"));

        BugStatus oldStatus = bug.getStatus();

        bug.setStatus(request.getStatus());

        if (request.getStatus() == BugStatus.RESOLVED) {
            bug.setResolvedAt(LocalDateTime.now());
        }

        bug.setUpdatedAt(LocalDateTime.now());

        Bug savedBug = bugRepository.save(bug);

        bugHistoryService.saveHistory(
                savedBug,
                oldStatus,
                request.getStatus()
        );

        return BugMapper.toResponse(savedBug);
    }

    @Override
    public String uploadAttachment(Long bugId, MultipartFile file) throws Exception {

        Bug bug = bugRepository.findById(bugId)
                .orElseThrow(() -> new ResourceNotFoundException("Bug not found"));

        String fileName = fileUploadService.uploadFile(file);

        bug.setAttachment(fileName);

        bugRepository.save(bug);

        return "File uploaded successfully: " + fileName;
    }
    @Override
    public BugResponse updateBug(Long bugId, UpdateBugRequest request) {

        Bug bug = bugRepository.findById(bugId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Bug not found"));

        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Project not found"));

        bug.setTitle(request.getTitle());
        bug.setDescription(request.getDescription());
        bug.setPriority(request.getPriority());
        bug.setSeverity(request.getSeverity());
        bug.setProject(project);
        bug.setUpdatedAt(LocalDateTime.now());

        Bug updatedBug = bugRepository.save(bug);

        return BugMapper.toResponse(updatedBug);
    }

    @Override
    public void deleteBug(Long bugId) {

        Bug bug = bugRepository.findById(bugId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Bug not found"));

        if (bugHistoryRepository.existsByBugId(bugId)) {
            throw new RuntimeException(
                    "Cannot delete bug because it has history records.");
        }

        bugRepository.delete(bug);

    }
}