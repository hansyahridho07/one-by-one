package com.onebyone.shipping.repositories.shipment;

import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.data.shipment.response.SimpleShipmentDataTable;
import com.onebyone.shipping.entities.Product;
import com.onebyone.shipping.entities.Shipment;
import com.onebyone.shipping.entities.Transaction;
import com.onebyone.shipping.enums.ShippingStatus;
import com.onebyone.shipping.mappers.CourierServiceMapper;
import com.onebyone.shipping.mappers.CustomerAddressMapper;
import com.onebyone.shipping.mappers.TransactionMapper;
import com.onebyone.shipping.repositories.CourierServiceRepository;
import com.onebyone.shipping.repositories.CustomerAddressRepository;
import com.onebyone.shipping.repositories.transaction.TransactionRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Repository
@RequiredArgsConstructor
public class ShipmentRepositoryImpl implements ShipmentRepositoryExtend{
    @PersistenceContext
    private final EntityManager em;
    
    final TransactionRepository transactionRepository;
    final CustomerAddressRepository addressRepository;
    final CourierServiceRepository courierServiceRepository;
    
    final TransactionMapper transactionMapper;
    final CustomerAddressMapper customerAddressMapper;
    final CourierServiceMapper courierServiceMapper;
    
    @Override
    @Transactional(readOnly = true)
    public Page<SimpleShipmentDataTable> findDataTables(PaginationParam param, Pageable pageable) {
        StringBuilder sql =  new StringBuilder("""
            SELECT
                s.shipment_id,
                s.tracking_number,
                s.shipping_cost,
                s.status as shipment_status,
                t.transaction_id,
                ca.customer_address_id,
                cs.courier_id
            FROM shipments s
            LEFT JOIN transactions t ON s.transaction_id = t.transaction_id
            LEFT JOIN customer_addresses ca ON s.customer_address_id = ca.customer_address_id
            LEFT JOIN courier_services cs ON s.courier_service_id = cs.courier_service_id
            WHERE 1=1
        """);
        
        StringBuilder count =  new StringBuilder("""
            SELECT COUNT(s.shipment_id) FROM shipments s
            LEFT JOIN transactions t ON s.transaction_id = t.transaction_id
            LEFT JOIN customer_addresses ca ON s.customer_address_id = ca.customer_address_id
            LEFT JOIN courier_services cs ON s.courier_service_id = cs.courier_service_id
            WHERE 1=1
        """);
        
        // builder untuk kondisi & parameter
        StringBuilder where = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        
        if(param.getQ() != null && !param.getQ().isBlank()){
            where.append(" AND s.tracking_number = :name");
            params.put("name", param.getQ().trim());
        }
        
        sql.append(where);
        count.append(where);
        
        sql.append(" ORDER BY s.created_at DESC");
        
        // Query data
        Query dataQ = em.createNativeQuery(sql.toString());
        params.forEach(dataQ::setParameter);
        dataQ.setFirstResult((int) pageable.getOffset());
        dataQ.setMaxResults(pageable.getPageSize());
        
        // Query count
        Query countQ = em.createNativeQuery(count.toString());
        params.forEach(countQ::setParameter);
        
        @SuppressWarnings("unchecked")
        List<Object[]> content = dataQ.getResultList();
        
        List<SimpleShipmentDataTable> dataTables = content.stream().map(r -> {
            ShippingStatus status = ShippingStatus.valueOf((String) r[3]);
            SimpleShipmentDataTable result = new SimpleShipmentDataTable();
            result.setShipmentId((Long) r[0]);
            result.setTrackingNumber((String) r[1]);
            result.setShippingCost((Integer) r[2]);
            result.setStatus(status);
            
            SimpleShipmentDataTable.DetailTransaction transaction = this.buildTransaction((Long) r[4]);
            SimpleShipmentDataTable.DetailCustomerAddress customerAddress = this.buildCustomerAddress((Long) r[5]);
            SimpleShipmentDataTable.DetailCourierService courierService = this.buildCourierService((Long) r[6]);
            result.setTransaction(transaction);
            result.setCustomerAddress(customerAddress);
            result.setCourierService(courierService);
            
            return result;
        }).toList();
        
        
        long total = ((Number) countQ.getSingleResult()).longValue();
        
        return new PageImpl<>(dataTables, pageable, total);
    }
    
    private SimpleShipmentDataTable.DetailTransaction buildTransaction(Long id){
        return transactionRepository.findById(id)
            .map(transactionMapper::toDetailTransaction)
            .orElse(null);
    }
    
    private SimpleShipmentDataTable.DetailCustomerAddress buildCustomerAddress(Long id){
        return addressRepository.findById(id)
            .map(customerAddressMapper::toDetailCustomerAddress)
            .orElse(null);
    }
    
    private SimpleShipmentDataTable.DetailCourierService buildCourierService(Long id){
        return courierServiceRepository.findById(id)
            .map(courierServiceMapper::toDetailCourierService)
            .orElse(null);
    }
}
