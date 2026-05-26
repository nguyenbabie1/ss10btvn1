package com.example.ss10btvn1.controller;

import com.example.ss10btvn1.dto.AddCartItemRequest;
import com.example.ss10btvn1.entity.CartItem;
import com.example.ss10btvn1.service.CartItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartItemService cartItemService;

    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(@Valid @RequestBody AddCartItemRequest request) {
        log.info("Received add to cart request userId={}, productId={}, quantity={}",
                request.getUserId(), request.getProductId(), request.getQuantity());

        CartItem cartItem = cartItemService.addToCart(request);

        log.info("Add to cart processed successfully cartItemId={}, userId={}, productId={}, quantity={}",
                cartItem.getId(), cartItem.getUserId(), cartItem.getProductId(), cartItem.getQuantity());
        return ResponseEntity.status(HttpStatus.CREATED).body(cartItem);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCartByUserId(@PathVariable String userId) {
        log.info("Received get cart request userId={}", userId);

        List<CartItem> cartItems = cartItemService.getCartByUserId(userId);

        log.info("Get cart processed successfully userId={}, itemCount={}", userId, cartItems.size());
        return ResponseEntity.ok(cartItems);
    }
}
