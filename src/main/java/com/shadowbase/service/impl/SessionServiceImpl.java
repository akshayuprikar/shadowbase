
package com.shadowbase.service.impl;

import com.shadowbase.dto.SessionRequest;
import com.shadowbase.dto.SessionResponse;
import com.shadowbase.entity.MigrationSession;
import com.shadowbase.enums.SessionStatus;
import com.shadowbase.repository.MigrationSessionRepository;
import com.shadowbase.service.SessionService;
import com.shadowbase.exception.ResourceNotFoundException;
import com.shadowbase.exception.DuplicateResourceException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class SessionServiceImpl implements SessionService {

    private final MigrationSessionRepository sessionRepository;

    public SessionServiceImpl(MigrationSessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    @Override
    public SessionResponse createSession(SessionRequest request) {

        // Check duplicate session name
        if (sessionRepository.existsBySessionNameIgnoreCase(
                request.getSessionName().trim())) {

            throw new DuplicateResourceException(
                    "Session already exists with name: "
                            + request.getSessionName()
            );
        }

        MigrationSession session = new MigrationSession();

        session.setSessionName(request.getSessionName().trim());
        session.setSourceDbName(request.getSourceDbName().trim());
        session.setShadowDbName(request.getShadowDbName().trim());
        session.setStatus(SessionStatus.RUNNING);

        MigrationSession savedSession = sessionRepository.save(session);

        return mapToResponse(savedSession);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SessionResponse> getAllSessions() {

        return sessionRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SessionResponse getSessionById(Long id) {

        MigrationSession session = sessionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Migration session not found with id: " + id));

        return mapToResponse(session);
    }


    @Override
    public void deleteSession(Long id) {

        MigrationSession session = sessionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Migration session not found with id: " + id));

        sessionRepository.delete(session);
    }

    private SessionResponse mapToResponse(MigrationSession session) {

        return new SessionResponse(
                session.getId(),
                session.getSessionName(),
                session.getSourceDbName(),
                session.getShadowDbName(),
                session.getStatus(),
                session.getCreatedAt()
        );
    }
}

