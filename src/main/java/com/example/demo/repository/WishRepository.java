package com.example.demo.repository;
import com.example.demo.dto.WishDto;
import com.example.demo.entity.Wish;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface WishRepository extends JpaRepository<Wish, Long> {
    List<Wish> findByCategories_Id(Long CategoryId);
    List<Wish> findByUserId(Long userId);
}

