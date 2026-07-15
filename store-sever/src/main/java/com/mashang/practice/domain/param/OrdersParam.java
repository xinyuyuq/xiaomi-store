package com.mashang.practice.domain.param;

import lombok.Data;

import java.util.List;

@Data
public class OrdersParam {

    private List<Integer> shoppingCartIds;
    private Integer userId;
}
