package com.ojas.razor_pay.service;

import com.ojas.razor_pay.dto.AddToCartRequest;
import com.ojas.razor_pay.model.CartItem;
import com.ojas.razor_pay.model.Product;
import com.ojas.razor_pay.model.User;
import com.ojas.razor_pay.repository.CartRepository;
import com.ojas.razor_pay.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final ProductService productService;

    public void addToCart(User user, AddToCartRequest request) {
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        productService.validateStock(product, request.getQuantity());

        CartItem item = cartRepository
                .findByUserIdAndProductId(user.getId(), product.getId())
                .orElseGet(() -> {
                    CartItem ci = new CartItem();
                    ci.setId(UUID.randomUUID().toString());
                    ci.setUserId(user.getId());
                    ci.setProductId(product.getId());
                    ci.setQuantity(0);
                    return ci;
                });

        item.setQuantity(item.getQuantity() + request.getQuantity());
        cartRepository.save(item);
    }

    public List<CartItem> getCart(String userId) {
        return cartRepository.findByUserId(userId);
    }

    public void clearCart(String userId) {
        cartRepository.deleteByUserId(userId);
    }
}
