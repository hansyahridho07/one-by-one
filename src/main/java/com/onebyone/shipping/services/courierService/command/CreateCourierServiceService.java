package com.onebyone.shipping.services.courierService.command;

import com.onebyone.shipping.data.courierService.request.CreateCourierServiceDataRequest;
import com.onebyone.shipping.entities.Courier;
import com.onebyone.shipping.entities.CourierService;
import com.onebyone.shipping.mappers.CourierServiceMapper;
import com.onebyone.shipping.repositories.CourierServiceRepository;
import com.onebyone.shipping.repositories.courier.CourierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
@RequiredArgsConstructor
public class CreateCourierServiceService {
    final CourierServiceRepository courierServiceRepository;
    final CourierRepository courierRepository;
    
    final CourierServiceMapper courierServiceMapper;
    
    public void execute(CreateCourierServiceDataRequest request){
        courierRepository.findById(request.getCourierId().longValue())
            .orElseThrow(() -> new NoSuchElementException("Courier not found"));
        
        CourierService courierService = courierServiceMapper.toSave(request);
//        courierService.setCourier(courier);
        courierServiceRepository.save(courierService);
    }
}
