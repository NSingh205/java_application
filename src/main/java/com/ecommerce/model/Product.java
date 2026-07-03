package com.ecommerce.model;

import java.util.List;

/**
 * A single product shown in the catalogue.
 *
 * This is a plain immutable value object (no database). All products are
 * created in {@link com.ecommerce.repository.ProductRepository} as in-memory
 * data, which is enough for a frontend-only demo.
 */
public class Product {

    private final String id;          // unique id, e.g. "c1"
    private final String name;        // display name
    private final String brand;       // brand / seller
    private final String category;    // category key: cricket | shirts | electronics | home
    private final double price;       // selling price (INR)
    private final double mrp;         // original / crossed-out price (INR)
    private final double rating;      // 0.0 - 5.0
    private final int ratingCount;    // number of ratings
    private final String image;       // image file name inside /images/products/
    private final String description; // short description
    private final List<String> features; // bullet-point highlights

    public Product(String id, String name, String brand, String category,
                   double price, double mrp, double rating, int ratingCount,
                   String image, String description, List<String> features) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.category = category;
        this.price = price;
        this.mrp = mrp;
        this.rating = rating;
        this.ratingCount = ratingCount;
        this.image = image;
        this.description = description;
        this.features = features;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getBrand() { return brand; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public double getMrp() { return mrp; }
    public double getRating() { return rating; }
    public int getRatingCount() { return ratingCount; }
    public String getImage() { return image; }
    public String getDescription() { return description; }
    public List<String> getFeatures() { return features; }

    /** Discount percentage, rounded, computed from mrp vs price. */
    public int getDiscountPercent() {
        if (mrp <= 0 || mrp <= price) {
            return 0;
        }
        return (int) Math.round((mrp - price) / mrp * 100.0);
    }
}
