package com.onebyone.shipping.services.courier;

import com.onebyone.shipping.data.courier.request.CreateCourierDataRequest;
import com.onebyone.shipping.data.courier.request.UpdateCourierDataRequest;
import com.onebyone.shipping.data.courier.response.GetDetailCourierDataResponse;
import com.onebyone.shipping.data.courier.response.GetPaginationCourierDataResponse;
import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.interfaces.CourierHandler;
import com.onebyone.shipping.services.courier.command.CreateCourierService;
import com.onebyone.shipping.services.courier.command.DeleteCourierService;
import com.onebyone.shipping.services.courier.command.UpdateCourierService;
import com.onebyone.shipping.services.courier.query.GetDetailCourierService;
import com.onebyone.shipping.services.courier.query.GetPaginationCourierService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourierService implements CourierHandler {
    final CreateCourierService createCourierService;
    @Override
    public void createCourier(CreateCourierDataRequest request) {
        createCourierService.execute(request);
    }
    
    final UpdateCourierService updateCourierService;
    @Override
    public void updateCourier(UpdateCourierDataRequest request, Long id) {
        updateCourierService.execute(request, id);
    }
    
    final DeleteCourierService deleteCourierService;
    @Override
    public void deleteCourier(Long id) {
        deleteCourierService.execute(id);
    }
    
    final GetPaginationCourierService getPaginationCourierService;
    @Override
    public Page<GetPaginationCourierDataResponse> getCouriers(PaginationParam request) {
        return getPaginationCourierService.execute(request);
    }
    
    final GetDetailCourierService getDetailCourierService;
    @Override
    public GetDetailCourierDataResponse getDetail(Long id) {
        return getDetailCourierService.execute(id);
    }
}
