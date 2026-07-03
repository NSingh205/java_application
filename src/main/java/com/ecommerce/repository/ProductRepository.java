package com.ecommerce.repository;

import com.ecommerce.model.Category;
import com.ecommerce.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * In-memory "database" of products and categories.
 *
 * There is no real database in this project (frontend-only demo), so every
 * product is hard-coded here once at start-up and served from memory.
 */
@Repository
public class ProductRepository {

    private final List<Category> categories = new ArrayList<>();
    private final List<Product> products = new ArrayList<>();

    public ProductRepository() {
        loadCategories();
        loadCricket();
        loadShirts();
        loadElectronics();
        loadHome();
    }

    // ------------------------------------------------------------------ //
    //  Categories (top navigation + home page cards)
    // ------------------------------------------------------------------ //
    private void loadCategories() {
        categories.add(new Category("cricket", "Cricket Store",
                "Bats, balls & full kit for every player", "🏏"));
        categories.add(new Category("shirts", "Men's Shirts",
                "Formal, casual & everyday styles", "👕"));
        categories.add(new Category("electronics", "Electronics",
                "Gadgets, audio & accessories", "🎧"));
        categories.add(new Category("home", "Home & Kitchen",
                "Appliances & essentials for your home", "🏠"));
    }

    // ------------------------------------------------------------------ //
    //  Cricket
    // ------------------------------------------------------------------ //
    private void loadCricket() {
        add("c1", "English Willow Cricket Bat", "SG", "cricket", 4499, 6999, 4.5, 1832,
                "Professional grade English willow bat with a big sweet spot and thick edges.",
                Arrays.asList("Grade 1 English willow", "Short handle", "Ideal for hard tennis & leather ball"));
        add("c2", "Leather Cricket Ball (Pack of 2)", "SS", "cricket", 899, 1499, 4.3, 942,
                "Hand-stitched alum-tanned leather balls for match and practice play.",
                Arrays.asList("Genuine leather", "156 g regulation weight", "Ideal for 40+ overs"));
        add("c3", "Batting Gloves", "DSC", "cricket", 799, 1299, 4.4, 611,
                "Lightweight batting gloves with high-density foam protection.",
                Arrays.asList("Sweat-absorbing lining", "Split-finger design", "Ambidextrous fit"));
        add("c4", "Batting Leg Pads", "GM", "cricket", 1299, 1999, 4.2, 388,
                "Lightweight moulded leg guards with breathable bolster.",
                Arrays.asList("High-density foam", "Adjustable straps", "Men's full size"));
        add("c5", "Cricket Helmet", "Masuri", "cricket", 1999, 2999, 4.6, 512,
                "Steel-grille cricket helmet with a shock-absorbing shell.",
                Arrays.asList("Adjustable fit dial", "Stainless steel grille", "Lightweight ABS shell"));
        add("c6", "Team Cricket Jersey", "Nivia", "cricket", 649, 999, 4.1, 1204,
                "Quick-dry polyester jersey with breathable mesh panels.",
                Arrays.asList("Dry-fit fabric", "Round neck", "Sizes S-XXL"));
        add("c7", "Cricket Spikes Shoes", "Puma", "cricket", 2799, 4499, 4.5, 733,
                "Studded cricket shoes with cushioned sole for extra grip.",
                Arrays.asList("Metal + rubber spikes", "Cushioned midsole", "Ankle support"));
        add("c8", "Cricket Kit Bag (Wheelie)", "SG", "cricket", 2499, 3699, 4.4, 456,
                "Spacious wheelie kit bag that fits the entire cricket gear set.",
                Arrays.asList("Two large compartments", "Smooth wheels", "Padded shoulder strap"));
        add("c9", "Spring-Back Stumps Set", "SS", "cricket", 1599, 2299, 4.3, 289,
                "Full stumps set with spring-return base and bails.",
                Arrays.asList("Set of 6 stumps", "Auto spring-back", "Includes bails"));
        add("c10", "Abdominal Guard", "Shrey", "cricket", 349, 599, 4.0, 421,
                "Contoured protective guard with comfortable elastic waistband.",
                Arrays.asList("Impact-resistant shell", "Soft edges", "One size"));
        add("c11", "Sports Wristband (Pair)", "Nivia", "cricket", 199, 399, 4.2, 977,
                "Cotton terry wristbands to keep sweat off during play.",
                Arrays.asList("Absorbent cotton", "Stretch fit", "Pack of 2"));
        add("c12", "Cricket Sun Cap", "SG", "cricket", 299, 499, 4.1, 640,
                "Breathable cotton cap with wide brim for sun protection.",
                Arrays.asList("Adjustable strap", "UV protection", "Unisex"));
    }

    // ------------------------------------------------------------------ //
    //  Men's Shirts
    // ------------------------------------------------------------------ //
    private void loadShirts() {
        add("s1", "Classic White Formal Shirt", "Van Heusen", "shirts", 1099, 1999, 4.4, 2210,
                "Crisp white slim-fit formal shirt in wrinkle-resistant cotton.",
                Arrays.asList("100% cotton", "Slim fit", "Full sleeve"));
        add("s2", "Sky Blue Casual Shirt", "Peter England", "shirts", 899, 1599, 4.3, 1740,
                "Soft cotton casual shirt perfect for everyday wear.",
                Arrays.asList("Breathable cotton", "Regular fit", "Button-down collar"));
        add("s3", "Checked Flannel Shirt", "Roadster", "shirts", 999, 1799, 4.2, 1385,
                "Warm brushed-flannel checked shirt for a rugged casual look.",
                Arrays.asList("Brushed cotton flannel", "Full sleeve", "Curved hem"));
        add("s4", "Black Cotton T-Shirt", "H&M", "shirts", 499, 899, 4.5, 3120,
                "Everyday round-neck t-shirt in premium combed cotton.",
                Arrays.asList("180 GSM cotton", "Round neck", "Pre-shrunk"));
        add("s5", "Navy Polo T-Shirt", "US Polo Assn.", "shirts", 799, 1499, 4.4, 2044,
                "Classic pique polo with ribbed collar and cuffs.",
                Arrays.asList("Cotton pique", "3-button placket", "Regular fit"));
        add("s6", "Denim Shirt", "Levi's", "shirts", 1499, 2499, 4.3, 987,
                "Mid-wash denim shirt with a timeless casual vibe.",
                Arrays.asList("100% cotton denim", "Chest pockets", "Full sleeve"));
        add("s7", "Linen Summer Shirt", "Fabindia", "shirts", 1299, 2199, 4.2, 654,
                "Breathable pure-linen shirt that keeps you cool all day.",
                Arrays.asList("100% linen", "Relaxed fit", "Mandarin collar"));
        add("s8", "Graphic Printed T-Shirt", "Bewakoof", "shirts", 449, 799, 4.1, 2760,
                "Fun graphic-print tee in soft bio-washed cotton.",
                Arrays.asList("Bio-washed cotton", "Half sleeve", "Vibrant print"));
        add("s9", "Cotton Kurta", "Manyavar", "shirts", 1199, 1999, 4.5, 1122,
                "Straight-cut ethnic kurta ideal for festive occasions.",
                Arrays.asList("Soft cotton blend", "Mandarin collar", "Side slits"));
        add("s10", "Pullover Hoodie", "Nike", "shirts", 1999, 2999, 4.6, 1890,
                "Cosy fleece-lined hoodie with front kangaroo pocket.",
                Arrays.asList("Fleece interior", "Adjustable drawcord", "Ribbed cuffs"));
        add("s11", "Henley Full-Sleeve Shirt", "Jack & Jones", "shirts", 899, 1599, 4.3, 733,
                "Textured henley with a button placket for smart-casual looks.",
                Arrays.asList("Cotton stretch", "Henley neck", "Slim fit"));
        add("s12", "Oxford Button-Down Shirt", "Allen Solly", "shirts", 1199, 1999, 4.4, 1450,
                "Versatile oxford-weave shirt that dresses up or down.",
                Arrays.asList("Oxford cotton", "Button-down collar", "Smart fit"));
    }

    // ------------------------------------------------------------------ //
    //  Electronics
    // ------------------------------------------------------------------ //
    private void loadElectronics() {
        add("e1", "Wireless Over-Ear Headphones", "Sony", "electronics", 4999, 7999, 4.6, 5320,
                "Active noise-cancelling headphones with 30-hour battery life.",
                Arrays.asList("Active noise cancellation", "30 hr battery", "Bluetooth 5.2"));
        add("e2", "Smartphone (128 GB)", "Samsung", "electronics", 18999, 22999, 4.4, 8912,
                "6.5-inch AMOLED smartphone with a 50 MP triple camera.",
                Arrays.asList("50 MP triple camera", "5000 mAh battery", "120 Hz AMOLED"));
        add("e3", "14\" Thin & Light Laptop", "HP", "electronics", 52999, 64999, 4.5, 2310,
                "Slim aluminium laptop with a fast SSD for work and study.",
                Arrays.asList("16 GB RAM / 512 GB SSD", "Backlit keyboard", "Full-HD IPS display"));
        add("e4", "Smartwatch", "Noise", "electronics", 2499, 4999, 4.2, 6740,
                "AMOLED smartwatch with SpO2, heart-rate and 100+ sport modes.",
                Arrays.asList("1.8\" AMOLED", "Bluetooth calling", "7-day battery"));
        add("e5", "Portable Bluetooth Speaker", "JBL", "electronics", 2999, 4499, 4.5, 4128,
                "Waterproof speaker with punchy bass and 12-hour playtime.",
                Arrays.asList("IPX7 waterproof", "12 hr playtime", "Deep bass"));
        add("e6", "Wireless Mouse", "Logitech", "electronics", 799, 1299, 4.6, 9210,
                "Silent-click wireless mouse with an 18-month battery.",
                Arrays.asList("Silent clicks", "USB receiver", "Ergonomic grip"));
        add("e7", "Mechanical Keyboard", "Redgear", "electronics", 2299, 3499, 4.3, 1875,
                "RGB mechanical keyboard with tactile blue switches.",
                Arrays.asList("Blue switches", "RGB backlight", "Anti-ghosting keys"));
        add("e8", "20000 mAh Power Bank", "Mi", "electronics", 1799, 2499, 4.4, 7650,
                "Fast-charging power bank with dual USB output.",
                Arrays.asList("18 W fast charge", "Dual USB output", "Type-C input"));
        add("e9", "True Wireless Earbuds", "boAt", "electronics", 1299, 2999, 4.2, 11230,
                "TWS earbuds with deep bass and low-latency gaming mode.",
                Arrays.asList("40 hr total playback", "ENx clear calls", "Low-latency mode"));
        add("e10", "Action Camera 4K", "GoPro", "electronics", 8999, 12999, 4.5, 1420,
                "Rugged 4K action camera with electronic stabilisation.",
                Arrays.asList("4K/60 fps video", "Waterproof", "HyperSmooth stabilisation"));
        add("e11", "10\" Android Tablet", "Lenovo", "electronics", 13999, 17999, 4.3, 2065,
                "Big-screen tablet great for streaming, reading and notes.",
                Arrays.asList("2K display", "Quad speakers", "7000 mAh battery"));
        add("e12", "65 W USB-C Fast Charger", "Anker", "electronics", 1499, 1999, 4.6, 3380,
                "Compact GaN charger that powers phones and laptops.",
                Arrays.asList("65 W GaN", "Single USB-C port", "Foldable pins"));
    }

    // ------------------------------------------------------------------ //
    //  Home & Kitchen
    // ------------------------------------------------------------------ //
    private void loadHome() {
        add("h1", "Mixer Grinder (750 W)", "Philips", "home", 3499, 4999, 4.4, 6210,
                "Powerful 750 W mixer grinder with three stainless steel jars.",
                Arrays.asList("750 W motor", "3 jars", "Overload protection"));
        add("h2", "Non-Stick Cookware Set", "Prestige", "home", 2299, 3499, 4.3, 4180,
                "5-piece non-stick cookware set safe for everyday cooking.",
                Arrays.asList("5-piece set", "Non-stick coating", "Gas + induction base"));
        add("h3", "Insulated Steel Water Bottle", "Milton", "home", 599, 999, 4.5, 8320,
                "Vacuum-insulated bottle that keeps drinks hot/cold for hours.",
                Arrays.asList("24 hr cold / 12 hr hot", "Leak-proof", "1 litre"));
        add("h4", "Designer Wall Clock", "Ajanta", "home", 699, 1199, 4.2, 1540,
                "Silent-sweep wall clock that adds charm to any room.",
                Arrays.asList("Silent movement", "30 cm dial", "Easy to hang"));
        add("h5", "Cotton Double Bedsheet", "Bombay Dyeing", "home", 899, 1599, 4.4, 3260,
                "Soft 100% cotton double bedsheet with two pillow covers.",
                Arrays.asList("144 TC cotton", "Fade-resistant print", "2 pillow covers"));
        add("h6", "LED Table Lamp", "Wipro", "home", 799, 1299, 4.3, 2110,
                "Eye-comfort LED lamp with adjustable brightness levels.",
                Arrays.asList("3 brightness modes", "Flicker-free", "Touch control"));
        add("h7", "16-Piece Dinner Set", "Cello", "home", 1299, 2199, 4.2, 1780,
                "Lightweight opal-glass dinner set for family meals.",
                Arrays.asList("Opal glass", "Microwave safe", "Serves 4"));
        add("h8", "Memory Foam Pillow (Pair)", "Sleepwell", "home", 1099, 1899, 4.5, 2940,
                "Contour memory-foam pillows for better neck support.",
                Arrays.asList("Memory foam", "Breathable cover", "Pack of 2"));
        add("h9", "Handheld Vacuum Cleaner", "Eureka Forbes", "home", 2999, 4499, 4.1, 1360,
                "Compact vacuum cleaner for car, sofa and quick clean-ups.",
                Arrays.asList("Strong suction", "Washable filter", "Multiple nozzles"));
        add("h10", "Digital Air Fryer (4 L)", "Instant", "home", 4999, 7499, 4.5, 5210,
                "Oil-free air fryer with 8 preset cooking programs.",
                Arrays.asList("4 L capacity", "8 presets", "Up to 90% less oil"));
        add("h11", "Blackout Window Curtains (Set of 2)", "Story@Home", "home", 999, 1799, 4.3, 2480,
                "Room-darkening curtains that cut heat, light and noise.",
                Arrays.asList("Blackout fabric", "7 ft long", "Set of 2"));
        add("h12", "Stackable Storage Boxes (Set of 3)", "SimpliCo", "home", 749, 1299, 4.2, 1195,
                "Clear stackable storage boxes to organise any space.",
                Arrays.asList("Set of 3 sizes", "Stackable design", "Clip-lock lids"));
    }

    // ------------------------------------------------------------------ //
    //  Helpers
    // ------------------------------------------------------------------ //
    private void add(String id, String name, String brand, String category,
                     double price, double mrp, double rating, int ratingCount,
                     String description, List<String> features) {
        products.add(new Product(id, name, brand, category, price, mrp, rating,
                ratingCount, id + ".svg", description, features));
    }

    public List<Category> findAllCategories() {
        return categories;
    }

    public Category findCategory(String key) {
        return categories.stream()
                .filter(c -> c.getKey().equalsIgnoreCase(key))
                .findFirst()
                .orElse(null);
    }

    public List<Product> findAll() {
        return products;
    }

    public List<Product> findByCategory(String category) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                result.add(p);
            }
        }
        return result;
    }

    public Product findById(String id) {
        return products.stream()
                .filter(p -> p.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }
}
