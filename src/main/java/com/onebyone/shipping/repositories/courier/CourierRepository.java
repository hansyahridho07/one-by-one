package com.onebyone.shipping.repositories.courier;

import com.onebyone.shipping.entities.Courier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourierRepository extends JpaRepository<Courier, Long>, CourierRepositoryExtend {
}
