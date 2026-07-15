package com.mashang.practice.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Collect {

    private Integer collectId;
    private Integer userId;
    private Integer productId;
}
