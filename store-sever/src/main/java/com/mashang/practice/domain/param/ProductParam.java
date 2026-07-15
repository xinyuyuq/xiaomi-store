package com.mashang.practice.domain.param;

import lombok.Data;

/**
 * 分页查询商品参数
 */
@Data
public class ProductParam {

    private Integer categoryId;
    private Integer pageNum;
    private Integer pageSize;


}
