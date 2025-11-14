package com.example.demo.dto;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class WishDto {
    private Long id;
    private String wishTitle;
    private String wishDescription;
    private boolean wishReserved;
    private Long userId;
    private List<Long> categoryID =  new ArrayList<>();

}
