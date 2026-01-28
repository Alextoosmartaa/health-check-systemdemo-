package com.beyouself.health.VO;

import lombok.Data;

/**
 * 用户年龄段统计VO
 */
@Data
public class UserAgeGroupVO {
    // 年龄段（如：18岁以下、18-30岁）
    private String name;
    // 该年龄段用户数量
    private Integer value;
}