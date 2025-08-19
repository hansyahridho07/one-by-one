package com.onebyone.shipping.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Table(name = "customer_addresses",
    indexes = {
        @Index(name = "idx_nik_customer", columnList = "nik"),
        @Index(name = "idx_name_customer", columnList = "name")
})
@Data
@Entity
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerAddress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_address_id")
    private Long customerAddressId;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "nik", length = 16)
    private String nik;
    
    @Column(name = "full_address", nullable = false, columnDefinition = "TEXT")
    private String fullAddress;
    
    @Column(name = "city", nullable = false)
    private String city;
    
    @Column(name = "province", nullable = false)
    private String province;
    
    @Column(name = "postalCode")
    private String postalCode;
    
    @OneToOne(mappedBy = "customerAddress")
    private Shipment shipment;
}
