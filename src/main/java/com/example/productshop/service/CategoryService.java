package com.example.productshop.service;

import com.example.productshop.domain.dto.CategorySeedDto;

import java.io.IOException;

public interface CategoryService {

    void seedCategories(CategorySeedDto[] categorySeedDtos) throws IOException;
}
