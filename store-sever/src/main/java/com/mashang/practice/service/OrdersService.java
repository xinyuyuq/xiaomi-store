package com.mashang.practice.service;

import com.mashang.practice.domain.entity.Orders;
import com.mashang.practice.domain.entity.OrdersDtl;
import com.mashang.practice.domain.vo.OrdersDetailVo;
import com.mashang.practice.mapper.CartMapper;
import com.mashang.practice.mapper.OrdersMapper;
import com.mashang.practice.mapper.ProductMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
public class OrdersService {
    @Autowired
    private OrdersMapper ordersMapper;
    @Autowired
    private CartMapper cartMapper;
    @Autowired
    private ProductMapper productMapper;

    public List<OrdersDetailVo> list(Integer userId) {
        return ordersMapper.list(userId);
    }

    // 开启自动事务，如果方法内有抛出任何异常，就回滚方法内所有的SQL执行
    @Transactional
    public boolean add(List<Integer> shoppingCartIds, Integer userId) {
        /*
             生成当前用户订单，根据购物车ID添加。
            1.生成orders数据
            2.生成orders_dtl数据
            3.改变product数据
            4.删除shopping_cart数据
         */

        //1.根据userId在order新增一条数据
        Orders orders = new Orders();
        orders.setUserId(userId);
        // 生成随机的uuid UUID.randomUUID().toString()
        orders.setOrderNum(UUID.randomUUID().toString());
        int i = ordersMapper.create(orders);
        log.info("创建订单主记录，userId={}, orderNum={}", userId, orders.getOrderNum());

        //2.根据shoppingCartIds在shopping_cart获取ordersDtls的数据
        // 获取自增的orderId
        Integer orderId = orders.getOrderId();

        ArrayList<OrdersDtl> ordersDtls=cartMapper.getProductList(shoppingCartIds);
        if (ordersDtls == null || ordersDtls.isEmpty()) {
            // 空的购物车，直接不插入
            log.warn("购物车为空，不能下单，userId={}", userId);
            throw new RuntimeException("购物车为空，不能下单");
        }
        for (OrdersDtl ordersDtl : ordersDtls) {
            ordersDtl.setOrderId(orderId);
        }

        //在order_dtl新增数据
        int i1 = ordersMapper.createDtls(ordersDtls);
        log.info("创建订单明细，orderId={}, 明细数量={}", orderId, ordersDtls.size());

        //3.修改product中product_num,product_sales
        int i2 = productMapper.updateNums(shoppingCartIds);
        List<Integer> productNums=productMapper.selectNums(shoppingCartIds);
        for (Integer productNum : productNums) {
            if (productNum<0) {
                //product_num不能小于0，直接不插入
                log.warn("商品库存不足，下单失败，productNum={}", productNum);
                throw new RuntimeException("商品库存不足，下单失败");
            }
        }

        //4.删除shopping_cart对应数据
        int i3 = cartMapper.deleteAll(shoppingCartIds);
        log.info("下单成功，orderId={}, userId={}", orderId, userId);

        return i > 0 && i1 > 0 && i2 > 0 && i3 > 0;
    }
}
