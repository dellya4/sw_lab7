package com.example.demo.mapper;

import com.example.demo.dto.CategoryDto;
import com.example.demo.entity.Category;
import com.example.demo.entity.Wish;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    @Mapping(source = "name", target = "categoryName")
    @Mapping(source = "wishList", target = "wishListID", qualifiedByName = "wishListToIdList")
    CategoryDto toDto(Category category);

    @Mapping(source = "categoryName", target = "name")
    @Mapping(source = "wishListID", target = "wishList", qualifiedByName = "idListToWishList")
    Category toEntity(CategoryDto dto);

    List<CategoryDto> toDtoList(List<Category> categories);

    @Named("wishListToIdList")
    default List<Long> wishListToIdList(List<Wish> wishList) {
        if (wishList == null) return null;
        return wishList.stream()
                .map(Wish::getId)
                .collect(Collectors.toList());
    }

    @Named("idListToWishList")
    default List<Wish> idListToWishList(List<Long> ids) {
        if (ids == null) return null;
        return ids.stream()
                .map(id -> {
                    Wish wish = new Wish();
                    wish.setId(id);
                    return wish;
                })
                .collect(Collectors.toList());
    }


}
