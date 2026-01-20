package com.ojas.razor_pay.controller;

import com.ojas.razor_pay.dto.PaymentRequest;
import com.ojas.razor_pay.dto.PaymentResponse;
import com.ojas.razor_pay.model.Payment;
import com.ojas.razor_pay.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/create")
    public Payment createPayment(@RequestBody PaymentRequest request) {
        return paymentService.initiatePayment(request);
    }

    @PostMapping("/mock/success")
    public void mockPaymentSuccess(@RequestParam String paymentId) {
        paymentService.markPaymentSuccess(paymentId);
    }
}
