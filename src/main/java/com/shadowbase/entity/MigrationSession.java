package com.shadowbase.entity;


import com.shadowbase.enums.SessionStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "migration_session")
public class MigrationSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "session_name", nullable = false, length = 150)
    private String sessionName;

    @Column(name = "source_db_name", nullable = false, length = 100)
    private String sourceDbName;

    @Column(name = "shadow_db_name", nullable = false, length = 100)
    private String shadowDbName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private SessionStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Default constructor required by JPA
    public MigrationSession() {
    }

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();

        if (this.status == null) {
            this.status = SessionStatus.RUNNING;
        }
    }

    // constructor

    public MigrationSession(Long id, String sessionName, String sourceDbName, String shadowDbName, SessionStatus status,
                            LocalDateTime createdAt) {
        this.id = id;
        this.sessionName = sessionName;
        this.sourceDbName = sourceDbName;
        this.shadowDbName = shadowDbName;
        this.status = status;
        this.createdAt = createdAt;
    }


    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSessionName() {
        return sessionName;
    }

    public void setSessionName(String sessionName) {
        this.sessionName = sessionName;
    }

    public String getSourceDbName() {
        return sourceDbName;
    }

    public void setSourceDbName(String sourceDbName) {
        this.sourceDbName = sourceDbName;
    }

    public String getShadowDbName() {
        return shadowDbName;
    }

    public void setShadowDbName(String shadowDbName) {
        this.shadowDbName = shadowDbName;
    }

    public SessionStatus getStatus() {
        return status;
    }

    public void setStatus(SessionStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}



