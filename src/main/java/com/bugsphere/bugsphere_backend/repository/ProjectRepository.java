package com.bugsphere.bugsphere_backend.repository;

import com.bugsphere.bugsphere_backend.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}