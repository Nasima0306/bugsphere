package com.bugsphere.bugsphere_backend.entity;

import com.bugsphere.bugsphere_backend.enums.BugStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "bug_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BugHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bug_id", nullable = false)
    private Bug bug;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BugStatus oldStatus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BugStatus newStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "changed_by")
    private User changedBy;

    private LocalDateTime changedAt;
}