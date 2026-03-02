package com.example.productshop.web.controller;

import com.example.productshop.domain.dto.CategorySeedDto;
import com.example.productshop.domain.dto.ProductSeedDto;
import com.example.productshop.domain.dto.UserSeedDto;
import com.example.productshop.service.CategoryService;
import com.example.productshop.service.ProductService;
import com.example.productshop.service.UserService;
import com.example.productshop.util.FileUtil;
import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Controller;

import java.util.Scanner;

@Controller
public class ProductShopController implements CommandLineRunner {

    private final static String USER_JSON_FILE_PATH = "D:\\Spring\\productshop\\src\\main\\resources\\json\\users.json";
    private final static String CATEGORY_JSON_PATH = "D:\\Spring\\productshop\\src\\main\\resources\\json\\categories.json";
    private final static String PRODUCT_JSON_PATH = "D:\\Spring\\productshop\\src\\main\\resources\\json\\products.json";

    private final Gson gson;
    private final FileUtil fileUtil;
    private final UserService userService;
    private final CategoryService categoryService;
    private final ProductService productService;
    private final Scanner scanner;

    @Autowired
    public ProductShopController(Gson gson, FileUtil fileUtil, UserService userService, CategoryService categoryService, ProductService productService, Scanner scanner) {
        this.gson = gson;
        this.fileUtil = fileUtil;
        this.userService = userService;
        this.categoryService = categoryService;
        this.productService = productService;
        this.scanner = scanner;
    }

    @Override
    public void run(String... args) throws Exception {

        while (true) {

            String content;
            String command = this.scanner.nextLine();

            switch (command) {

                case "seed users":
                      content = this.fileUtil.fileContent(USER_JSON_FILE_PATH);
                     UserSeedDto[] userSeedDtos = this.gson.fromJson(content, UserSeedDto[].class);
                     this.userService.seedUsers(userSeedDtos);
                break;

                case "seed category":
                    content = this.fileUtil.fileContent(CATEGORY_JSON_PATH);

                    CategorySeedDto[] categorySeedDtos = this.gson.fromJson(content, CategorySeedDto[].class);
                    this.categoryService.seedCategories(categorySeedDtos);
                    break;

                case "seed products":
                    content = this.fileUtil.fileContent(PRODUCT_JSON_PATH);

                    ProductSeedDto[] productSeedDtos = this.gson.fromJson(content, ProductSeedDto[].class);
                    this.productService.seedProducts(productSeedDtos);
                    break;
            }
        }
    }
}
