package com.ecommerce.controller;

import com.ecommerce.model.Category;
import com.ecommerce.model.Product;
import com.ecommerce.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Handles category listing pages and single product detail pages.
 */
@Controller
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /** Category page, e.g. /category/cricket */
    @GetMapping("/category/{key}")
    public String category(@PathVariable String key, Model model,
                           RedirectAttributes redirect) {
        Category category = productService.getCategory(key);
        if (category == null) {
            redirect.addFlashAttribute("message", "That category doesn't exist.");
            return "redirect:/";
        }
        List<Product> products = productService.getByCategory(key);
        model.addAttribute("categories", productService.getCategories());
        model.addAttribute("category", category);
        model.addAttribute("products", products);
        model.addAttribute("activePage", key);
        return "pages/product/category";
    }

    /** Single product detail page, e.g. /product/c1 */
    @GetMapping("/product/{id}")
    public String product(@PathVariable String id, Model model,
                          RedirectAttributes redirect) {
        Product product = productService.getById(id);
        if (product == null) {
            redirect.addFlashAttribute("message", "That product could not be found.");
            return "redirect:/";
        }
        model.addAttribute("categories", productService.getCategories());
        model.addAttribute("product", product);
        model.addAttribute("category", productService.getCategory(product.getCategory()));
        model.addAttribute("related", productService.getRelated(product));
        model.addAttribute("activePage", product.getCategory());
        return "pages/product/detail";
    }
}
