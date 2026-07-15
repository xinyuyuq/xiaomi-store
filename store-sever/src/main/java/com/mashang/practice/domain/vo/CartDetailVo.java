package com.mashang.practice.domain.vo;

import lombok.Data;

/**
 * 购物车具体信息
 */
@Data
public class CartDetailVo {
    private Integer shoppingCartId;
    private Integer productId;
    private Integer num;
    private String productName;
    private String productPicture;
    private Double productSellingPrice;
}
