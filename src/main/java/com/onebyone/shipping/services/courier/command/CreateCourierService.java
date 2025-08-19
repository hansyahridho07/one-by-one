package com.onebyone.shipping.services.courier.command;

import com.onebyone.shipping.data.courier.request.CreateCourierDataRequest;
import com.onebyone.shipping.mappers.CourierMapper;
import com.onebyone.shipping.repositories.courier.CourierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CreateCourierService {
    final CourierRepository courierRepository;
    final CourierMapper courierMapper;
    
    public void execute(CreateCourierDataRequest request){ courierRepository.save(courierMapper.toSave(request)); }
}
