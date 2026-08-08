package com.bugsphere.bugsphere_backend.controller;

import com.bugsphere.bugsphere_backend.dto.AddCommentRequest;
import com.bugsphere.bugsphere_backend.dto.CommentResponse;
import com.bugsphere.bugsphere_backend.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/{bugId}")
    public CommentResponse addComment(
            @PathVariable Long bugId,
            @RequestBody AddCommentRequest request) {

        return commentService.addComment(bugId, request);
    }

    @GetMapping("/{bugId}")
    public List<CommentResponse> getComments(
            @PathVariable Long bugId) {

        return commentService.getComments(bugId);
    }
}