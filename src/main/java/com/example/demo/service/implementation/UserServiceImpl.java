package com.example.demo.service.implementation;

import com.example.demo.dto.UserDTO;
import com.example.demo.entities.User;
import com.example.demo.mappers.UserMapper;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User addUser(UserDTO userDTO){
        User newUser = UserMapper.toEntity(userDTO);
        newUser.setMobileNumber(userDTO.getMobileNumber());

        userRepository.save(newUser);
        return newUser;
    }
}
