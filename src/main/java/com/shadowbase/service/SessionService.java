
package com.shadowbase.service;

import com.shadowbase.dto.SessionRequest;
import com.shadowbase.dto.SessionResponse;

import java.util.List;

public interface SessionService {

    SessionResponse createSession(SessionRequest request);

    List<SessionResponse> getAllSessions();

    SessionResponse getSessionById(Long id);

    void deleteSession(Long id);
}
