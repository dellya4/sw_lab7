package com.example.demo.mapper;

import com.example.demo.dto.UserDto;
import com.example.demo.entity.User;
import com.example.demo.entity.Wish;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(source = "name", target = "userName")
    @Mapping(source = "wishes", target = "wishListID", qualifiedByName = "wishesToIdList")
    UserDto toDto(User user);

    @Mapping(source = "userName", target = "name")
    @Mapping(source = "wishListID", target = "wishes", qualifiedByName = "wishesToIdList")
    User toEntity(UserDto dto);

    List<UserDto> toDtoList(List<User> users);

    @Named("wishesToIdList")
    default List<Long> wishesToIdList(List<Wish> wishes) {
        if (wishes == null) return null;
        return wishes.stream()
                .map(Wish::getId)
                .collect(Collectors.toList());
    }

}
