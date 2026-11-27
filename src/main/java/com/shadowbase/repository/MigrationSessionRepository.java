
package com.shadowbase.repository;

import com.shadowbase.entity.MigrationSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MigrationSessionRepository
        extends JpaRepository<MigrationSession, Long> {

    boolean existsBySessionNameIgnoreCase(String sessionName);
}
