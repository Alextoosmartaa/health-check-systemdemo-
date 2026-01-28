package com.beyouself.health.mapper;

import com.beyouself.health.VO.DeptVO;
import com.beyouself.health.pojo.HDepartment;
import com.beyouself.health.pojo.HProject;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DepartmentMapper {
    @Select("select * from h_department")
    List<HDepartment> findAlldept();
    @Select("select * from h_department where name like concat('%',#{name},'%')")
    List<HDepartment> findDeptByName(String name);
    @Insert("INSERT INTO h_department (name) VALUEs (#{name}) ")
    int addDept(String name);
    List<HDepartment> findUserByInfo(@Param("deptVO") DeptVO deptVO);
    Integer getcount(@Param("deptVO")DeptVO deptVO);
    @Select("select * from h_project where dept_id=#{id}")
    List<HProject> getProjects(long id);
   @Update("update h_department set name=#{hDepartment.name} where id=#{hDepartment.id}")
    int updateDeptById(@Param("hDepartment") HDepartment hDepartment);
    @Update("UPDATE h_department SET status='2' where id=#{id}")
    Integer deleteDeptLogic(Integer id);
}
