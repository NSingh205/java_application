package com.ecommerce.service;

import com.ecommerce.model.Category;
import com.ecommerce.model.Product;
import com.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Business layer between the controllers and the in-memory repository.
 * Provides look-ups and small helpers (search, featured products).
 */
@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Category> getCategories() {
        return repository.findAllCategories();
    }

    public Category getCategory(String key) {
        return repository.findCategory(key);
    }

    public List<Product> getByCategory(String category) {
        return repository.findByCategory(category);
    }

    public Product getById(String id) {
        return repository.findById(id);
    }

    /**
     * A handful of products from across categories for the home page carousel.
     */
    public List<Product> getFeatured() {
        List<Product> featured = new ArrayList<>();
        for (Category c : repository.findAllCategories()) {
            List<Product> inCat = repository.findByCategory(c.getKey());
            for (int i = 0; i < Math.min(4, inCat.size()); i++) {
                featured.add(inCat.get(i));
            }
        }
        return featured;
    }

    /**
     * Simple case-insensitive search over product name and brand.
     */
    public List<Product> search(String query) {
        List<Product> result = new ArrayList<>();
        if (query == null || query.isBlank()) {
            return result;
        }
        String q = query.toLowerCase(Locale.ROOT).trim();
        for (Product p : repository.findAll()) {
            if (p.getName().toLowerCase(Locale.ROOT).contains(q)
                    || p.getBrand().toLowerCase(Locale.ROOT).contains(q)) {
                result.add(p);
            }
        }
        return result;
    }

    /** Up to four "related" products from the same category (excluding one). */
    public List<Product> getRelated(Product product) {
        List<Product> related = new ArrayList<>();
        for (Product p : repository.findByCategory(product.getCategory())) {
            if (!p.getId().equals(product.getId())) {
                related.add(p);
            }
            if (related.size() == 4) {
                break;
            }
        }
        return related;
    }
}
