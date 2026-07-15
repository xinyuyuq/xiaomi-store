package com.mashang.practice.controller;

import com.mashang.practice.domain.param.CartParam;
import com.mashang.practice.domain.vo.CartDetailVo;
import com.mashang.practice.service.CartService;
import com.mashang.practice.util.OutputParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("cart")
public class CartController {

    @Autowired
    private CartService service;

    //4.把商品添加到当前用户购物车。
    @PostMapping("add")
    public OutputParam add(@RequestBody CartParam param){

        boolean b= service.add(param.getProductId(), param.getUserId());
        return OutputParam.output(b);
    }

    //6.查询当前用户所有购物车商品。
    @GetMapping("list")
    public OutputParam list(Integer userId){
        if (userId == null) {
            return new OutputParam( 400, "userId不能为空，请传入");
        }

        List<CartDetailVo> data = service.list(userId);
        if ( data==null || data.isEmpty()){
            return new OutputParam(400,"该用户不存在");
        }else {
            return new OutputParam(data,200,"查询成功");
        }
    }

    //7.修改购物车商品数量。
    @PostMapping("updateNum")
    public OutputParam updateNum(@RequestBody CartParam param){
        if (param.getNum()==null ||param.getShoppingCartId()==null){
            return new OutputParam(400,"num或shoppingCartId不能为空!");
        }
        if (param.getNum()<0){
            return new OutputParam(400,"num不能小于0!");
        }

        boolean b= service.updateNum(param.getNum(), param.getShoppingCartId());
        return OutputParam.output(b);
    }

    //9.删除购物车商品。
    @PostMapping("delete")
    public OutputParam delete(@RequestBody CartParam param){
        if (param.getShoppingCartId()==null){
            return new OutputParam(400,"shoppingCartId不能为空!");
        }
        boolean b= service.delete(param.getShoppingCartId());
        return OutputParam.output(b);
    }
}
