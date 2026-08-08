package com.bugsphere.bugsphere_backend.service.impl;

import com.bugsphere.bugsphere_backend.dto.CreateProjectRequest;
import com.bugsphere.bugsphere_backend.dto.ProjectResponse;
import com.bugsphere.bugsphere_backend.entity.Project;
import com.bugsphere.bugsphere_backend.enums.ProjectStatus;
import com.bugsphere.bugsphere_backend.mapper.ProjectMapper;
import com.bugsphere.bugsphere_backend.repository.BugRepository;
import com.bugsphere.bugsphere_backend.repository.ProjectRepository;
import com.bugsphere.bugsphere_backend.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final BugRepository bugRepository;

    @Override
    public ProjectResponse createProject(CreateProjectRequest request) {

        Project project = Project.builder()
                .projectName(request.getProjectName())
                .description(request.getDescription())
                .status(ProjectStatus.ACTIVE)
                .createdAt(LocalDateTime.now())
                .build();

        Project savedProject = projectRepository.save(project);

        return ProjectMapper.toResponse(savedProject);
    }

    @Override
    public List<ProjectResponse> getAllProjects() {

        return projectRepository.findAll()
                .stream()
                .map(ProjectMapper::toResponse)
                .collect(Collectors.toList());
    }
    @Override
    public ProjectResponse getProjectById(Long id) {

        Project project = projectRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Project not found"));

        return ProjectMapper.toResponse(project);

    }
    @Override
    public ProjectResponse updateProject(Long id, CreateProjectRequest request) {

        Project project = projectRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Project not found"));

        project.setProjectName(request.getProjectName());
        project.setDescription(request.getDescription());
        project.setUpdatedAt(LocalDateTime.now());

        Project updatedProject = projectRepository.save(project);

        return ProjectMapper.toResponse(updatedProject);

    }
    @Override
    public void deleteProject(Long id) {

        Project project = projectRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Project not found"));

        if (bugRepository.existsByProjectId(id)) {
            throw new RuntimeException(
                    "Cannot delete project because it has associated bugs.");
        }

        projectRepository.delete(project);

    }

}