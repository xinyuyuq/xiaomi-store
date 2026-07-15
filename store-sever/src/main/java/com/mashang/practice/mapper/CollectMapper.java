package com.mashang.practice.mapper;

import com.mashang.practice.domain.entity.Collect;
import com.mashang.practice.domain.vo.CollectDetailVo;
import com.mashang.practice.domain.vo.ProductDetailVo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CollectMapper {

    List<CollectDetailVo> list(Integer userId);

    Collect getOne(@Param("productId") Integer productId,@Param("userId")Integer userId);
    int create(@Param("productId") Integer productId,@Param("userId")Integer userId);
    int delete(Integer collectId);

    boolean exist(@Param("productId") Integer productId,@Param("userId")Integer userId);
}
