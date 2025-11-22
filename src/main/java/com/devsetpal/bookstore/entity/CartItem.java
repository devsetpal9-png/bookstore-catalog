package com.devsetpal.bookstore.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cart_item")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Corresponds to cart_item_id

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    // Many-to-One relationship with Product
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // Many-to-One relationship with User (Owner of the cart)
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
