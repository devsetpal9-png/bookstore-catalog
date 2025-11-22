package com.devsetpal.bookstore.controller;

import com.devsetpal.bookstore.entity.Order;
import com.devsetpal.bookstore.entity.User;
import com.devsetpal.bookstore.service.OrderService;
import com.devsetpal.bookstore.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    private final UserService userService; // <-- Assuming you have a UserService to find the User object

    public OrderController(OrderService orderService, UserService userService) {
        this.orderService = orderService;
        this.userService = userService;
    }

    @GetMapping("/history")
    public String showOrderHistory(Model model) {

        // 1. Get the authenticated username
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();

        // Check if the user is actually logged in (not "anonymousUser")
        if (currentUsername.equals("anonymousUser")) {
            // Redirect to login if they are not logged in
            return "redirect:/login";
        }

        // 2. Fetch the User entity
        // Note: Your UserService must have a findByUsername method
        User user = userService.findByUsername(currentUsername);

        // 3. Fetch the user's orders using the service method we just created
        List<Order> orderHistory = orderService.getOrdersByUser(user);

        // 4. Add the order list to the Model for the view
        model.addAttribute("orders", orderHistory);

        return "order-history"; // Will look for src/main/resources/templates/order-history.html
    }
}
