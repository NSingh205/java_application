package com.ecommerce.model;

/**
 * A product category used for the top navigation strip and the home-page
 * category cards.
 */
public class Category {

    private final String key;      // url key, e.g. "cricket"
    private final String label;    // display name, e.g. "Cricket Store"
    private final String tagline;  // short marketing line
    private final String icon;     // emoji icon used on cards / nav

    public Category(String key, String label, String tagline, String icon) {
        this.key = key;
        this.label = label;
        this.tagline = tagline;
        this.icon = icon;
    }

    public String getKey() { return key; }
    public String getLabel() { return label; }
    public String getTagline() { return tagline; }
    public String getIcon() { return icon; }
}
