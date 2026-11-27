
package com.shadowbase.controller;

//import com.fasterxml.jackson.databind.ObjectMapper;
import com.shadowbase.dto.SessionRequest;
import com.shadowbase.dto.SessionResponse;
import com.shadowbase.enums.SessionStatus;
import com.shadowbase.exception.DuplicateResourceException;
import com.shadowbase.exception.GlobalExceptionHandler;
import com.shadowbase.exception.ResourceNotFoundException;
import com.shadowbase.service.SessionService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class SessionControllerTest {

    @Mock
    private SessionService sessionService;

    @InjectMocks
    private SessionController sessionController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    private SessionResponse sessionResponse;

    @BeforeEach
    void setUp() {
        LocalValidatorFactoryBean validator =
                new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();

        mockMvc = MockMvcBuilders
                .standaloneSetup(sessionController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .build();

        objectMapper = new ObjectMapper();

        sessionResponse = new SessionResponse(
                1L,
                "Customer Schema Migration",
                "customer_source",
                "customer_shadow",
                SessionStatus.RUNNING,
                LocalDateTime.now()
        );
    }

    @Test
    void createSessionShouldReturn201() throws Exception {

        SessionRequest request = new SessionRequest(
                "Customer Schema Migration",
                "customer_source",
                "customer_shadow"
        );

        when(sessionService.createSession(any(SessionRequest.class)))
                .thenReturn(sessionResponse);

        mockMvc.perform(post("/api/sessions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.sessionName")
                        .value("Customer Schema Migration"))
                .andExpect(jsonPath("$.status").value("RUNNING"));
    }

    @Test
    void getAllSessionsShouldReturn200() throws Exception {

        when(sessionService.getAllSessions())
                .thenReturn(List.of(sessionResponse));

        mockMvc.perform(get("/api/sessions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].sessionName")
                        .value("Customer Schema Migration"));
    }

    @Test
    void getSessionByIdShouldReturn200() throws Exception {

        when(sessionService.getSessionById(1L))
                .thenReturn(sessionResponse);

        mockMvc.perform(get("/api/sessions/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("RUNNING"));
    }

    @Test
    void getSessionByIdWhenMissingShouldReturn404() throws Exception {

        when(sessionService.getSessionById(100L))
                .thenThrow(new ResourceNotFoundException(
                        "Session not found with id: 100"));

        mockMvc.perform(get("/api/sessions/100"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message")
                        .value("Session not found with id: 100"));
    }

    @Test
    void deleteSessionShouldReturn204() throws Exception {

        mockMvc.perform(delete("/api/sessions/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void createSessionWithInvalidDataShouldReturn400() throws Exception {

        String invalidRequest = """
                {
                    "sessionName": "",
                    "sourceDbName": "",
                    "shadowDbName": ""
                }
                """;

        mockMvc.perform(post("/api/sessions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidRequest))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createDuplicateSessionShouldReturn409() throws Exception {

        SessionRequest request = new SessionRequest(
                "Customer Schema Migration",
                "customer_source",
                "customer_shadow"
        );

        doThrow(new DuplicateResourceException(
                "Session name already exists"))
                .when(sessionService)
                .createSession(any(SessionRequest.class));

        mockMvc.perform(post("/api/sessions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message")
                        .value("Session name already exists"));
    }
}
