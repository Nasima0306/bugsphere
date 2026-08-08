package com.bugsphere.bugsphere_backend.repository;

import com.bugsphere.bugsphere_backend.entity.BugComment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BugCommentRepository extends JpaRepository<BugComment, Long> {

    List<BugComment> findByBugIdOrderByCreatedAtAsc(Long bugId);

}