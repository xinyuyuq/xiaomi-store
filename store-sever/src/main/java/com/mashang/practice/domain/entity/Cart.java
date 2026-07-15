package com.mashang.practice.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cart {

    private Integer shoppingCartId;
    private Integer userId;
    private Integer productId;
    private Integer num;
}
