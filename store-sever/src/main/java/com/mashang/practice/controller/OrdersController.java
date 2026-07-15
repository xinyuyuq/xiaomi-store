package com.mashang.practice.controller;

import com.mashang.practice.domain.param.OrdersParam;
import com.mashang.practice.domain.vo.OrdersDetailVo;
import com.mashang.practice.service.OrdersService;
import com.mashang.practice.util.OutputParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("order")
public class OrdersController {

    @Autowired
    private OrdersService service;

    //10.生成当前用户订单，根据购物车ID添加。
    @PostMapping("add")
    public OutputParam add(@RequestBody OrdersParam param){
        Integer userId = param.getUserId();
        List<Integer> shoppingCartIds = param.getShoppingCartIds();

        try {
            boolean add = service.add(shoppingCartIds, userId);
            return OutputParam.output(add);
        } catch (RuntimeException e) {
            return OutputParam.error(e.getMessage());
        }
    }

    //11.查询当前用户所有订单。
    @GetMapping("list")
    public OutputParam list(Integer userId){
        if (userId == null) {
            return new OutputParam( 400, "userId不能为空!");
        }

        List<OrdersDetailVo> data = service.list(userId);
        return new OutputParam(data,200,"查询成功");
    }
}
