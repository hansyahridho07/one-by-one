package com.onebyone.shipping.config.appHandler.responseHandler;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

public class ResponseHandler {
    public static <T> ResponseEntity<T> output(int code, HttpStatus status, String msg, T data) {
        Map<String, Object> meta = new HashMap();
        meta.put("code", code);
        meta.put("status", status);
        meta.put("message", msg);
        Map<String, Object> mapResponse = new HashMap<>();
        mapResponse.put("meta", meta);
        mapResponse.put("data", data);
        return new ResponseEntity(mapResponse, status);
    }
}
