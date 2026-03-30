package com.mycompany.pr5;

public class Category {
    private int categoryId;
    private String categoryName;
    private Integer parentCategoryId;

    public Category(int categoryId, String categoryName, Integer parentCategoryId) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.parentCategoryId = parentCategoryId;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public Integer getParentCategoryId() {
        return parentCategoryId;
    }
}
