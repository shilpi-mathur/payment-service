package com.example.payment_service.event;

public class OrderCreatedEvent {
    private Long orderId;
    private Long PaymentId;
    private double totalAmount;
    
    public OrderCreatedEvent() {
    }

    public OrderCreatedEvent(Long orderId, double totalAmount) {
        this.orderId = orderId;
        this.totalAmount = totalAmount;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    
    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Long getPaymentId() {
        return PaymentId;
    }       
    public void setPaymentId(Long paymentId) {
        PaymentId = paymentId;
    }
    
}
