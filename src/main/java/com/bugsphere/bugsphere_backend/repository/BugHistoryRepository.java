package com.bugsphere.bugsphere_backend.repository;

import com.bugsphere.bugsphere_backend.entity.BugHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BugHistoryRepository extends JpaRepository<BugHistory, Long> {

    List<BugHistory> findByBug_IdOrderByChangedAtAsc(Long bugId);
    boolean existsByBugId(Long bugId);

}