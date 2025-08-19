package com.onebyone.shipping.interfaces;

import com.onebyone.shipping.data.courier.request.CreateCourierDataRequest;
import com.onebyone.shipping.data.courier.request.UpdateCourierDataRequest;
import com.onebyone.shipping.data.courier.response.GetDetailCourierDataResponse;
import com.onebyone.shipping.data.courier.response.GetPaginationCourierDataResponse;
import com.onebyone.shipping.data.general.PaginationParam;
import org.springframework.data.domain.Page;

public interface CourierHandler {
    void createCourier(CreateCourierDataRequest request);
    void updateCourier(UpdateCourierDataRequest request, Long id);
    void deleteCourier(Long id);
    Page<GetPaginationCourierDataResponse> getCouriers(PaginationParam request);
    GetDetailCourierDataResponse getDetail(Long id);
}
