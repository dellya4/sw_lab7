package com.example.demo.controllers;

import com.example.demo.dto.WishDto;
import com.example.demo.service.WishService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/wish")

public class WishController {
    private final WishService wishService;

    @GetMapping
    public ResponseEntity<List<WishDto>> getAllWishes(){
        List<WishDto> wishDtoList = wishService.getWishes();

        if(wishDtoList.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return ResponseEntity.ok(wishDtoList);
        }
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<WishDto> getWishById(@PathVariable Long id){
        WishDto dto = wishService.getWish(id);
        if(dto == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return ResponseEntity.ok(dto);
        }
    }

    @PostMapping
    public ResponseEntity<WishDto> addWish(@RequestBody WishDto dto){
        WishDto wishDto = wishService.addWish(dto);
        return new ResponseEntity<>(wishDto, HttpStatus.CREATED);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<WishDto>  updateWish(@PathVariable Long id, @RequestBody WishDto dto){
        WishDto wishDto = wishService.updateWish(id, dto);

        if(wishDto == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return ResponseEntity.ok(wishDto);
        }
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<WishDto> deleteWish(@PathVariable Long id){
        boolean result = wishService.deleteWish(id);
        if(result){
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WishDto>> getWishesByUserId(@PathVariable Long userId){
        List<WishDto> dto = wishService.getWishesByUser(userId);
        if(dto.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(dto);
    }

    @GetMapping(value = "category/{categoryId}")
    public ResponseEntity<List<WishDto>> getWishesByCategory(@PathVariable Long categoryId){
        List<WishDto> dto = wishService.getWishesByCategory(categoryId);
        if(dto.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/{wishId}/user/{userId}")
    public ResponseEntity<WishDto> setUser(
            @PathVariable Long wishId,
            @PathVariable Long userId) {
        WishDto wishDto = wishService.setUser(wishId, userId);
        if(wishDto == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(wishDto);
    }

    @PutMapping("/{wishId}/category/{categoryId}")
    public ResponseEntity<WishDto> setCategory(
            @PathVariable Long wishId,
            @PathVariable Long categoryId) {
        WishDto dto = wishService.addCategory(wishId, categoryId);

        if(dto == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{wishId}/category/{categoryId}")
    public ResponseEntity<WishDto> deleteCategory(
            @PathVariable Long wishId,
            @PathVariable Long categoryId) {
        WishDto dto = wishService.removeCategory(wishId, categoryId);

        if(dto == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(dto);
    }
}
