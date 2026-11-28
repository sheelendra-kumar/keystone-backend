package com.zidio.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import java.time.OffsetDateTime;

@Getter
@AllArgsConstructor
public class ApiResponse <T>{
    private boolean success;
    private int status;
    private String message;
    private T data;
    private OffsetDateTime  timestamp;
}
