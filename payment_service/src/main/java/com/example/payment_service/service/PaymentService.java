package com.example.payment_service.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import com.example.payment_service.entity.PaymentEntity;
import com.example.payment_service.entity.PaymentStatus;
import com.example.payment_service.entity.PaymentType;
import com.example.payment_service.repository.PaymentRepository; 
import com.example.payment_service.event.OrderCreatedEvent;
import org.springframework.lang.NonNull;

@Service
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }
       
    public String createPayment(OrderCreatedEvent event) {
        PaymentEntity payment = new PaymentEntity();
        payment.setOrderId(event.getOrderId());
        payment.setPaymentAmount(event.getTotalAmount());  
        payment.setTypeOfPayment(PaymentType.CREDIT_CARD);
        payment.setPaymentStatus(PaymentStatus.PENDING);
        paymentRepository.save(payment);
        log.info("Payment created for orderId={} amount={}", event.getOrderId(), event.getTotalAmount());
        return "Payment created for Order ID: " + event.getOrderId();   
    }

    @KafkaListener(topics = "order-created")
    public void consumeOrderCreatedEvent(OrderCreatedEvent event) {
        log.info("Received order-created event for orderId={}", event.getOrderId());
        createPayment(event);
    }
    
    public PaymentEntity save(@NonNull PaymentEntity payment) {
        return paymentRepository.save(payment);
    }   

    public String getPaymentsbyId(Long id) {
        return "Payment details for ID: " + id;
    }
    
    public String getPaymentByOrderId(Long orderId) {
        return "Payment details for Order ID: " + orderId;
    }
   

}
