package com.mashang.practice.domain.vo;

import lombok.Data;

import java.util.List;

/**
 * 商品具体信息
 */
@Data
public class ProductDetailVo {

    private Integer productId;
    private String productName;
    private Integer categoryId;
    private String categoryName;
    private String productTitle;
    private String productIntro;
    private String productPicture;
    private Double productPrice;
    private Double productSellingPrice;
    private List<ProductPictureDetailVo> pictures;
    private Integer isCollect;
}
