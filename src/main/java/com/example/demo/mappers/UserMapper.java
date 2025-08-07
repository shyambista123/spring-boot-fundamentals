package com.example.demo.mappers;

import com.example.demo.dto.UserDTO;
import com.example.demo.entities.User;

public class UserMapper {
    public static UserDTO toDTO(User user){
        return new UserDTO(user.getName(), user.getEmail(), user.getMobileNumber());
    }

    public static User toEntity(UserDTO userDTO){
        return new User(userDTO.getName(), userDTO.getEmail(), userDTO.getMobileNumber());
    }
}
