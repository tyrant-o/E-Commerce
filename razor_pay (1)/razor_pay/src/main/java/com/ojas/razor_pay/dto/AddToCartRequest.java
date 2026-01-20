package com.ojas.razor_pay.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddToCartRequest {
    private String userId;
    private String productId;
    private int quantity;
}
