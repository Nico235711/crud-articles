package com.techlab.articles.model;

public class FoodArticle extends Article {
    private int expirationDate;
    public FoodArticle(int code, String name, double price, Category category, int expirationDate) {
            super(code, name, price, category);
            this.expirationDate = expirationDate;
        }
    public int getExpiredDate() {
        return expirationDate;
    }
    public void setExpiredDate(int expirationDate) {
        this.expirationDate = expirationDate;
    }
    
    @Override
    public String getArticleType() {
        return "Alimenticio";
    }
    @Override
    public String getSpecificDetail() {
        return "Vence el " + expirationDate;
    }
    @Override
    public String toString() {
        return super.toString() + "[subtipo alimenticio]";
    }
}