package com.example.productshop.service.impl;

import com.example.productshop.domain.dto.UserSeedDto;
import com.example.productshop.domain.entity.User;
import com.example.productshop.repository.UserRepository;
import com.example.productshop.service.UserService;
import com.example.productshop.util.ValidatorUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final ValidatorUtil validatorUtil;
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;

    @Autowired
    public UserServiceImpl(ValidatorUtil validatorUtil, ModelMapper modelMapper, UserRepository userRepository) {
        this.validatorUtil = validatorUtil;
        this.modelMapper = modelMapper;
        this.userRepository = userRepository;
    }


    @Override
    public void seedUsers(UserSeedDto[] userSeedDtos) {

        for (UserSeedDto userSeedDto : userSeedDtos) {
            if(!this.validatorUtil.isValid(userSeedDto)){
                this.validatorUtil.violations(userSeedDto)
                        .forEach(v -> System.out.println(v.getMessage()));
                continue;
            }

            User user = this.modelMapper.map(userSeedDto, User.class);

            this.userRepository.saveAndFlush(user);
        }

    }
}
