package com.bugsphere.bugsphere_backend.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateProjectRequest {

    private String projectName;

    private String description;

}