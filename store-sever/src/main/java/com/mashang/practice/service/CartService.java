package com.mashang.practice.service;

import com.mashang.practice.domain.entity.Cart;
import com.mashang.practice.domain.vo.CartDetailVo;
import com.mashang.practice.mapper.CartMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class CartService {

    @Autowired
    private CartMapper mapper;

    public List<CartDetailVo> list(Integer userId){return mapper.list(userId);}

    public boolean updateNum(Integer num, Integer shoppingCartId) {
        int i=  mapper.updateNum(num,shoppingCartId);
        if (i==0){
            log.warn("购物车不存在，shoppingCartId={}", shoppingCartId);
        }
        return i>0;
    }

    public boolean delete(Integer shoppingCartId) {
        int i= mapper.delete(shoppingCartId);
        if (i==0){
            log.warn("购物车不存在，shoppingCartId={}", shoppingCartId);
        }
        return i>0;
    }

    public boolean add(Integer productId, Integer userId) {
        //把商品添加到当前用户购物车
        //1.根据productId，userId查询购物车是否有这条数据
        Cart cart=mapper.select(productId,userId);

        int i;
        if (cart==null){
            //2.没有则添加
            i=mapper.create(productId, userId);
            log.info("商品加入购物车成功，productId={}，userId={}", productId, userId);
        }else {
            //3.有则数量加一
            i=mapper.addNum(productId,userId);
            log.info("购物车已有该商品，数量加一");
        }
        return i>0;
    }
}
