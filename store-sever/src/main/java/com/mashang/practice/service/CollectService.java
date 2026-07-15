package com.mashang.practice.service;

import com.mashang.practice.domain.entity.Collect;
import com.mashang.practice.domain.vo.CollectDetailVo;
import com.mashang.practice.mapper.CollectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class CollectService {
    @Autowired
    private CollectMapper mapper;

    public List<CollectDetailVo> list(Integer userId) {
        return mapper.list(userId);
    }

    public boolean change(Integer productId, Integer userId) {
        //添加/取消收藏
        //1.判断userId，productId是否存在
        if (!mapper.exist(productId,userId)){
            log.warn("userId或productId不存在，productId={}, userId={}", productId, userId);
            throw new RuntimeException("userId或productId不存在");
        }
        //2.查询数据库该用户是否收藏
        Collect collect=mapper.getOne(productId,userId);

        int i;
        if (collect !=null){
            //3.收藏则删除
            i = mapper.delete(collect.getCollectId());
            log.info("取消收藏成功，productId={}, userId={}", productId, userId);
        }else {
            //4.未收藏则新增
            i = mapper.create(productId, userId);
            log.info("添加收藏成功，productId={}, userId={}", productId, userId);
        }

        return i>0;
    }
}
