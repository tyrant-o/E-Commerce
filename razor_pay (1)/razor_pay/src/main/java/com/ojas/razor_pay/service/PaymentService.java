package com.ojas.razor_pay.service;

import com.ojas.razor_pay.client.PaymentServiceClient;
import com.ojas.razor_pay.dto.PaymentRequest;
import com.ojas.razor_pay.model.Order;
import com.ojas.razor_pay.model.Payment;
import com.ojas.razor_pay.repository.OrderRepository;
import com.ojas.razor_pay.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentServiceClient paymentClient;
    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public Payment initiatePayment(PaymentRequest request) {
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        request.setAmount(order.getTotalAmount()); // ensure amount matches order
        Payment payment = paymentClient.createPayment(request);

        paymentRepository.save(payment);
        return payment;
    }

    public void markPaymentSuccess(String paymentId) {
        Payment payment = paymentRepository.findByPaymentId(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus("SUCCESS");
        paymentRepository.save(payment);

        // Update order
        Order order = orderRepository.findById(payment.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus("PAID");
        orderRepository.save(order);
    }
}
