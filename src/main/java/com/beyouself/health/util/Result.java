package com.beyouself.health.util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result {
    private String code;
    private String massage;
    private Object data;
    public static Result success(Object data){
        return new Result("200","操作成功",data);
    }
    public static Result error(String massage){
        return new Result("500",massage,null);
    }
}
