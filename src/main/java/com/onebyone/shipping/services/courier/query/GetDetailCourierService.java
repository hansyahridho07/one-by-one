package com.onebyone.shipping.services.courier.query;

import com.onebyone.shipping.data.courier.response.GetDetailCourierDataResponse;
import com.onebyone.shipping.mappers.CourierMapper;
import com.onebyone.shipping.repositories.courier.CourierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
@RequiredArgsConstructor
public class GetDetailCourierService {
    final CourierRepository courierRepository;
    final CourierMapper courierMapper;
    
    public GetDetailCourierDataResponse execute(Long id){
        return courierRepository.findById(id)
            .map(courierMapper::toDetail)
            .orElseThrow(() -> new NoSuchElementException("Courier not found"));
    }
}
