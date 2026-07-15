package com.mashang.practice.service;

import com.mashang.practice.domain.vo.CategoryDetailVo;
import com.mashang.practice.domain.vo.ProductDetailVo;
import com.mashang.practice.mapper.ProductMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class ProductService {

    @Autowired
    private ProductMapper mapper;

    public List<ProductDetailVo> list(Integer categoryId){return mapper.list(categoryId);}

    public List<ProductDetailVo> detail(Integer productId, Integer userId) {return mapper.detail(productId,userId);}

    public List<CategoryDetailVo> category(){return mapper.category();}
}
