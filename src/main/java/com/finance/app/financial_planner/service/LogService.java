package com.finance.app.financial_planner.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class LogService {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public void traceLog(@NonNull String uuid, @NonNull String method, @NonNull Object payload){
        try{
           objectMapper.registerModule(new JavaTimeModule());
           String payloadRequest = objectMapper.writeValueAsString(payload);
           log.info("Trace Log ID : {} | Method : {} | Payload : {}", uuid, method, payloadRequest);
        }catch (JsonProcessingException e){
            log.error("Failed generate trace log : {}", e.getMessage());
            log.error("Trace Log ID : {} | Method : {}", uuid, method);
        }
    }
}
