package com.mashang.practice.domain.vo;

import lombok.Data;

import java.util.List;

/**
 * 订单具体信息
 */
@Data
public class OrdersDetailVo {

    private Integer orderId;
    private String orderNum;
    private String orderTime;
    private List<OrdersProdutVo> products;

}
