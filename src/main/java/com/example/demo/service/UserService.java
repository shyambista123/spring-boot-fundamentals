package com.example.demo.service;

import com.example.demo.dto.UserDTO;
import com.example.demo.entities.User;

public interface UserService {
    User addUser(UserDTO userDTO);
}
