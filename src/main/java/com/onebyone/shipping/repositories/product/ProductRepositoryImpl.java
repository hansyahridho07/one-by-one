package com.onebyone.shipping.repositories.product;

import com.onebyone.shipping.data.general.PaginationParam;
import com.onebyone.shipping.entities.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class ProductRepositoryImpl implements ProductRepositoryExtend {
    @PersistenceContext
    private final EntityManager em;
    
    @Override
    @Transactional(readOnly = true)
    public Page<Product> findDataTables(PaginationParam param, Pageable pageable) {
        StringBuilder sql =  new StringBuilder("""
                select p.* from products p where p.status = 'ACTIVE'
            """);
        
        StringBuilder count =  new StringBuilder("""
                select count(p.product_id) from products p where p.status = 'ACTIVE'
            """);
        
        // builder untuk kondisi & parameter
        StringBuilder where = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        
        if(param.getQ() != null && !param.getQ().isBlank()){
            where.append(" AND p.name ILIKE :name");
            params.put("name", "%" + param.getQ().trim() + "%");
        }
        
        sql.append(where);
        count.append(where);
        
        sql.append(" ORDER BY p.created_at DESC");
        
        // Query data
        Query dataQ = em.createNativeQuery(sql.toString(), Product.class);
        params.forEach(dataQ::setParameter);
        dataQ.setFirstResult((int) pageable.getOffset());
        dataQ.setMaxResults(pageable.getPageSize());
        
        // Query count
        Query countQ = em.createNativeQuery(count.toString());
        params.forEach(countQ::setParameter);
        
        @SuppressWarnings("unchecked")
        List<Product> content = dataQ.getResultList();
        long total = ((Number) countQ.getSingleResult()).longValue();
        
        return new PageImpl<>(content, pageable, total);
    }
}
