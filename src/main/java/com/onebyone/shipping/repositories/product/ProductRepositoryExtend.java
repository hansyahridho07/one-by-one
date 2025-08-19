package com.onebyone.shipping.repositories.product;

import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductRepositoryExtend {
    Page<Product> findDataTables(PaginationParam param, Pageable pageable);
}
