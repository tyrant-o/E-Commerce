package com.ojas.razor_pay.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentWebhookRequest {

    private String paymentId;
    private String status;
}