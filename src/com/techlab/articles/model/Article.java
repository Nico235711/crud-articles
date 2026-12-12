package com.techlab.articles.model;

public abstract class Article {
    private int code;
    private String name;
    private double price;
    private Category category;
    
    public Article(int code, String name, double price, Category category) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.category = category;
    }
    public abstract String getArticleType();
    public abstract String getSpecificDetail();
    @Override
    public String toString() {
        return "Article [\n" +
        "\tcode=" + code + ",\n" +
        "\tname=" + name + "\n" +
        "\tprice=" + price + ",\n" +
        "\tcategory=" + category
                + ", getArticleType()=" + getArticleType() + ", getSpecificDetail()=" + getSpecificDetail() + "\n]";
    }
    
}
