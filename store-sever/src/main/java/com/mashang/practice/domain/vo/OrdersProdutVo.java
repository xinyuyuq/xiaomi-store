package com.mashang.practice.domain.vo;

import lombok.Data;

@Data
public class OrdersProdutVo {

    private Integer orderDtlId;
    private Integer productId;
    private String productName;
    private String productPicture;
    private Double productSellingPrice;
    private Integer num;
}
