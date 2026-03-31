package com.reviewanalyzer.models;

public class ReviewAnalysis {
    private String review;
    private String prediction;
    private double confidence;
    private String reasoning;
    private String[] keyIndicators;
    private int reviewNumber;
    private double goldProb;
    private double fakeProb;

    public ReviewAnalysis() {}

    public ReviewAnalysis(String review, String prediction, double confidence, String reasoning, String[] keyIndicators) {
        this.review = review;
        this.prediction = prediction;
        this.confidence = confidence;
        this.reasoning = reasoning;
        this.keyIndicators = keyIndicators;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public String getPrediction() {
        return prediction;
    }

    public void setPrediction(String prediction) {
        this.prediction = prediction;
    }

    public double getConfidence() {
        return confidence;
    }

    public void setConfidence(double confidence) {
        this.confidence = confidence;
    }

    public String getReasoning() {
        return reasoning;
    }

    public void setReasoning(String reasoning) {
        this.reasoning = reasoning;
    }

    public String[] getKeyIndicators() {
        return keyIndicators;
    }

    public void setKeyIndicators(String[] keyIndicators) {
        this.keyIndicators = keyIndicators;
    }

    public int getReviewNumber() {
        return reviewNumber;
    }

    public void setReviewNumber(int reviewNumber) {
        this.reviewNumber = reviewNumber;
    }

    public double getGoldProb() {
        return goldProb;
    }

    public void setGoldProb(double goldProb) {
        this.goldProb = goldProb;
    }

    public double getFakeProb() {
        return fakeProb;
    }

    public void setFakeProb(double fakeProb) {
        this.fakeProb = fakeProb;
    }
}
