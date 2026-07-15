package com.mashang.practice.controller;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.mashang.practice.domain.param.ProductParam;
import com.mashang.practice.domain.vo.CategoryDetailVo;
import com.mashang.practice.domain.vo.ProductDetailVo;
import com.mashang.practice.service.ProductService;
import com.mashang.practice.util.OutputParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("product")
public class ProductController {

    @Autowired
    private ProductService service;

    // 1.分页查询商品信息
    @GetMapping("list")
    public OutputParam list(ProductParam param){
        if (param.getPageNum() == null || param.getPageSize() == null) {
            return new OutputParam( 400, "pageNum或pageSize不能为空!");
        }

        Page<Object> page = PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<ProductDetailVo> rows = service.list(param.getCategoryId());

        long total = page.getTotal();
        return new OutputParam(total,rows,200,"查询成功");
    }

    //2.查询商品所有类别
    @GetMapping("category")
    public OutputParam category(){
        List<CategoryDetailVo> data = service.category();
        return new OutputParam(data,200,"查询成功");
    }

    //3.根据商品ID查询商品详情信息，包含多张商品图片。
    @GetMapping("detail")
    public OutputParam detail(Integer productId,Integer userId){
        if (productId == null || userId == null) {
            return new OutputParam(null, 400, "productId或userId不能为空！");
        }

        List<ProductDetailVo> data = service.detail(productId, userId);
        return new OutputParam(data,200,"查询成功");
    }

}
