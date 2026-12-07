package com.acme.center.platform.shared.plasma.infrastructure.persistence.jpa.repositories.plasma.infrastructure.persistence.jpa.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Physical control table used for idempotent quench mitigation event consumption.
 *
 * @author u202116018
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "processed_mitigation_logs")
public class ProcessedMitigationLogPersistenceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "job_id", nullable = false, unique = true)
    private Long jobId;

    @Column(name = "magnet_node_id", nullable = false)
    private Long magnetNodeId;

    @Column(name = "processed_at", nullable = false)
    private LocalDateTime processedAt;

    public ProcessedMitigationLogPersistenceEntity(Long jobId, Long magnetNodeId, LocalDateTime processedAt) {
        this.jobId = jobId;
        this.magnetNodeId = magnetNodeId;
        this.processedAt = processedAt;
    }
}
