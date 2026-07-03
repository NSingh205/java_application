package com.ecommerce.controller;

import com.ecommerce.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Renders the cart page shell. The cart contents themselves are stored in the
 * browser (localStorage) and rendered by JavaScript, since this demo has no
 * database or user accounts.
 */
@Controller
public class CartController {

    private final ProductService productService;

    public CartController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/cart")
    public String cart(Model model) {
        model.addAttribute("categories", productService.getCategories());
        model.addAttribute("activePage", "cart");
        return "pages/cart/cart";
    }
}
