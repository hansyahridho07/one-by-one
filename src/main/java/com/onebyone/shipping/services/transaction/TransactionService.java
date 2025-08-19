package com.onebyone.shipping.services.transaction;

import com.onebyone.shipping.data.transaction.request.CreateTransactionDataRequest;
import com.onebyone.shipping.data.transaction.response.CreateTransactionDataResponse;
import com.onebyone.shipping.interfaces.TransactionHandler;
import com.onebyone.shipping.services.transaction.command.CreateTransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionService implements TransactionHandler {
    final CreateTransactionService createTransactionService;
    @Override
    public CreateTransactionDataResponse createTransaction(CreateTransactionDataRequest request) {
        return createTransactionService.execute(request);
    }
}
