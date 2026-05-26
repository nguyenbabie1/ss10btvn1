package com.example.ss10btvn1.controller;

import com.example.ss10btvn1.dto.CartItemRequest;
import com.example.ss10btvn1.entity.CartItem;
import com.example.ss10btvn1.service.CartItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/cart-items")
@RequiredArgsConstructor
public class CartItemController {

    private final CartItemService cartItemService;

    @PostMapping
    public ResponseEntity<CartItem> create(@Valid @RequestBody CartItemRequest request) {
        log.info("Received create cart item request userId={}, productId={}, quantity={}",
                request.getUserId(), request.getProductId(), request.getQuantity());

        CartItem cartItem = cartItemService.create(request);

        log.info("Create cart item processed successfully cartItemId={}", cartItem.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(cartItem);
    }

    @GetMapping
    public ResponseEntity<List<CartItem>> getAll() {
        log.info("Received get all cart items request");

        List<CartItem> cartItems = cartItemService.getAll();

        log.info("Get all cart items processed successfully itemCount={}", cartItems.size());
        return ResponseEntity.ok(cartItems);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CartItem> getById(@PathVariable Long id) {
        log.info("Received get cart item request cartItemId={}", id);

        CartItem cartItem = cartItemService.getById(id);

        log.info("Get cart item processed successfully cartItemId={}", id);
        return ResponseEntity.ok(cartItem);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CartItem> update(@PathVariable Long id, @Valid @RequestBody CartItemRequest request) {
        log.info("Received update cart item request cartItemId={}, userId={}, productId={}, quantity={}",
                id, request.getUserId(), request.getProductId(), request.getQuantity());

        CartItem cartItem = cartItemService.update(id, request);

        log.info("Update cart item processed successfully cartItemId={}", id);
        return ResponseEntity.ok(cartItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Received delete cart item request cartItemId={}", id);

        cartItemService.delete(id);

        log.info("Delete cart item processed successfully cartItemId={}", id);
        return ResponseEntity.noContent().build();
    }
}
