package com.onebyone.shipping.services.courier.command;

import com.onebyone.shipping.data.courier.request.UpdateCourierDataRequest;
import com.onebyone.shipping.entities.Courier;
import com.onebyone.shipping.mappers.CourierMapper;
import com.onebyone.shipping.repositories.courier.CourierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
@RequiredArgsConstructor
public class UpdateCourierService {
    final CourierRepository courierRepository;
    final CourierMapper courierMapper;
    
    public void execute(UpdateCourierDataRequest request, Long id){
        Courier courier = courierRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Courier not found"));
        courierMapper.toUpdate(courier, request);
        courierRepository.save(courier);
    }
}
