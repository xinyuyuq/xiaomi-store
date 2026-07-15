package com.mashang.practice.controller;

import com.mashang.practice.domain.param.CollectParam;
import com.mashang.practice.domain.vo.CollectDetailVo;
import com.mashang.practice.domain.vo.ProductDetailVo;
import com.mashang.practice.service.CollectService;
import com.mashang.practice.util.OutputParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("collect")
public class CollectController {

    @Autowired
    private CollectService service;

    //5.添加/取消收藏(当前商品是未收藏则变为收藏；是已收藏则取消收藏。)
    @PostMapping("change")
    public OutputParam change(@RequestBody CollectParam param){
        if (param.getProductId()==null || param.getUserId()==null){
            return new OutputParam(400,"productI或userId不能为空！");
        }
        try {
            boolean change = service.change(param.getProductId(), param.getUserId());
            return OutputParam.output(change);
        } catch (RuntimeException e) {
            return OutputParam.error(e.getMessage());
        }
    }

    //12.查询当前用户所有收藏商品信息。
    @GetMapping("list")
    public OutputParam list(Integer userId){
        if (userId == null) {
            return new OutputParam(null, 400, "userId不能为空!");
        }

        List<CollectDetailVo> data = service.list(userId);
        return new OutputParam(data,200,"查询成功");
    }


}
