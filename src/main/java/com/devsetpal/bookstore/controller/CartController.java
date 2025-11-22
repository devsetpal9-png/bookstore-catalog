package com.devsetpal.bookstore.controller;

import com.devsetpal.bookstore.entity.CartItem;
import com.devsetpal.bookstore.entity.User;
import com.devsetpal.bookstore.service.CartService;
import com.devsetpal.bookstore.service.UserService; // Assuming you have this service
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;
import java.util.List;
import java.math.BigDecimal;
import com.devsetpal.bookstore.entity.Order;
import com.devsetpal.bookstore.service.OrderService;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;
    private final UserService userService;// Inject your UserService
    private final OrderService orderService;


    public CartController(CartService cartService, UserService userService, OrderService orderService) {
        this.cartService = cartService;
        this.userService = userService;
        this.orderService = orderService;
    }

    @GetMapping
    public String viewCart(Model model) {
        // --- 1. Get the current authenticated user ---
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();

        if (authentication.getName().equals("anonymousUser")) {
            // Not logged in, redirect to login page
            model.addAttribute("error", "Please log in to view your cart.");
            return "login";
        }

        // Fetch the User entity (assuming userService.findByUsername() works)
        User user = userService.findByUsername(currentUsername)
                .orElse(null);

        if (user == null) {
            return "redirect:/login";
        }

        // --- 2. Fetch cart items and calculate total ---
        List<CartItem> cartItems = cartService.getCartItems(user);
        BigDecimal cartTotal = cartService.getCartTotal(cartItems);

        // --- 3. Add to model and return view ---
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("cartTotal", cartTotal);
        model.addAttribute("hasItems", !cartItems.isEmpty());

        return "cart"; // Looks for src/main/resources/templates/cart.html
    }


    /**
     * Handles the "Add to Cart" POST request from the catalog page.
     */
    @PostMapping("/add")
    public String addToCart(@RequestParam("productId") Long productId,
                            RedirectAttributes redirectAttributes) {

        // --- 1. Get the current authenticated user ---
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();

        // Fetch the User entity (assuming this method exists in your UserService)
        User user = userService.findByUsername(currentUsername)
                .orElse(null); // Handle error if user not found

        if (user == null || authentication.getName().equals("anonymousUser")) {
            // User is not logged in or doesn't exist. Redirect to log in.
            redirectAttributes.addFlashAttribute("error", "You must be logged in to add items to your cart.");
            return "redirect:/login";
        }

        // --- 2. Add the product to the cart ---
        // We hardcode quantity to 1 for the initial click
        cartService.addProductToCart(user, productId, 1);

        // --- 3. Redirect back to the index page ---
        redirectAttributes.addFlashAttribute("success", "Item added to cart successfully!");
        return "redirect:/";
    }

    /**
     * Handles the POST request to remove a specific item from the cart.
     */
    @PostMapping("/remove")
    public String removeItemFromCart(@RequestParam("cartItemId") Long cartItemId,
                                     RedirectAttributes redirectAttributes) {
        try {
            cartService.removeItem(cartItemId);
            redirectAttributes.addFlashAttribute("success", "Item removed from cart.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error removing item.");
        }
        return "redirect:/cart";
    }

    /**
     * Handles the POST request to update the quantity of a specific item.
     */
    @PostMapping("/update")
    public String updateCartItemQuantity(@RequestParam("cartItemId") Long cartItemId,
                                         @RequestParam("quantity") int quantity,
                                         RedirectAttributes redirectAttributes) {
        try {
            cartService.updateItemQuantity(cartItemId, quantity);
            redirectAttributes.addFlashAttribute("success", "Cart updated.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error updating cart.");
        }
        return "redirect:/cart";
    }

    @PostMapping("/checkout")
    public String checkout(RedirectAttributes redirectAttributes) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();

        User user = userService.findByUsername(currentUsername).orElse(null);

        if (user == null) {
            redirectAttributes.addFlashAttribute("error", "Please log in to complete your purchase.");
            return "redirect:/login";
        }

        try {
            Order placedOrder = orderService.placeOrder(user);

            // Redirect to a success page, passing the order ID for confirmation
            redirectAttributes.addFlashAttribute("successOrder", "Your order has been placed successfully!");
            redirectAttributes.addFlashAttribute("orderId", placedOrder.getId());
            return "redirect:/checkout/success";

        } catch (IllegalStateException e) {
            // Error if cart is empty
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/cart";
        } catch (Exception e) {
            // General error
            redirectAttributes.addFlashAttribute("error", "An error occurred during checkout.");
            return "redirect:/cart";
        }
    }
}




