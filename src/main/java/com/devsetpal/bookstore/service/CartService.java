package com.devsetpal.bookstore.service;

import com.devsetpal.bookstore.entity.CartItem;
import com.devsetpal.bookstore.entity.Product;
import com.devsetpal.bookstore.entity.User;
import com.devsetpal.bookstore.repository.CartItemRepository;
import com.devsetpal.bookstore.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.List;
import java.math.BigDecimal;

@Service
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public CartService(CartItemRepository cartItemRepository, ProductRepository productRepository) {
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    public List<CartItem> getCartItems(User user) {
        return cartItemRepository.findAllByUser(user);
    }

    /**
     * Adds a product to the user's cart, or increments the quantity if it already exists.
     */
    @Transactional
    public void addProductToCart(User user, Long productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + productId));

        // 1. Check if the item is already in the cart
        Optional<CartItem> existingItemOpt = cartItemRepository.findByUserAndProduct(user, product);

        if (existingItemOpt.isPresent()) {
            // 2. Item exists: Update quantity
            CartItem existingItem = existingItemOpt.get();
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
            cartItemRepository.save(existingItem);
        } else {
            // 3. Item is new: Create new cart item
            CartItem newItem = new CartItem(null, quantity, product, user);
            cartItemRepository.save(newItem);
        }
    }

    public BigDecimal getCartTotal(List<CartItem> cartItems) {
        return (BigDecimal) cartItems.stream()
            // Calculates item price * quantity
            .map(item -> item.getProduct().getPrice().multiply(new BigDecimal(item.getQuantity())))
            // Sums all subtotals
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Transactional
    public void removeItem(Long cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }

    @Transactional
    public void updateItemQuantity(Long cartItemId, int newQuantity) {
        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new IllegalArgumentException("Cart Item not found with ID: " + cartItemId));

        if (newQuantity <= 0) {
            // If quantity is 0 or less, remove the item entirely
            cartItemRepository.delete(item);
        } else {
            item.setQuantity(newQuantity);
            cartItemRepository.save(item);
        }
    }
}
