package com.onebyone.shipping.mappers.service;

import com.onebyone.shipping.data.transaction.request.CreateTransactionDataRequest;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
@RequiredArgsConstructor
public class TransactionMapperService {
    
    @Named("setUniqueCode")
    public String setUniqueCode(CreateTransactionDataRequest.RequestTransaction request) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        return LocalDateTime.now().format(formatter);
    }
    
    
}
