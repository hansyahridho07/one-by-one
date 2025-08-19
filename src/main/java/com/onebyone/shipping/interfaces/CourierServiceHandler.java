package com.onebyone.shipping.interfaces;

import com.onebyone.shipping.data.courierService.request.CreateCourierServiceDataRequest;

public interface CourierServiceHandler {
    void createCourierService(CreateCourierServiceDataRequest request);
    //    void updateCourier(UpdateCourierDataRequest request, Long id);
    //    void deleteCourier(Long id);
    //    Page<GetPaginationCourierDataResponse> getCouriers(PaginationParam request);
    //    GetDetailCourierDataResponse getDetail(Long id);
}
