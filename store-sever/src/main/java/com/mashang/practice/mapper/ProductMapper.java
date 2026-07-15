package com.mashang.practice.mapper;

import com.mashang.practice.domain.vo.CategoryDetailVo;
import com.mashang.practice.domain.vo.ProductDetailVo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductMapper {

    List<ProductDetailVo> list(Integer categoryId);

    List<ProductDetailVo> detail(@Param("productId") Integer productId,@Param("userId") Integer userId);

    List<CategoryDetailVo> category();

    int updateNums(@Param("shoppingCartIds") List<Integer> shoppingCartIds);
    List<Integer> selectNums(@Param("shoppingCartIds") List<Integer> shoppingCartIds);
}
