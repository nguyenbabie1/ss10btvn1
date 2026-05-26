package com.example.ss10btvn1.service;

import com.example.ss10btvn1.dto.AddCartItemRequest;
import com.example.ss10btvn1.dto.CartItemRequest;
import com.example.ss10btvn1.entity.CartItem;
import com.example.ss10btvn1.exception.CartItemNotFoundException;
import com.example.ss10btvn1.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CartItemService {

    private final CartItemRepository cartItemRepository;

    @Transactional
    public CartItem addToCart(AddCartItemRequest request) {
        return cartItemRepository.findByUserIdAndProductId(request.getUserId(), request.getProductId())
                .map(existingItem -> increaseQuantity(existingItem, request.getQuantity()))
                .orElseGet(() -> createNewCartItem(request));
    }

    @Transactional
    public CartItem create(CartItemRequest request) {
        CartItem cartItem = new CartItem();
        cartItem.setUserId(request.getUserId());
        cartItem.setProductId(request.getProductId());
        cartItem.setQuantity(request.getQuantity());

        CartItem savedCartItem = cartItemRepository.save(cartItem);
        log.info("Created cart item cartItemId={}, userId={}, productId={}, quantity={}",
                savedCartItem.getId(), savedCartItem.getUserId(), savedCartItem.getProductId(),
                savedCartItem.getQuantity());
        return savedCartItem;
    }

    @Transactional(readOnly = true)
    public List<CartItem> getAll() {
        return cartItemRepository.findAll();
    }

    @Transactional(readOnly = true)
    public CartItem getById(Long id) {
        return cartItemRepository.findById(id)
                .orElseThrow(() -> new CartItemNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public List<CartItem> getCartByUserId(String userId) {
        return cartItemRepository.findByUserId(userId);
    }

    @Transactional
    public CartItem update(Long id, CartItemRequest request) {
        CartItem cartItem = getById(id);
        cartItem.setUserId(request.getUserId());
        cartItem.setProductId(request.getProductId());
        cartItem.setQuantity(request.getQuantity());

        CartItem savedCartItem = cartItemRepository.save(cartItem);
        log.info("Updated cart item cartItemId={}, userId={}, productId={}, quantity={}",
                savedCartItem.getId(), savedCartItem.getUserId(), savedCartItem.getProductId(),
                savedCartItem.getQuantity());
        return savedCartItem;
    }

    @Transactional
    public void delete(Long id) {
        CartItem cartItem = getById(id);
        cartItemRepository.delete(cartItem);
        log.info("Deleted cart item cartItemId={}", id);
    }

    private CartItem increaseQuantity(CartItem cartItem, Integer addedQuantity) {
        Integer oldQuantity = cartItem.getQuantity();
        cartItem.setQuantity(oldQuantity + addedQuantity);

        CartItem savedCartItem = cartItemRepository.save(cartItem);
        log.info("Increased cart item quantity cartItemId={}, oldQuantity={}, addedQuantity={}, newQuantity={}",
                savedCartItem.getId(), oldQuantity, addedQuantity, savedCartItem.getQuantity());
        return savedCartItem;
    }

    private CartItem createNewCartItem(AddCartItemRequest request) {
        CartItem cartItem = new CartItem();
        cartItem.setUserId(request.getUserId());
        cartItem.setProductId(request.getProductId());
        cartItem.setQuantity(request.getQuantity());

        CartItem savedCartItem = cartItemRepository.save(cartItem);
        log.info("Created new cart item from add request cartItemId={}, userId={}, productId={}, quantity={}",
                savedCartItem.getId(), savedCartItem.getUserId(), savedCartItem.getProductId(),
                savedCartItem.getQuantity());
        return savedCartItem;
    }
}
