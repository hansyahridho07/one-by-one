package com.onebyone.shipping.controllers;

import com.onebyone.shipping.config.appHandler.responseHandler.ResponseHandler;
import com.onebyone.shipping.data.transaction.request.CreateTransactionDataRequest;
import com.onebyone.shipping.data.transaction.response.CreateTransactionDataResponse;
import com.onebyone.shipping.services.transaction.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1/transaction")
public class TransactionController {
    final TransactionService transactionService;
    
    @PostMapping
    public ResponseEntity<CreateTransactionDataResponse> createTransaction(@RequestBody @Valid CreateTransactionDataRequest request){
        CreateTransactionDataResponse transaction = transactionService.createTransaction(request);
        return ResponseHandler.output(HttpStatus.CREATED.value(), HttpStatus.CREATED,
            "Successfully create transaction", transaction);
    }
}
