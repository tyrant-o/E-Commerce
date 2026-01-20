package com.ojas.razor_pay.controller;

import com.ojas.razor_pay.dto.AddToCartRequest;
import com.ojas.razor_pay.dto.CartItemResponse;
import com.ojas.razor_pay.model.CartItem;
import com.ojas.razor_pay.model.User;
import com.ojas.razor_pay.service.CartService;
import com.ojas.razor_pay.service.ProductService;
import com.ojas.razor_pay.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;
    private final ProductService productService;
    private final UserService userService;

    @PostMapping("/add")
    public void addToCart(@RequestBody AddToCartRequest request) {
        User user = userService.getById(request.getUserId());
        cartService.addToCart(user, request);
    }

    @GetMapping
    public List<CartItemResponse> getCart(@RequestParam String userId) {
        List<CartItem> cartItems = cartService.getCart(userService.getById(userId).getId());

        return cartItems.stream().map(ci -> {
            var product = productService.getById(ci.getProductId());
            CartItemResponse dto = new CartItemResponse();
            dto.setProductId(product.getId());
            dto.setProductName(product.getName());
            dto.setPrice(product.getPrice());
            dto.setQuantity(ci.getQuantity());
            return dto;
        }).collect(Collectors.toList());
    }

    @DeleteMapping("/clear")
    public void clearCart(@RequestParam String userId) {
        cartService.clearCart(userService.getById(userId).getId());
    }
}