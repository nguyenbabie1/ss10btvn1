package com.example.ss10btvn1.exception;

public class CartItemNotFoundException extends RuntimeException {

    public CartItemNotFoundException(Long id) {
        super(String.format("Cart item not found with id %d", id));
    }
}
