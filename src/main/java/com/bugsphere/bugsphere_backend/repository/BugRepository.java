package com.bugsphere.bugsphere_backend.repository;

import com.bugsphere.bugsphere_backend.entity.Bug;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BugRepository extends JpaRepository<Bug, Long> {
    boolean existsByProjectId(Long projectId);
}