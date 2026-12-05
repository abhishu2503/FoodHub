package com.foodhub.service;
import com.foodhub.entity.*; import com.foodhub.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.math.*; import java.util.*;
@Service public class OrderService {
 private final OrderRepository orders; private final FoodRepository foods; private final UserRepository users;
 public OrderService(OrderRepository o,FoodRepository f,UserRepository u){orders=o;foods=f;users=u;}
 @Transactional public CustomerOrder place(String email,String address,Map<Long,Integer> cart){if(cart==null||cart.isEmpty())throw new IllegalArgumentException("Your cart is empty.");AppUser user=users.findByEmail(email).orElseThrow();CustomerOrder order=new CustomerOrder();order.setCustomer(user);order.setDeliveryAddress(address);BigDecimal total=BigDecimal.ZERO;for(var entry:cart.entrySet()){FoodItem food=foods.findById(entry.getKey()).orElseThrow();int qty=entry.getValue();if(!food.isAvailable()||qty<1||qty>20)throw new IllegalArgumentException("Invalid cart item.");OrderLine line=new OrderLine();line.setFood(food);line.setQuantity(qty);line.setUnitPrice(food.getPrice());order.addItem(line);total=total.add(food.getPrice().multiply(BigDecimal.valueOf(qty)));}order.setTotal(total);return orders.save(order);}
}
