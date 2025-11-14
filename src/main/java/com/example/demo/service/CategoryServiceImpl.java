package com.example.demo.service;

import com.example.demo.dto.CategoryDto;
import com.example.demo.entity.Category;
import com.example.demo.mapper.CategoryMapper;
import com.example.demo.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;


    @Override
    public List<CategoryDto> getCategories() {
        List<Category> categories = categoryRepository.findAll();

        return categoryMapper.toDtoList(categories);
    }

    @Override
    public CategoryDto addCategory(CategoryDto dto) {
        Category category = categoryMapper.toEntity(dto);
        Category create = categoryRepository.save(category);
        return categoryMapper.toDto(create);
    }

    @Override
    public CategoryDto getCategory(Long id) {
        Category category = categoryRepository.findById(id).orElse(null);

        if (category == null) {
            return null;
        }

        return categoryMapper.toDto(category);
    }

    @Override
    public CategoryDto updateCategory(Long id, CategoryDto dto) {
        Category update = categoryRepository.findById(id).orElse(null);
        if (update == null) {
            return null;
        }
        Category category = categoryMapper.toEntity(dto);
        Category updateCategory = categoryRepository.save(category);

        return categoryMapper.toDto(updateCategory);
    }

    @Override
    public boolean deleteCategory(Long id) {
        CategoryDto check = getCategory(id);
        if (check == null) {
            return false;
        }
        categoryRepository.deleteById(id);
        return true;
    }
}
