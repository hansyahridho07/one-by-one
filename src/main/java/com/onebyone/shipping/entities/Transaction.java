package com.onebyone.shipping.entities;

import com.onebyone.shipping.enums.TransactionStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Table(name = "transactions",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_trx_code", columnNames = "code")
})
@Data
@Entity
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_id")
    private Long transactionId;
    
    @Column(name = "code", nullable = false, unique = true)
    private String code;
    
    @Column(name = "qty", nullable = false, columnDefinition = "INT default 0")
    private Integer qty;
    
    @Column(name = "price", nullable = false, columnDefinition = "INT default 0")
    private Integer price;
    
    @Column(name = "total_price", nullable = false, columnDefinition = "INT default 0")
    private Integer totalPrice;
    
    @Column(name = "weight_unit", nullable = false, columnDefinition = "INT default 0")
    private Integer weightUnit;
    
    @Column(name = "weight_total", nullable = false, columnDefinition = "INT default 0")
    private Integer weightTotal;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private TransactionStatus status;
    
    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
    
    @OneToOne(mappedBy = "transaction")
    private Shipment shipment;
}
