package com.example.demo.service;
import com.example.demo.dto.WishDto;
import com.example.demo.entity.Category;
import com.example.demo.entity.User;
import com.example.demo.entity.Wish;
import com.example.demo.mapper.WishMapper;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.WishRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor

public class WishServiceImpl implements WishService {
    private final WishRepository wishRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    private final WishMapper wishMapper;

    @Override
    public List<WishDto> getWishes() {
        List<Wish> wishes = wishRepository.findAll();
        return wishMapper.toDtoList(wishes);
    }

    @Override
    public WishDto addWish(WishDto dto) {
        Wish w = wishMapper.toEntity(dto);

        if (dto.getUserId() != null) {
            User u =  userRepository.findById(dto.getUserId()).orElse(null);
            if (u == null) {
                return null;
            }
            w.setUser(u);
        }

        if (dto.getCategoriesID() != null) {
            List<Category> categories = categoryRepository.findAllById(dto.getCategoriesID());
            if (categories == null) {
                return null;
            }
            w.setCategories(categories);
        }

        Wish created = wishRepository.save(w);
        return wishMapper.toDto(created);
    }

    @Override
    public WishDto getWish(Long id) {
        Wish wish = wishRepository.findById(id).orElse(null);

        if (wish == null) {
            return null;
        }

        return wishMapper.toDto(wish);
    }

    @Override
    public WishDto updateWish(Long id, WishDto dto) {
        Wish update = wishRepository.findById(id).orElse(null);
        if (update == null) {
            return null;
        }
        update.setTitle(dto.getWishTitle());
        update.setDescription(dto.getWishDescription());

        if (dto.getUserId() != null) {
            User u =  userRepository.findById(dto.getUserId()).orElse(null);
            if (u == null) {
                return null;
            }
            update.setUser(u);
        }
        if (dto.getCategoriesID() != null) {
            List<Category> categories = categoryRepository.findAllById(dto.getCategoriesID());
            update.setCategories(categories);
        }
        Wish wish = wishRepository.save(update);

        return wishMapper.toDto(wish);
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

    @Override
    public WishDto setUser(Long wishID, Long userID) {
        Wish w = wishRepository.findById(wishID).orElse(null);
        User u = userRepository.findById(userID).orElse(null);
        if (w == null ||  u == null) {
            return null;
        }
        w.setUser(u);
        wishRepository.save(w);
        return wishMapper.toDto(w);
    }

    @Override
    public List<WishDto> getWishesByUser(Long userID) {
        List<Wish> wishes = wishRepository.findByUserId(userID);
        return wishMapper.toDtoList(wishes);
    }

    @Override
    public WishDto addCategory(Long WishId, Long CategoryId) {
        Wish w = wishRepository.findById(WishId).orElse(null);
        Category c = categoryRepository.findById(CategoryId).orElse(null);

        if (w == null || c == null) {
            return null;
        }

        w.getCategories().add(c);
        return wishMapper.toDto(wishRepository.save(w));
    }

    @Override
    public WishDto removeCategory(Long WishId, Long CategoryId) {
        Wish w = wishRepository.findById(WishId).orElse(null);
        Category c = categoryRepository.findById(CategoryId).orElse(null);

        if (w == null || c == null) {
            return null;
        }
        w.getCategories().remove(c);
        Wish wish = wishRepository.save(w);
        return wishMapper.toDto(wish);
    }

    @Override
    public List<WishDto> getWishesByCategory(Long CategoryId) {
        List<Wish> wishes = wishRepository.findByCategories_Id(CategoryId);
        return wishMapper.toDtoList(wishes);
    }


}
