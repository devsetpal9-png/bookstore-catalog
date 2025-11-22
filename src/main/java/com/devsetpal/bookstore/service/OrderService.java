package com.devsetpal.bookstore.service;

import com.devsetpal.bookstore.entity.CartItem;
import com.devsetpal.bookstore.entity.Order;
import com.devsetpal.bookstore.entity.OrderItem;
import com.devsetpal.bookstore.entity.User;
import com.devsetpal.bookstore.repository.CartItemRepository;
import com.devsetpal.bookstore.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
import com.devsetpal.bookstore.entity.Order;
import com.devsetpal.bookstore.entity.User;
import com.devsetpal.bookstore.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartItemRepository cartItemRepository; // For clearing the cart
    private final CartService cartService; // For calculating totals and fetching items

    public OrderService(OrderRepository orderRepository, CartItemRepository cartItemRepository, CartService cartService) {
        this.orderRepository = orderRepository;
        this.cartItemRepository = cartItemRepository;
        this.cartService = cartService;
    }

    /**
     * Executes the full checkout transaction:
     * 1. Fetches items from the cart.
     * 2. Creates the Order and OrderItem records.
     * 3. Clears the user's shopping cart.
     */
    @Transactional
    public Order placeOrder(User user) {
        List<CartItem> cartItems = cartService.getCartItems(user);

        if (cartItems.isEmpty()) {
            throw new IllegalStateException("Cannot place an order, the cart is empty.");
        }

        // 1. Calculate the total
        BigDecimal totalAmount = cartService.getCartTotal(cartItems);

        // 2. Create the Order object
        Order newOrder = new Order();
        newOrder.setUser(user);
        newOrder.setTotalAmount(totalAmount);
        // Note: orderDate is set automatically by the entity constructor

        // 3. Convert CartItems to OrderItems
        List<OrderItem> orderItems = cartItems.stream()
                .map(cartItem -> {
                    OrderItem orderItem = new OrderItem();
                    orderItem.setOrder(newOrder); // Link back to the new order
                    orderItem.setProduct(cartItem.getProduct());
                    orderItem.setQuantity(cartItem.getQuantity());
                    orderItem.setPriceAtPurchase(cartItem.getProduct().getPrice()); // Record the current price
                    return orderItem;
                })
                .collect(Collectors.toList());

        newOrder.setItems(orderItems);

        // 4. Save the new Order (and OrderItems via Cascade)
        orderRepository.save(newOrder);

        // 5. Clear the cart items for the user
        cartItemRepository.deleteAllByUser(user);

        return newOrder;
    }

    public List<Order> getOrdersByUser(User user) {
        return orderRepository.findByUser(user);
    }
}
