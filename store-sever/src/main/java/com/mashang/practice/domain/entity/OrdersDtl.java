package com.mashang.practice.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrdersDtl {

    private Integer orderDtlId;
    private Integer orderId;
    private Integer productId;
    private String productName;
    private String productTitle;
    private String productIntro;
    private String productPicture;
    private Double productPrice;
    private Double productSellingPrice;
    private Integer num;

}
