package com.beyouself.health.VO;

import lombok.Data;

@Data
public class ProjectVO {
    private String projectName;
    private Long deptId;
    private double minprice;
    private double maxprice;
    private Integer currentPage;
    private Integer pageSize;
}
