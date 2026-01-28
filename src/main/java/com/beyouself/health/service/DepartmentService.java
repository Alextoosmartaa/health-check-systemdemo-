package com.beyouself.health.service;

import com.beyouself.health.VO.DeptVO;
import com.beyouself.health.pojo.HDepartment;
import com.beyouself.health.util.Result;

public interface DepartmentService {
    Result findAlldept();

    Result findDeptByName(String name);

    Result addDept(HDepartment hDepartment);

    Result updateDeptName(String oldName, String newName);

    Result findDeptByInfo(DeptVO deptVO);

    Result getProjects(Integer id);

    Result deleteDeptLogic(Integer id);
}
