package ca.ulaval.glo2003.domain;

public class ProductFilters {
    private final String sellerId;
    private final String title;
    private final ProductCategory category;
    private final Double minPrice;
    private final Double maxPrice;

    public ProductFilters(String sellerId, String title, ProductCategory category,
                          Double minPrice, Double maxPrice) {
        this.sellerId = sellerId;
        this.title = title;
        this.category = category;
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
    }

    public String getSellerId() { return sellerId; }
    public String getTitle() { return title; }
    public ProductCategory getCategory() { return category; }
    public Double getMinPrice() { return minPrice; }
    public Double getMaxPrice() { return maxPrice; }
}