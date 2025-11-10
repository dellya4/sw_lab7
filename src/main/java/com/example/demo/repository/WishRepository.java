package com.example.demo.repository;
import com.example.demo.entity.Wish;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Repository
public interface WishRepository extends JpaRepository<Wish, Long> {
}

