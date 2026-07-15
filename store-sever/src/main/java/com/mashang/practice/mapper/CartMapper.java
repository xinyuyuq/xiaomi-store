package com.mashang.practice.mapper;

import com.mashang.practice.domain.entity.Cart;
import com.mashang.practice.domain.entity.OrdersDtl;
import com.mashang.practice.domain.vo.CartDetailVo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public interface CartMapper {

    List<CartDetailVo> list(Integer userId);

    int updateNum(@Param("num") Integer num,@Param("shoppingCartId") Integer shoppingCartId);

    int delete(Integer shoppingCartId);

    Cart select(@Param("productId") Integer productId,@Param("userId") Integer userId);
    int create(@Param("productId") Integer productId,@Param("userId") Integer userId);
    int addNum(@Param("productId") Integer productId,@Param("userId") Integer userId);

    ArrayList<OrdersDtl> getProductList(@Param("shoppingCartIds") List<Integer> shoppingCartIds);

    int deleteAll(@Param("shoppingCartIds") List<Integer> shoppingCartIds);
}
