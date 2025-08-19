package com.onebyone.shipping.services.courier.command;

import com.onebyone.shipping.entities.Courier;
import com.onebyone.shipping.repositories.courier.CourierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
@RequiredArgsConstructor
public class DeleteCourierService {
    final CourierRepository courierRepository;
    
    public void execute(Long id){
        Courier courier = courierRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Courier not found"));
        courierRepository.delete(courier);
    }
}
