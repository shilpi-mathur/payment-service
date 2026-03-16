package com.example.order_service.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "Orders") 
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;
    
    @NotBlank
    private String product;

    @Min(1)
    private int quantity;

    private double totalAmount;

   
    public OrderEntity() {}

    public OrderEntity(String product, int quantity, double totalAmount) {
        this.product = product;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
    }

    public Long getOrderId() { 
        return orderId; }
    public String getProduct() {
        return product; }
    public void setProduct(String product) { 
        this.product = product; }

    public int getQuantity() { 
        return quantity; }
    public void setQuantity(int quantity) { 
        this.quantity = quantity; }

    public double getTotalAmount() { 
        return totalAmount; }
    public void setTotalAmount(double totalAmount) { 
        this.totalAmount = totalAmount; }

}

