package com.example.payment_service.entity;
import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "Payment")
public class PaymentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long PaymentId;
    
    @NotNull
    @Enumerated(EnumType.STRING)    
    private PaymentType typeOfPayment;

    @NotNull
    private  Long orderId;

    @Min(0)
    private double paymentAmount;

    @NotNull
    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    private LocalDate paymentDate;  

    @PrePersist 
    protected void onCreate() {
        paymentDate = LocalDate.now();
    }
   
    public PaymentEntity() {}

    public PaymentEntity(Long orderId, double paymentAmount, PaymentType typeOfPayment, PaymentStatus paymentStatus, LocalDate paymentDate) {
        this.orderId = orderId;      
        this.paymentAmount = paymentAmount;
        this.typeOfPayment = typeOfPayment;
        this.paymentStatus = paymentStatus;
        this.paymentDate = paymentDate;
    }

    public Long getPaymentId() {
        return PaymentId;
    }   
    public void setPaymentId(Long paymentId) {
        PaymentId = paymentId;
    }
    public PaymentType getTypeOfPayment() {
        return typeOfPayment;
    }
    public void setTypeOfPayment(PaymentType typeOfPayment) {
        this.typeOfPayment = typeOfPayment;
    }   
    public Long getOrderId() {
        return orderId;
    }   
    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }
    public double getPaymentAmount() {
        return paymentAmount;
    }
    public void setPaymentAmount(double paymentAmount) {
        this.paymentAmount = paymentAmount;
    }
    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }   
    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
    public LocalDate getPaymentDate() {
        return paymentDate;
    }
    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }


    
}