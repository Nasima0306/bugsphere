package com.bugsphere.bugsphere_backend.mapper;

import com.bugsphere.bugsphere_backend.dto.ProjectResponse;
import com.bugsphere.bugsphere_backend.entity.Project;

public class ProjectMapper {

    private ProjectMapper() {
    }

    public static ProjectResponse toResponse(Project project) {

        return ProjectResponse.builder()
                .id(project.getId())
                .projectName(project.getProjectName())
                .description(project.getDescription())
                .status(project.getStatus())
                .build();
    }
}