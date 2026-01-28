package com.beyouself.health.VO;

import lombok.Data;

@Data
public class ItemVO {
    private String name;// 细项名称
    private Integer currentPage;
    private Integer pageSize;
}
