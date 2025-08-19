package com.onebyone.shipping.controllers;

import com.onebyone.shipping.config.appHandler.responseHandler.ResponseHandler;
import com.onebyone.shipping.data.courier.request.CreateCourierDataRequest;
import com.onebyone.shipping.data.courier.request.UpdateCourierDataRequest;
import com.onebyone.shipping.data.courier.response.GetDetailCourierDataResponse;
import com.onebyone.shipping.data.courier.response.GetPaginationCourierDataResponse;
import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.services.courier.CourierService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1/courier")
public class CourierController {
    final CourierService courierService;
    
    @PostMapping
    public ResponseEntity<Object> createCourier(@RequestBody @Valid CreateCourierDataRequest request){
        courierService.createCourier(request);
        return ResponseHandler.output(HttpStatus.CREATED.value(), HttpStatus.CREATED,
            "Successfully create courier", null);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateCourier(@RequestBody UpdateCourierDataRequest request, @PathVariable("id") Long id){
        courierService.updateCourier(request, id);
        return ResponseHandler.output(HttpStatus.OK.value(), HttpStatus.OK,
            "Successfully update courier", null);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteCourier(@PathVariable("id") Long id){
        courierService.deleteCourier(id);
        return ResponseHandler.output(HttpStatus.OK.value(), HttpStatus.OK,
            "Successfully delete courier", null);
    }
    
    @GetMapping
    public ResponseEntity<Page<GetPaginationCourierDataResponse>> getProducts(PaginationParam request){
        Page<GetPaginationCourierDataResponse> couriers = courierService.getCouriers(request);
        return ResponseHandler.output(HttpStatus.OK.value(), HttpStatus.OK,
            "Successfully get couriers", couriers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetDetailCourierDataResponse> getProduct(@PathVariable("id") Long id){
        GetDetailCourierDataResponse courier = courierService.getDetail(id);
        return ResponseHandler.output(HttpStatus.OK.value(), HttpStatus.OK,
            "Successfully get detail courier", courier);
    }
}
