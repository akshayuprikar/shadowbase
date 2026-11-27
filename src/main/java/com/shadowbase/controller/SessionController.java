
package com.shadowbase.controller;

import com.shadowbase.dto.SessionRequest;
import com.shadowbase.dto.SessionResponse;
import com.shadowbase.service.SessionService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {

    private final SessionService sessionService;

    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    // Create a new migration session
    @PostMapping
    public ResponseEntity<SessionResponse> createSession(
            @Valid @RequestBody SessionRequest request) {

        SessionResponse response = sessionService.createSession(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get all migration sessions
    @GetMapping
    public ResponseEntity<List<SessionResponse>> getAllSessions() {

        List<SessionResponse> sessions = sessionService.getAllSessions();

        return ResponseEntity.ok(sessions);
    }

    // Get migration session by ID
    @GetMapping("/{id}")
    public ResponseEntity<SessionResponse> getSessionById(
            @PathVariable Long id) {

        SessionResponse response = sessionService.getSessionById(id);

        return ResponseEntity.ok(response);
    }

    // Delete migration session by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSession(
            @PathVariable Long id) {

        sessionService.deleteSession(id);

        return ResponseEntity.noContent().build();
    }
}
