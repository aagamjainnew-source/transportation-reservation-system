package com.trs.booking_service.Exception;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.Map;

@Data
public class ApiError {

    private int status;
    private String message;
    private LocalDateTime timestamp;
    private Map<String, String> errors;
}