package com.bugsphere.bugsphere_backend.controller;

import com.bugsphere.bugsphere_backend.dto.CreateProjectRequest;
import com.bugsphere.bugsphere_backend.dto.ProjectResponse;
import com.bugsphere.bugsphere_backend.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public ProjectResponse createProject(@RequestBody CreateProjectRequest request) {
        return projectService.createProject(request);
    }

    @GetMapping
    public List<ProjectResponse> getAllProjects() {
        return projectService.getAllProjects();
    }
    @GetMapping("/{id}")
    public ProjectResponse getProjectById(@PathVariable Long id) {

        return projectService.getProjectById(id);

    }
    @PutMapping("/{id}")
    public ProjectResponse updateProject(
            @PathVariable Long id,
            @RequestBody CreateProjectRequest request) {

        return projectService.updateProject(id, request);

    }
    @DeleteMapping("/{id}")
    public String deleteProject(@PathVariable Long id) {

        projectService.deleteProject(id);

        return "Project deleted successfully";

    }
}