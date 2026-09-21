package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.soa.sdp.entity.Cart;
import com.klef.soa.sdp.service.CartService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin
public class CartController {

    @Autowired
    private CartService cartService;

    // Add item to cart
    @PostMapping
    public ResponseEntity<Cart> addToCart(
            @Valid @RequestBody Cart cart) {

        Cart savedCart = cartService.addToCart(cart);

        return new ResponseEntity<>(
                savedCart,
                HttpStatus.CREATED
        );
    }

    // Get cart by ID
    @GetMapping("/{cartId}")
    public ResponseEntity<Cart> getCartById(
            @PathVariable Long cartId) {

        Cart cart = cartService.getCartById(cartId);

        if (cart == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(cart);
    }

    // Get all carts
    @GetMapping
    public ResponseEntity<List<Cart>> getAllCarts() {

        return ResponseEntity.ok(
                cartService.getAllCarts()
        );
    }

    // Get carts by user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Cart>> getCartsByUserId(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                cartService.getCartsByUserId(userId)
        );
    }

    // Get carts by restaurant
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<Cart>> getCartsByRestaurantId(
            @PathVariable Long restaurantId) {

        return ResponseEntity.ok(
                cartService.getCartsByRestaurantId(restaurantId)
        );
    }

    // Update cart
    @PutMapping("/{cartId}")
    public ResponseEntity<Cart> updateCart(
            @PathVariable Long cartId,
            @Valid @RequestBody Cart cart) {

        Cart updatedCart =
                cartService.updateCart(cartId, cart);

        if (updatedCart == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedCart);
    }

    // Delete cart item
    @DeleteMapping("/{cartId}")
    public ResponseEntity<String> deleteCart(
            @PathVariable Long cartId) {

        boolean deleted = cartService.deleteCart(cartId);

        if (!deleted) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Cart item not found");
        }

        return ResponseEntity.ok(
                "Cart item deleted successfully"
        );
    }

    // Delete complete cart of user
    @DeleteMapping("/user/{userId}")
    public ResponseEntity<String> deleteUserCart(
            @PathVariable Long userId) {

        cartService.deleteUserCart(userId);

        return ResponseEntity.ok(
                "User cart cleared successfully"
        );
    }
}