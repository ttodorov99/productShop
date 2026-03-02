package com.example.productshop.domain.dto;

import com.example.productshop.domain.entity.Category;
import com.example.productshop.domain.entity.User;
import com.google.gson.annotations.Expose;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Set;

public class ProductSeedDto implements Serializable {

    @Expose
    @NotNull(message = "Name can not be null")
    @Size(min = 3, message = "Name should be at least 3 symbols")
    private String name;

    @Expose
    @NotNull(message = "Price can not be null")
    @Min(value = 0, message = "Price can not be negative")
    private BigDecimal price;

    @Expose
    @NotNull(message = "Seller can not be null")
    private User seller;

    @Expose
    private User buyer;

    @Expose
    @NotNull(message = "Categories cannot be null")
    private Set<Category> categories;

    public ProductSeedDto() {
    }

    public ProductSeedDto(String name, BigDecimal price, User seller, User buyer) {
        this.name = name;
        this.price = price;
        this.seller = seller;
        this.buyer = buyer;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public User getSeller() {
        return seller;
    }

    public void setSeller(User seller) {
        this.seller = seller;
    }

    public User getBuyer() {
        return buyer;
    }

    public void setBuyer(User buyer) {
        this.buyer = buyer;
    }

    public Set<Category> getCategories() {
        return categories;
    }

    public void setCategories(Set<Category> categories) {
        this.categories = categories;
    }
}
