package com.beyouself.health.mapper;

import com.beyouself.health.VO.ProjectVO;
import com.beyouself.health.pojo.HProject;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ProjectMapper {

    Integer addProject(@Param("hProject") HProject hProject);
    Integer addProjectItem(@Param("projectId")Long projectId, @Param("items")List<Integer>items);
    List<HProject> getProjectByInfo(@Param("projectVO") ProjectVO projectVO);
    Integer getcount(@Param("projectVO")ProjectVO projectVO);
    List<String> getItemListById(long id);
    @Update(("update h_project SET status = '2' where h_project.id=#{projectId}"))
    int deleteProjectLogic(Integer projectId);
    @Update("update h_project set name=#{hProject.name}, dept_id=#{hProject.deptId}, price=#{hProject.price}, code=#{hProject.code}, description=#{hProject.description} where id=#{hProject.id}")
    int updateProjectById(@Param("hProject") HProject hProject);
    @Delete("delete from h_item_project where project_id=#{id} ")
    int deleteItemById(@Param("id") long id);
}
