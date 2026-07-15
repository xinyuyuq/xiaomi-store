package com.mashang.practice.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Orders {

    private Integer orderId;
    private String orderNum;
    private Integer userId;
    private String orderTime;
}
