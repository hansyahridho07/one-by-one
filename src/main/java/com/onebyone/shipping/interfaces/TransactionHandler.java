package com.onebyone.shipping.interfaces;

import com.onebyone.shipping.data.transaction.request.CreateTransactionDataRequest;
import com.onebyone.shipping.data.transaction.response.CreateTransactionDataResponse;

public interface TransactionHandler {
    CreateTransactionDataResponse createTransaction(CreateTransactionDataRequest request);
}
