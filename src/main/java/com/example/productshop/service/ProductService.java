package com.example.productshop.service;

import com.example.productshop.domain.dto.ProductSeedDto;

public interface ProductService {

    void seedProducts(ProductSeedDto[] productSeedDtos);
}
