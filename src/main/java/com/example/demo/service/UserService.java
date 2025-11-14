package com.example.demo.service;

import com.example.demo.dto.UserDto;

import java.util.List;

public interface UserService {
    List<UserDto> getUsers();
    UserDto addUser(UserDto dto);
    UserDto getUser(Long id);
    UserDto updateUser(Long id, UserDto dto);
    boolean deleteUser(Long id);
}
