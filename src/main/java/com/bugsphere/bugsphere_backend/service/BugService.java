package com.bugsphere.bugsphere_backend.service;

import com.bugsphere.bugsphere_backend.dto.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface BugService {

    BugResponse createBug(CreateBugRequest request);

    List<BugResponse> getAllBugs();

    BugResponse getBugById(Long id);

    BugResponse assignBug(Long bugId, AssignBugRequest request);

    BugResponse updateBugStatus(Long bugId,
                                UpdateBugStatusRequest request);

    String uploadAttachment(Long bugId,
                            MultipartFile file) throws Exception;

    BugResponse updateBug(Long bugId, UpdateBugRequest request);
    void deleteBug(Long bugId);

}