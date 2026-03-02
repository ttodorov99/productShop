package com.example.productshop.service.impl;

import com.example.productshop.domain.dto.CategorySeedDto;
import com.example.productshop.domain.entity.Category;
import com.example.productshop.domain.entity.User;
import com.example.productshop.repository.CategoryRepository;
import com.example.productshop.service.CategoryService;
import com.example.productshop.util.FileUtil;
import com.example.productshop.util.ValidatorUtil;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final ModelMapper modelMapper;
    private final CategoryRepository categoryRepository;
    private final ValidatorUtil validatorUtil;

    public CategoryServiceImpl( ModelMapper modelMapper, CategoryRepository categoryRepository, ValidatorUtil validatorUtil) {
        this.modelMapper = modelMapper;
        this.categoryRepository = categoryRepository;
        this.validatorUtil = validatorUtil;
    }


    @Override
    public void seedCategories(CategorySeedDto[] categorySeedDtos) throws IOException {

        for (CategorySeedDto categorySeedDto : categorySeedDtos) {

            if(!this.validatorUtil.isValid(categorySeedDto)){
                this.validatorUtil.violations(categorySeedDto)
                        .forEach(v -> System.out.println(v.getMessage()));
                continue;
            }

            Category category = this.modelMapper.map(categorySeedDto, Category.class);
            this.categoryRepository.saveAndFlush(category);
        }
    }
}
