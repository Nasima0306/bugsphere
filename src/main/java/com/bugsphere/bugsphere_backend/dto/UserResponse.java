package com.bugsphere.bugsphere_backend.dto;

import com.bugsphere.bugsphere_backend.enums.RoleType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {

    private Long id;

    private String name;

    private String email;

    private RoleType role;

    private Boolean active;

}