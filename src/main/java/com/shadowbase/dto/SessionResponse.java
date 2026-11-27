
package com.shadowbase.dto;

import com.shadowbase.enums.SessionStatus;
import java.time.LocalDateTime;

public class SessionResponse {

    private Long id;
    private String sessionName;
    private String sourceDbName;
    private String shadowDbName;
    private SessionStatus status;
    private LocalDateTime createdAt;

    public SessionResponse() {
    }

    public SessionResponse(
            Long id,
            String sessionName,
            String sourceDbName,
            String shadowDbName,
            SessionStatus status,
            LocalDateTime createdAt) {

        this.id = id;
        this.sessionName = sessionName;
        this.sourceDbName = sourceDbName;
        this.shadowDbName = shadowDbName;
        this.status = status;
        this.createdAt = createdAt;
    }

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
