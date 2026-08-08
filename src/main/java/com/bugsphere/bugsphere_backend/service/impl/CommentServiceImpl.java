package com.bugsphere.bugsphere_backend.service.impl;

import com.bugsphere.bugsphere_backend.dto.AddCommentRequest;
import com.bugsphere.bugsphere_backend.dto.CommentResponse;
import com.bugsphere.bugsphere_backend.entity.Bug;
import com.bugsphere.bugsphere_backend.entity.BugComment;
import com.bugsphere.bugsphere_backend.entity.User;
import com.bugsphere.bugsphere_backend.exception.ResourceNotFoundException;
import com.bugsphere.bugsphere_backend.repository.BugCommentRepository;
import com.bugsphere.bugsphere_backend.repository.BugRepository;
import com.bugsphere.bugsphere_backend.repository.UserRepository;
import com.bugsphere.bugsphere_backend.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final BugRepository bugRepository;
    private final UserRepository userRepository;
    private final BugCommentRepository commentRepository;

    @Override
    public CommentResponse addComment(Long bugId, AddCommentRequest request) {

        Bug bug = bugRepository.findById(bugId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Bug not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        BugComment comment = BugComment.builder()
                .bug(bug)
                .user(user)
                .comment(request.getComment())
                .createdAt(LocalDateTime.now())
                .build();

        BugComment saved = commentRepository.save(comment);

        return CommentResponse.builder()
                .id(saved.getId())
                .comment(saved.getComment())
                .commentedBy(saved.getUser().getName())
                .createdAt(saved.getCreatedAt())
                .build();
    }

    @Override
    public List<CommentResponse> getComments(Long bugId) {

        return commentRepository.findByBugIdOrderByCreatedAtAsc(bugId)
                .stream()
                .map(comment -> CommentResponse.builder()
                        .id(comment.getId())
                        .comment(comment.getComment())
                        .commentedBy(comment.getUser().getName())
                        .createdAt(comment.getCreatedAt())
                        .build())
                .collect(Collectors.toList());
    }


}