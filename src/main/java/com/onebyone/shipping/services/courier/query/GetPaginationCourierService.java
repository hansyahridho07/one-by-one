package com.onebyone.shipping.services.courier.query;

import com.onebyone.shipping.data.courier.response.GetPaginationCourierDataResponse;
import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.mappers.CourierMapper;
import com.onebyone.shipping.repositories.courier.CourierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GetPaginationCourierService {
    final CourierRepository courierRepository;
    final CourierMapper courierMapper;
    
    public Page<GetPaginationCourierDataResponse> execute(PaginationParam param){
        Pageable pageable = PageRequest.of(param.getPage() - 1, param.getSize());
        return courierRepository.findDataTables(param, pageable)
            .map(courierMapper::toPagination);
    }
}
