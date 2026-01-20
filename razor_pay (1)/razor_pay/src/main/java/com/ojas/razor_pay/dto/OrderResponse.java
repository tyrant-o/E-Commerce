package com.ojas.razor_pay.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class OrderResponse {

    private String orderId;
    private double totalAmount;
    private String status;
    private Instant createdAt;
}