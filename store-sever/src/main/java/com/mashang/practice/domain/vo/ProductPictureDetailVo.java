package com.mashang.practice.domain.vo;

import lombok.Data;

/**
 * 图片具体信息
 */
@Data
public class ProductPictureDetailVo {

    private Integer pictureId;
    private Integer productId;
    private String productPicture;
    private String intro;
}
