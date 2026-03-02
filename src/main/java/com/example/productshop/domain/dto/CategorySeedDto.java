package com.example.productshop.domain.dto;

import com.google.gson.annotations.Expose;

import javax.validation.constraints.Size;
import java.io.Serializable;

public class CategorySeedDto implements Serializable {

    @Expose
    @Size(min = 3, max = 15, message = "Name should be between 3 and 15")
    private String name;

    public CategorySeedDto(String name) {
        this.name = name;
    }

    public CategorySeedDto() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
