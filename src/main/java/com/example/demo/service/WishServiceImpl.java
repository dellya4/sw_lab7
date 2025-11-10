package com.example.demo.service;
import com.example.demo.dto.WishDto;
import com.example.demo.entity.Wish;
import com.example.demo.repository.WishRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor

public class WishServiceImpl implements WishService {
    private final WishRepository wishRepository;

    @Override
    public List<WishDto> getWishes() {
        List<Wish> wishes = wishRepository.findAll();
        List<WishDto> wishesDto = new ArrayList<>();

        wishes.forEach(wish -> {
            WishDto dto = toDto(wish);
            wishesDto.add(dto);
        });

        return wishesDto;
    }

    @Override
    public WishDto addWish(WishDto dto) {
        Wish w = toEntity(dto);
        Wish createWish = wishRepository.save(w);
        return toDto(createWish);
    }

    @Override
    public WishDto getWish(Long id) {
        Wish wish = wishRepository.findById(id).orElse(null);

        if (wish == null) {
            return null;
        }

        return toDto(wish);
    }

    @Override
    public WishDto updateWish(Long id, WishDto dto) {
        Wish update = wishRepository.findById(id).orElse(null);
        if (update == null) {
            return null;
        }

        update.setTitle(dto.getTitle());
        update.setDescription(dto.getDescription());
        update.setReserved(dto.isReserved());

        Wish updatedWish = wishRepository.save(update);

        return toDto(updatedWish);
    }

    @Override
    public boolean deleteWish(Long id) {
        WishDto check = getWish(id);
        if (check == null) {
            return false;
        }
        wishRepository.deleteById(id);
        return true;
    }

    private WishDto toDto(Wish wish) {
        WishDto wishDto = new WishDto();
        wishDto.setId(wish.getId());
        wishDto.setTitle(wish.getTitle());
        wishDto.setDescription(wish.getDescription());
        wishDto.setReserved(wish.isReserved());
        return wishDto;
    }

    private Wish toEntity(WishDto wishDto) {
        Wish wish = new Wish();
        wish.setId(wishDto.getId());
        wish.setTitle(wishDto.getTitle());
        wish.setDescription(wishDto.getDescription());
        wish.setReserved(wishDto.isReserved());
        return wish;
    }
}
