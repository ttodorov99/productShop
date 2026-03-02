package com.example.productshop.service;

import com.example.productshop.domain.dto.UserSeedDto;

public interface UserService {

    void seedUsers(UserSeedDto[] userSeedDtos);
}
