package com.onebyone.shipping.mappers.service;

import com.onebyone.shipping.entities.Courier;
import com.onebyone.shipping.repositories.courier.CourierRepository;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CourierServiceMapperService {
    final CourierRepository courierRepository;
    
    @Named("setCourier")
    public Courier setCourier(Long id){
        return courierRepository.findById(id).orElse(null);
    }
}
