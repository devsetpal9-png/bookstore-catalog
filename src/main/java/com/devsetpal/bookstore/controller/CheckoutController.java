package com.devsetpal.bookstore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CheckoutController {

    @GetMapping("/checkout/success")
    public String checkoutSuccess(Model model) {
        // Data like 'orderId' is retrieved automatically from RedirectAttributes (FlashMap)
        if (!model.containsAttribute("orderId")) {
            // If they navigate directly, send them home
            return "redirect:/";
        }
        return "checkout-success";
    }
}
