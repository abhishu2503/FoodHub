package com.foodhub.repository; import com.foodhub.entity.CustomerOrder; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface OrderRepository extends JpaRepository<CustomerOrder,Long>{ List<CustomerOrder> findByCustomerEmailOrderByCreatedAtDesc(String email); List<CustomerOrder> findAllByOrderByCreatedAtDesc(); }
