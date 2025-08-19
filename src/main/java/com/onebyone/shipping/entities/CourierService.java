package com.onebyone.shipping.entities;

import com.onebyone.shipping.enums.GeneralStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Table(name = "courier_services")
@Data
@Entity
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class CourierService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "courier_service_id")
    private Long courierServiceId;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "day", nullable = false, length = 30)
    private String day;
    
    @Column(name = "price", nullable = false, columnDefinition = "INT default 0")
    private Integer price;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private GeneralStatus status;
    
    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "courier_id")
    private Courier courier;
    
    @OneToMany(mappedBy = "courierService", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Shipment> shipments = new ArrayList<>();
}
