package com.onebyone.shipping.repositories.courier;

import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.entities.Courier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CourierRepositoryExtend {
    Page<Courier> findDataTables(PaginationParam param, Pageable pageable);
}
