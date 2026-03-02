package com.example.productshop.util.impl;

import com.example.productshop.domain.dto.ProductSeedDto;
import com.example.productshop.domain.entity.Category;
import com.example.productshop.domain.entity.Product;
import com.example.productshop.domain.entity.User;
import com.example.productshop.repository.CategoryRepository;
import com.example.productshop.repository.ProductRepository;
import com.example.productshop.repository.UserRepository;
import com.example.productshop.service.ProductService;
import com.example.productshop.util.ValidatorUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;
    private final ValidatorUtil validatorUtil;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository, UserRepository userRepository, CategoryRepository categoryRepository, ModelMapper modelMapper, ValidatorUtil validatorUtil) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.modelMapper = modelMapper;
        this.validatorUtil = validatorUtil;
    }


    @Override
    public void seedProducts(ProductSeedDto[] productSeedDtos) {

        for (ProductSeedDto productSeedDto : productSeedDtos) {

            productSeedDto.setSeller(this.getRandomSeller());
            productSeedDto.setBuyer(this.getRandomBuyer());
            productSeedDto.setCategories(this.getRandomCategories());

            if(!this.validatorUtil.isValid(productSeedDto)){
                this.validatorUtil.violations(productSeedDto)
                        .forEach(v-> System.out.println(v.getMessage()));

                continue;
            }


            Product product = this.modelMapper.map(productSeedDto, Product.class);
            this.productRepository.saveAndFlush(product);
        }
    }

    private User getRandomSeller(){

        Random random = new Random();

        int id = random.nextInt((int) this.userRepository.count() - 1) + 1;

        return this.userRepository.getOne(id);
    }

    private User getRandomBuyer(){
        Random random = new Random();

        int id = random.nextInt((int) this.userRepository.count() - 1) + 1;

        if(id % 4 == 0){
            return null;
        }

        return this.userRepository.getOne(id);
    }

    private Category getRandomCategory(){
        Random random = new Random();

        int id = random.nextInt((int) this.categoryRepository.count() - 1) + 1;

        return this.categoryRepository.findById(id).orElse(null);
    }

    private Set<Category> getRandomCategories(){

        Set<Category> categories = new HashSet<>();
        Random random = new Random();

        int size = random.nextInt((int) this.categoryRepository.count() - 1) + 1;

        for (int i = 0; i < size; i++){
            categories.add(getRandomCategory());
        }

        return categories;
    }
}
