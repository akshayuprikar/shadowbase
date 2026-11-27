
package com.shadowbase.repository;

import com.shadowbase.entity.MigrationSession;
import com.shadowbase.enums.SessionStatus;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class MigrationSessionRepositoryTest {

    @Autowired
    private MigrationSessionRepository sessionRepository;

    @Test
    void saveSessionShouldPersistInDatabase() {

        MigrationSession session = new MigrationSession();

        session.setSessionName("Database Integration Test");
        session.setSourceDbName("test_source");
        session.setShadowDbName("test_shadow");
        session.setStatus(SessionStatus.RUNNING);

        MigrationSession savedSession =
                sessionRepository.save(session);

        assertNotNull(savedSession.getId());
        assertEquals(
                "Database Integration Test",
                savedSession.getSessionName()
        );
        assertEquals(
                SessionStatus.RUNNING,
                savedSession.getStatus()
        );
        assertNotNull(savedSession.getCreatedAt());
    }

    @Test
    void findSessionByIdShouldReturnSavedSession() {

        MigrationSession session = new MigrationSession();

        session.setSessionName("Find Session Test");
        session.setSourceDbName("find_source");
        session.setShadowDbName("find_shadow");
        session.setStatus(SessionStatus.RUNNING);

        MigrationSession saved =
                sessionRepository.save(session);

        Optional<MigrationSession> result =
                sessionRepository.findById(saved.getId());

        assertTrue(result.isPresent());
        assertEquals(
                "Find Session Test",
                result.get().getSessionName()
        );
    }

    @Test
    void existsBySessionNameShouldReturnTrue() {

        MigrationSession session = new MigrationSession();

        session.setSessionName("Duplicate Check Test");
        session.setSourceDbName("duplicate_source");
        session.setShadowDbName("duplicate_shadow");
        session.setStatus(SessionStatus.RUNNING);

        sessionRepository.save(session);

        boolean exists =
                sessionRepository.existsBySessionNameIgnoreCase(
                        "Duplicate Check Test"
                );

        assertTrue(exists);
    }

    @Test
    void deleteSessionShouldRemoveRecord() {

        MigrationSession session = new MigrationSession();

        session.setSessionName("Delete Session Test");
        session.setSourceDbName("delete_source");
        session.setShadowDbName("delete_shadow");
        session.setStatus(SessionStatus.RUNNING);

        MigrationSession saved =
                sessionRepository.save(session);

        Long sessionId = saved.getId();

        sessionRepository.deleteById(sessionId);

        Optional<MigrationSession> result =
                sessionRepository.findById(sessionId);

        assertFalse(result.isPresent());
    }
}
