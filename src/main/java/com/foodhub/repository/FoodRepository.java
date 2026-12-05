package com.foodhub.repository; import com.foodhub.entity.FoodItem; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface FoodRepository extends JpaRepository<FoodItem,Long>{ List<FoodItem> findByAvailableTrueOrderByCategoryAscNameAsc(); List<FoodItem> findByNameContainingIgnoreCaseAndAvailableTrue(String q); }
