package com.ecommerce.order.repository;

import com.ecommerce.order.model.Orders;
import com.ecommerce.order.model.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Orders,Long> {
}
