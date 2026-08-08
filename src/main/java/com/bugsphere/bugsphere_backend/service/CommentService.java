package com.bugsphere.bugsphere_backend.service;

import com.bugsphere.bugsphere_backend.dto.AddCommentRequest;
import com.bugsphere.bugsphere_backend.dto.CommentResponse;

import java.util.List;

public interface CommentService {

    CommentResponse addComment(Long bugId, AddCommentRequest request);

    List<CommentResponse> getComments(Long bugId);

}