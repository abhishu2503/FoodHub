package com.foodhub.entity;
import jakarta.persistence.*; import java.math.BigDecimal;
@Entity @Table(name="order_lines")
public class OrderLine {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private CustomerOrder order;
 @ManyToOne(optional=false) private FoodItem food;
 private int quantity;
 @Column(precision=10,scale=2) private BigDecimal unitPrice;
 public Long getId(){return id;} public CustomerOrder getOrder(){return order;} public void setOrder(CustomerOrder v){order=v;} public FoodItem getFood(){return food;} public void setFood(FoodItem v){food=v;} public int getQuantity(){return quantity;} public void setQuantity(int v){quantity=v;} public BigDecimal getUnitPrice(){return unitPrice;} public void setUnitPrice(BigDecimal v){unitPrice=v;}
}
