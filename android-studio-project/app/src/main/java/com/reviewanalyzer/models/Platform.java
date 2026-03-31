package com.reviewanalyzer.models;

public class Platform {
    private String name;
    private String displayName;
    private String logo;
    private String description;

    public Platform() {}

    public Platform(String name, String displayName, String logo, String description) {
        this.name = name;
        this.displayName = displayName;
        this.logo = logo;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
