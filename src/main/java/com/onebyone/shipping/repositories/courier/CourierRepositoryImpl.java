package com.onebyone.shipping.repositories.courier;

import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.entities.Courier;
import com.onebyone.shipping.entities.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class CourierRepositoryImpl implements CourierRepositoryExtend{
    @PersistenceContext
    private final EntityManager em;
    
    @Override
    @Transactional(readOnly = true)
    public Page<Courier> findDataTables(PaginationParam param, Pageable pageable) {
        StringBuilder sql =  new StringBuilder("""
                select c.*,
                cs.courier_service_id, cs.name as name_service, cs.price from couriers c
                left join courier_services cs on c.courier_id = cs.courier_id
                where c.status = 'ACTIVE'
            """);
        
        StringBuilder count =  new StringBuilder("""
                select count(DISTINCT c.courier_id) from couriers c
                left join courier_services cs on c.courier_id = cs.courier_id
                where c.status = 'ACTIVE'
            """);
        
        // builder untuk kondisi & parameter
        StringBuilder where = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        
        if(param.getQ() != null && !param.getQ().isBlank()){
            where.append(" AND (c.name ILIKE :name or c.address ILIKE :address )");
            params.put("name", "%" + param.getQ().trim() + "%");
            params.put("address", "%" + param.getQ().trim() + "%");
        }
        
        sql.append(where);
        count.append(where);
        
        sql.append(" ORDER BY c.created_at ASC");
        
        // Query data
        Query dataQ = em.createNativeQuery(sql.toString(), Courier.class);
        params.forEach(dataQ::setParameter);
        dataQ.setFirstResult((int) pageable.getOffset());
        dataQ.setMaxResults(pageable.getPageSize());
        
        // Query count
        Query countQ = em.createNativeQuery(count.toString());
        params.forEach(countQ::setParameter);
        
        @SuppressWarnings("unchecked")
        List<Courier> content = dataQ.getResultList();
        long total = ((Number) countQ.getSingleResult()).longValue();
        
        return new PageImpl<>(content, pageable, total);
    }
}
