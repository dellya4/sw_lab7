package com.example.demo.mapper;
import com.example.demo.dto.WishDto;
import com.example.demo.entity.Category;
import com.example.demo.entity.Wish;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface WishMapper {
    @Mapping(source = "title", target = "wishTitle")
    @Mapping(source = "description", target = "wishDescription")
    @Mapping(source = "reserved", target = "wishReserved")
    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "categories", target = "categoryID", qualifiedByName = "categoriesToIdList")
    WishDto toDto(Wish wish);

    @Mapping(source = "wishTitle", target = "title")
    @Mapping(source = "wishDescription", target = "description")
    @Mapping(source = "wishReserved", target = "reserved")
    Wish toEntity(WishDto wishDto);

    List<WishDto> toDtoList(List<Wish> wishes);

    @Named("categoriesToId")
    default List<Long> categoriesToIdLost(List<Category> categories) {
        if  (categories == null || categories.isEmpty()) {
            return null;
        }
        return categories.stream().
                map(Category::getId).
                collect(Collectors.toList());
    }
}

