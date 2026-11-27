
package com.shadowbase.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

public class SessionRequest {

    @NotBlank(message = "Session name is required")
    @Size(max = 150, message = "Session name cannot exceed 150 characters")
    private String sessionName;

    @NotBlank(message = "Source database name is required")
    @Size(max = 100, message = "Source database name cannot exceed 100 characters")
    @Pattern(
            regexp = "^[a-zA-Z][a-zA-Z0-9_]*$",
            message = "Source database name must start with a letter and contain only letters, numbers, and underscores"
    )
    private String sourceDbName;

    @NotBlank(message = "Shadow database name is required")
    @Size(max = 100, message = "Shadow database name cannot exceed 100 characters")
    @Pattern(
            regexp = "^[a-zA-Z][a-zA-Z0-9_]*$",
            message = "Shadow database name must start with a letter and contain only letters, numbers, and underscores"
    )
    private String shadowDbName;

    public SessionRequest() {
    }

    public SessionRequest(String sessionName, String sourceDbName, String shadowDbName) {
        this.sessionName = sessionName;
        this.sourceDbName = sourceDbName;
        this.shadowDbName = shadowDbName;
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
}
