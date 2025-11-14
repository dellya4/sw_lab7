package com.example.demo.service;

import com.example.demo.dto.UserDto;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public List<UserDto> getUsers() {
        List<User> users = userRepository.findAll();
        return userMapper.toDtoList(users);
    }

    @Override
    public UserDto addUser(UserDto dto) {
        User u = userMapper.toEntity(dto);
        User createUser = userRepository.save(u);
        return userMapper.toDto(createUser);
    }

    @Override
    public UserDto getUser(Long id) {
        User user  = userRepository.findById(id).orElse(null);

        if (user == null){
            return null;
        }

        return userMapper.toDto(user);
    }

    @Override
    public UserDto updateUser(Long id, UserDto dto) {
        User u = userRepository.findById(id).orElse(null);
        if (u == null){
            return null;
        }
        User user = userMapper.toEntity(dto);
        User updateUser = userRepository.save(user);

        return userMapper.toDto(updateUser);
    }

    @Override
    public boolean deleteUser(Long id) {
        UserDto dto = getUser(id);
        if (dto == null){
            return false;
        }
        userRepository.deleteById(id);
        return true;
    }
}
