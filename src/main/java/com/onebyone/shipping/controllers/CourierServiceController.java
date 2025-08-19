package com.onebyone.shipping.controllers;

import com.onebyone.shipping.config.appHandler.responseHandler.ResponseHandler;
import com.onebyone.shipping.data.courier.request.CreateCourierDataRequest;
import com.onebyone.shipping.data.courierService.request.CreateCourierServiceDataRequest;
import com.onebyone.shipping.services.courierService.CourierServiceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1/courier/service")
public class CourierServiceController {
    final CourierServiceService courierServiceService;
    @PostMapping
    public ResponseEntity<Object> createCourierService(@RequestBody @Valid CreateCourierServiceDataRequest request){
        courierServiceService.createCourierService(request);
        return ResponseHandler.output(HttpStatus.CREATED.value(), HttpStatus.CREATED,
            "Successfully create courier service", null);
    }
}
