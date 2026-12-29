package com.lionel.library_management_v1.utils;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public  class Utils {
    public static <T> ResponseEntity<ValidResponse<T>> createResponse(T data, HttpStatus statusCode){
        ValidResponse<T> validResponse = new ValidResponse(statusCode.value(),data);
        return new ResponseEntity<>(validResponse,statusCode);
    }
}
