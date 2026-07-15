package com.mashang.practice.util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OutputParam {

    private Long total;
    private Object data;
    private Integer code;
    private String msg;

    public OutputParam(Object data, Integer code, String msg) {
        this.data = data;
        this.code = code;
        this.msg = msg;
    }

    public OutputParam(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public static OutputParam output(boolean b) {
        if (b) {
            return new OutputParam(200,"操作成功");
        } else {
            return new OutputParam(500, "操作失败");
        }
    }

    public static OutputParam error(String msg) {
        return new OutputParam(400,msg);
    }
}

