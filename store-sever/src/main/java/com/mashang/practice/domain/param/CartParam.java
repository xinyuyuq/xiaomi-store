package com.mashang.practice.domain.param;

import lombok.Data;

@Data
public class CartParam {
    private Integer num;
    private Integer shoppingCartId;
    private Integer productId;
    private Integer userId;
}
