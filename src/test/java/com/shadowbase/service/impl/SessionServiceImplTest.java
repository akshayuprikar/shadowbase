
package com.shadowbase.service.impl;

import com.shadowbase.dto.SessionRequest;
import com.shadowbase.dto.SessionResponse;
import com.shadowbase.entity.MigrationSession;
import com.shadowbase.enums.SessionStatus;
import com.shadowbase.exception.DuplicateResourceException;
import com.shadowbase.exception.ResourceNotFoundException;
import com.shadowbase.repository.MigrationSessionRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SessionServiceImplTest {

    @Mock
    private MigrationSessionRepository sessionRepository;

    @InjectMocks
    private SessionServiceImpl sessionService;

    private SessionRequest request;
    private MigrationSession session;

    @BeforeEach
    void setUp() {

        request = new SessionRequest(
                "Customer Migration",
                "customer_source",
                "customer_shadow"
        );

        session = new MigrationSession();
        session.setId(1L);
        session.setSessionName("Customer Migration");
        session.setSourceDbName("customer_source");
        session.setShadowDbName("customer_shadow");
        session.setStatus(SessionStatus.RUNNING);
        session.setCreatedAt(LocalDateTime.now());
    }

    @Test
    void createSessionSuccessfully() {

        when(sessionRepository.existsBySessionNameIgnoreCase(
                "Customer Migration")).thenReturn(false);

        when(sessionRepository.save(any(MigrationSession.class)))
                .thenReturn(session);

        SessionResponse response = sessionService.createSession(request);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Customer Migration", response.getSessionName());
        assertEquals(SessionStatus.RUNNING, response.getStatus());

        verify(sessionRepository).save(any(MigrationSession.class));
    }

    @Test
    void createSessionWithDuplicateNameThrowsException() {

        when(sessionRepository.existsBySessionNameIgnoreCase(
                "Customer Migration")).thenReturn(true);

        assertThrows(
                DuplicateResourceException.class,
                () -> sessionService.createSession(request)
        );

        verify(sessionRepository, never()).save(any(MigrationSession.class));
    }

    @Test
    void getAllSessionsSuccessfully() {

        when(sessionRepository.findAll()).thenReturn(List.of(session));

        List<SessionResponse> responses = sessionService.getAllSessions();

        assertEquals(1, responses.size());
        assertEquals("Customer Migration", responses.get(0).getSessionName());

        verify(sessionRepository).findAll();
    }

    @Test
    void getSessionByIdSuccessfully() {

        when(sessionRepository.findById(1L))
                .thenReturn(Optional.of(session));

        SessionResponse response = sessionService.getSessionById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Customer Migration", response.getSessionName());
    }

    @Test
    void getSessionByIdWhenNotFoundThrowsException() {

        when(sessionRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> sessionService.getSessionById(100L)
        );
    }

    @Test
    void deleteSessionSuccessfully() {

        when(sessionRepository.findById(1L))
                .thenReturn(Optional.of(session));

        sessionService.deleteSession(1L);

        verify(sessionRepository).delete(session);
    }
}
