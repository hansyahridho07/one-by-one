package com.onebyone.shipping.services.transaction.command;

import com.onebyone.shipping.data.transaction.request.CreateTransactionDataRequest;
import com.onebyone.shipping.data.transaction.response.CreateTransactionDataResponse;
import com.onebyone.shipping.entities.*;
import com.onebyone.shipping.enums.ShippingStatus;
import com.onebyone.shipping.mappers.TransactionMapper;
import com.onebyone.shipping.repositories.CourierServiceRepository;
import com.onebyone.shipping.repositories.CustomerAddressRepository;
import com.onebyone.shipping.repositories.shipment.ShipmentRepository;
import com.onebyone.shipping.repositories.product.ProductRepository;
import com.onebyone.shipping.repositories.transaction.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@Component
@RequiredArgsConstructor
public class CreateTransactionService {
    final TransactionRepository transactionRepository;
    final ProductRepository productRepository;
    final CustomerAddressRepository addressRepository;
    final CourierServiceRepository courierServiceRepository;
    final ShipmentRepository shipmentRepository;
    
    final TransactionMapper transactionMapper;
    
    private static final Integer WEIGHT = 1000; // 1000 gram or 1 kg
    
    @Transactional(rollbackFor = Exception.class)
    public CreateTransactionDataResponse execute(CreateTransactionDataRequest request) {
        CreateTransactionDataRequest.RequestTransaction dataTransaction = request.getTransaction();
        CreateTransactionDataRequest.RequestCustomerAddress dataCustomer = request.getCustomer();
        CreateTransactionDataRequest.RequestShipment dataShipment = request.getShipment();
        
        Product product = productRepository.findByProductId(dataTransaction.getProductId())
            .orElseThrow(() -> new NoSuchElementException("Product Not Found"));
        
        // check stock
        if(product.getQty() < dataTransaction.getQuantity()){
            throw new NoSuchElementException("Quantity Product Not Enough");
        }
        
        // buat data transaction
        Transaction transaction = this.processTransaction(dataTransaction, product);
        // kurangi qty di product
        product.setQty(product.getQty() - dataTransaction.getQuantity());
        productRepository.save(product);
        
        // buat data customer
        CustomerAddress customerAddress = this.processDataCustomer(dataCustomer);
        // buat data shipment
        this.processDataShipment(dataShipment, transaction, customerAddress);
        
        return CreateTransactionDataResponse.builder()
            .code(transaction.getCode())
            .build();
    }
    
    /**
     * process data menjadi transaksi
     */
    private Transaction processTransaction(CreateTransactionDataRequest.RequestTransaction dataTransaction, Product product) {
        Transaction transaction = transactionMapper.toSaveTransaction(dataTransaction);
        Integer totalPrice = product.getPrice() * dataTransaction.getQuantity();
        Integer totalWeight = product.getWeight() * dataTransaction.getQuantity();
        transaction.setWeightUnit(product.getWeight());
        transaction.setPrice(product.getPrice());
        transaction.setTotalPrice(totalPrice);
        transaction.setWeightTotal(totalWeight);
        transaction.setProduct(product);
        return transactionRepository.save(transaction);
    }
    
    private CustomerAddress processDataCustomer(CreateTransactionDataRequest.RequestCustomerAddress dataCustomer) {
        return transactionMapper.toSaveCustomerAddress(dataCustomer);
    }
    
    private void processDataShipment(CreateTransactionDataRequest.RequestShipment request,
                                     Transaction transaction, CustomerAddress customerAddress) {
        CourierService courierService = courierServiceRepository
            .findByCourierServiceIdAndActiveStatus(request.getCourierServiceId())
            .orElseThrow(() -> new NoSuchElementException("Courier not found"));
        
        /**
         * berat barang dalam satuan gram
         * total berat barang dibagi 1000 gram agar dapat kilo
         * kilo * harga shipping
         */
        Integer shipping_cost = (int) Math.ceil(( (double) transaction.getWeightTotal() / WEIGHT) * courierService.getPrice());
        
        Shipment shipment = Shipment.builder()
            .trackingNumber(transaction.getCode())
            .transaction(transaction)
            .customerAddress(customerAddress)
            .shippingCost(shipping_cost)
            .courierService(courierService)
            .status(ShippingStatus.PENDING)
            .build();
        shipmentRepository.save(shipment);
    }
}
