package com.onebyone.shipping.services.courierService;

import com.onebyone.shipping.data.courierService.request.CreateCourierServiceDataRequest;
import com.onebyone.shipping.interfaces.CourierServiceHandler;
import com.onebyone.shipping.services.courierService.command.CreateCourierServiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourierServiceService implements CourierServiceHandler {
    final CreateCourierServiceService createCourierServiceService;
    @Override
    public void createCourierService(CreateCourierServiceDataRequest request) {
        createCourierServiceService.execute(request);
    }
}
