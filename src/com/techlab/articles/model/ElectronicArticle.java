package com.techlab.articles.model;

public class ElectronicArticle extends Article {
    private int warrantyMonths;

    public ElectronicArticle(int code, String name, double price, Category category, int warrantyMonths) {
        super(code, name, price, category);
        this.warrantyMonths = warrantyMonths;
    }

    public int getMonthGaranty() {
        return warrantyMonths;
    }

    public void setMonthGaranty(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getArticleType() {
        return "Electrónico";
    }

    @Override
    public String getSpecificDetail() {
        return warrantyMonths + " mes(es) de garantía";
    }
    
    public static String getSupportPhoneNumber() {
        return "0800-123-4567";
    }

    @Override
    public String toString() {
        return super.toString() + "[subtipo electrónico]";
    }
}