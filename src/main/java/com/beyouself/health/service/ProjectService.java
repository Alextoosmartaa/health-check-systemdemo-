package com.beyouself.health.service;

import com.beyouself.health.VO.ProjectVO;
import com.beyouself.health.pojo.HProject;
import com.beyouself.health.util.Result;
import org.apache.ibatis.annotations.Param;

public interface ProjectService {
    Result addProject(HProject hProject);

    Result getProjectByInfo( ProjectVO projectVO);

    Result deleteProjectLogic(Integer projectId);
}
