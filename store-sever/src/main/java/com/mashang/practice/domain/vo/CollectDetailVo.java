package com.mashang.practice.domain.vo;

import lombok.Data;

import java.util.List;

@Data
public class CollectDetailVo {

    private Integer collectId;
    private Integer isCollect;
    private Integer productId;
    private String productName;
    private String productTitle;
    private String productPicture;
    private Double productPrice;
    private Double productSellingPrice;
}
