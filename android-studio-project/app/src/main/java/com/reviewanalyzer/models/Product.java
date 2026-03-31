package com.reviewanalyzer.models;

public class Product {
    private String id;
    private String name;
    private String platform;
    private int reviewCount;
    private double averageRating;

    public Product() {}

    public Product(String id, String name, String platform, int reviewCount, double averageRating) {
        this.id = id;
        this.name = name;
        this.platform = platform;
        this.reviewCount = reviewCount;
        this.averageRating = averageRating;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public int getReviewCount() {
        return reviewCount;
    }

    public void setReviewCount(int reviewCount) {
        this.reviewCount = reviewCount;
    }

    public double getAverageRating() {
        return averageRating;
    }

    public void setAverageRating(double averageRating) {
        this.averageRating = averageRating;
    }
}
