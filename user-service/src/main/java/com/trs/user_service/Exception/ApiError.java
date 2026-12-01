package com.trs.user_service.Exception;


import lombok.Builder;

import java.time.LocalDateTime;
import java.util.Map;

@Builder
public class ApiError {

    private int status;
    private String message;
    private LocalDateTime timestamp;
    private Map<String, String> errors;

}
