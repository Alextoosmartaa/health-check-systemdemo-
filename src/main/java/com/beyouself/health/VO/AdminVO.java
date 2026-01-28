package com.beyouself.health.VO;

import lombok.Data;

@Data
public class AdminVO {
    private String account;
    private String name;
    private String status;
    private Integer roleId;
    private Integer deptId;
    private Integer currentPage;
    private Integer pageSize;
    private String pwd;
    private String code;
    private String unique;
}
