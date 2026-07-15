package com.mashang.practice.mapper;

import com.mashang.practice.domain.entity.Orders;
import com.mashang.practice.domain.entity.OrdersDtl;
import com.mashang.practice.domain.vo.OrdersDetailVo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public interface OrdersMapper {
    List<OrdersDetailVo> list(Integer userId);

    int create(Orders orders);
    int createDtls(@Param("ordersDtls") ArrayList<OrdersDtl> ordersDtls);
}
