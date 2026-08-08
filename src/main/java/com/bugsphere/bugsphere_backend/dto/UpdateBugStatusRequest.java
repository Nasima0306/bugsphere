package com.bugsphere.bugsphere_backend.dto;

import com.bugsphere.bugsphere_backend.enums.BugStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateBugStatusRequest {

    private BugStatus status;

}