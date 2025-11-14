package com.example.demo.service;

import com.example.demo.dto.WishDto;

import java.util.List;

public interface WishService {
    List<WishDto> getWishes();
    WishDto addWish(WishDto dto);
    WishDto getWish(Long id);
    WishDto updateWish(Long id, WishDto dto);
    boolean deleteWish(Long id);
    WishDto setUser(Long wishID, Long userID);
    List<WishDto> getWishesByUser(Long userID);
    WishDto addCategory(Long WishId, Long CategoryId);
    WishDto removeCategory(Long WishId, Long CategoryId);
    List<WishDto> getWishesByCategory(Long CategoryId);
}
