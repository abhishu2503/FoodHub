package com.foodhub.entity;
import jakarta.persistence.*; import java.math.BigDecimal; import java.time.LocalDateTime; import java.util.*;
@Entity @Table(name="customer_orders")
public class CustomerOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser customer;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal total;
 @Column(nullable=false) private String status="PLACED";
 @Column(nullable=false) private String deliveryAddress;
 @Column(nullable=false) private String paymentStatus="SIMULATED_PAID";
 private LocalDateTime createdAt=LocalDateTime.now();
 @OneToMany(mappedBy="order",cascade=CascadeType.ALL,orphanRemoval=true) private List<OrderLine> items=new ArrayList<>();
 public Long getId(){return id;} public AppUser getCustomer(){return customer;} public void setCustomer(AppUser v){customer=v;} public BigDecimal getTotal(){return total;} public void setTotal(BigDecimal v){total=v;} public String getStatus(){return status;} public void setStatus(String v){status=v;} public String getDeliveryAddress(){return deliveryAddress;} public void setDeliveryAddress(String v){deliveryAddress=v;} public String getPaymentStatus(){return paymentStatus;} public void setPaymentStatus(String v){paymentStatus=v;} public LocalDateTime getCreatedAt(){return createdAt;} public List<OrderLine> getItems(){return items;} public void addItem(OrderLine line){items.add(line);line.setOrder(this);}
}
