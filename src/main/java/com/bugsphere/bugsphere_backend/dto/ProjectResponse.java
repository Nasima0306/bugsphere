package com.bugsphere.bugsphere_backend.dto;

import com.bugsphere.bugsphere_backend.enums.ProjectStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectResponse {

    private Long id;

    private String projectName;

    private String description;

    private ProjectStatus status;

}