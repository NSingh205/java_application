package com.ecommerce.controller;

import com.ecommerce.model.Product;
import com.ecommerce.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * Handles the landing page and the search results page.
 */
@Controller
public class HomeController {

    private final ProductService productService;

    public HomeController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("categories", productService.getCategories());
        model.addAttribute("featured", productService.getFeatured());
        model.addAttribute("activePage", "home");
        return "pages/home/index";
    }

    @GetMapping("/search")
    public String search(@RequestParam(value = "q", required = false) String q, Model model) {
        List<Product> results = productService.search(q);
        model.addAttribute("categories", productService.getCategories());
        model.addAttribute("query", q);
        model.addAttribute("results", results);
        model.addAttribute("activePage", "search");
        return "pages/product/search";
    }
}
