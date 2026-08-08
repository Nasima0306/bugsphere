package com.bugsphere.bugsphere_backend.service;

import com.bugsphere.bugsphere_backend.dto.CreateProjectRequest;
import com.bugsphere.bugsphere_backend.dto.ProjectResponse;

import java.util.List;

public interface ProjectService {

    ProjectResponse createProject(CreateProjectRequest request);

    List<ProjectResponse> getAllProjects();

    ProjectResponse getProjectById(Long id);
    ProjectResponse updateProject(Long id, CreateProjectRequest request);

    void deleteProject(Long id);
}