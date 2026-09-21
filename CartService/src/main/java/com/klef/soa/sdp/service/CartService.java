package com.klef.soa.sdp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.entity.Cart;
import com.klef.soa.sdp.repository.CartRepository;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    // Add item to cart
    public Cart addToCart(Cart cart) {

        // Calculate total
        if (cart.getPrice() != null && cart.getQuantity() != null) {
            cart.setTotal(cart.getPrice() * cart.getQuantity());
        }

        return cartRepository.save(cart);
    }

    // Get cart by ID
    public Cart getCartById(Long cartId) {
        return cartRepository.findById(cartId).orElse(null);
    }

    // Get all carts
    public List<Cart> getAllCarts() {
        return cartRepository.findAll();
    }

    // Get carts of a particular user
    public List<Cart> getCartsByUserId(Long userId) {
        return cartRepository.findByUserId(userId);
    }

    // Get carts of a particular restaurant
    public List<Cart> getCartsByRestaurantId(Long restaurantId) {
        return cartRepository.findByRestaurantId(restaurantId);
    }

    // Update cart
    public Cart updateCart(Long cartId, Cart updatedCart) {

        Cart existingCart = cartRepository.findById(cartId).orElse(null);

        if (existingCart == null) {
            return null;
        }

        existingCart.setUserId(updatedCart.getUserId());
        existingCart.setRestaurantId(updatedCart.getRestaurantId());
        existingCart.setItemId(updatedCart.getItemId());
        existingCart.setItemName(updatedCart.getItemName());
        existingCart.setQuantity(updatedCart.getQuantity());
        existingCart.setPrice(updatedCart.getPrice());

        // Recalculate total
        if (updatedCart.getPrice() != null &&
            updatedCart.getQuantity() != null) {

            existingCart.setTotal(
                updatedCart.getPrice() * updatedCart.getQuantity()
            );
        }

        return cartRepository.save(existingCart);
    }

    // Delete cart item
    public boolean deleteCart(Long cartId) {

        if (!cartRepository.existsById(cartId)) {
            return false;
        }

        cartRepository.deleteById(cartId);
        return true;
    }

    // Delete all cart items of a user
    public void deleteUserCart(Long userId) {

        List<Cart> carts = cartRepository.findByUserId(userId);

        cartRepository.deleteAll(carts);
    }
}