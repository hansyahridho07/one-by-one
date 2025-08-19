package com.onebyone.shipping.repositories.transaction;

import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.entities.Transaction;
import org.springframework.data.domain.Page;

public interface TransactionRepositoryExtend {
    Page<Transaction> findDataTable(PaginationParam param);
}
