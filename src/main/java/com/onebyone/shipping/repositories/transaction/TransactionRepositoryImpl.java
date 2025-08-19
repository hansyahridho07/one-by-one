package com.onebyone.shipping.repositories.transaction;

import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.entities.Transaction;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class TransactionRepositoryImpl implements TransactionRepositoryExtend {
    @Override
    public Page<Transaction> findDataTable(PaginationParam param) {
        return null;
    }
}
